package esmt.e_courrier.service;

import esmt.e_courrier.dto.*;
import esmt.e_courrier.entity.*;
import esmt.e_courrier.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

@Service
public class CourrierService {
    private final CourrierRepository courriers; private final AgentRepository agents; private final CorrespondantRepository correspondants;
    private final PieceJointeRepository pieces; private final DocumentStorageService storage; private final CurrentAgentService current;
    private final CourrierMapper mapper;
    public CourrierService(CourrierRepository courriers,AgentRepository agents,CorrespondantRepository correspondants,PieceJointeRepository pieces,DocumentStorageService storage,CurrentAgentService current,CourrierMapper mapper){
        this.courriers=courriers;this.agents=agents;this.correspondants=correspondants;this.pieces=pieces;this.storage=storage;this.current=current;this.mapper=mapper;
    }
    @Transactional(readOnly=true) public List<CourrierDto> lister(){
        Agent user=current.get();
        return courriers.findAllByOrderByDateEnregistrementDescIdDesc().stream().filter(c->peutConsulter(c,user)).map(mapper::toDto).toList();
    }
    @Transactional(readOnly=true) public CourrierDto detail(Long id){
        Courrier c=courriers.findById(id).orElseThrow(()->new NoSuchElementException("Courrier introuvable"));
        if(!peutConsulter(c,current.get()))throw new SecurityException("Accès interdit à ce courrier");
        return mapper.toDto(c);
    }
    @Transactional public CourrierDto creer(CourrierCreateRequest req,List<MultipartFile> fichiers) throws IOException {
        Agent auteur=current.get();
        if(auteur.getProfil()!=ProfilAgent.BUREAU_ORDRE && !current.isDirection(auteur))throw new SecurityException("Seul le bureau d’ordre peut enregistrer un courrier");
        Correspondant expediteur=req.expediteurId()!=null?correspondants.findById(req.expediteurId()).orElseThrow(()->new NoSuchElementException("Expéditeur introuvable")):creerCorrespondant(req);
        String type=req.type().trim().toUpperCase(Locale.ROOT);
        String numero=req.numeroOrdre()==null||req.numeroOrdre().isBlank()?genererNumero(type):req.numeroOrdre().trim();
        Courrier courrier;
        if(type.equals("ARRIVE")){
            LocalDate reception=req.dateReception()==null?req.dateEnregistrement():req.dateReception();
            CourrierArrive arrive=new CourrierArrive(numero,req.dateEnregistrement(),req.objet(),req.reference(),req.confidentiel(),reception);
            arrive.setNumeroRecepisse("REC-"+UUID.randomUUID().toString().substring(0,8).toUpperCase(Locale.ROOT));
            courrier=arrive;
        }else if(type.equals("DEPART")){
            CourrierDepart depart=new CourrierDepart(numero,req.dateEnregistrement(),req.objet(),req.reference(),req.dateEnvoi()==null?req.dateEnregistrement():req.dateEnvoi());
            if(req.courrierOrigineId()!=null)depart.setCourrierOrigine(courriers.findById(req.courrierOrigineId()).filter(CourrierArrive.class::isInstance).map(CourrierArrive.class::cast).orElseThrow(()->new IllegalArgumentException("Courrier arrivé d’origine invalide")));
            courrier=depart;
        }else throw new IllegalArgumentException("Le type doit être ARRIVE ou DEPART");
        courrier.setExpediteur(expediteur);
        if(req.destinataireId()!=null)courrier.setDestinataire(correspondants.findById(req.destinataireId()).orElseThrow(()->new NoSuchElementException("Destinataire introuvable")));
        courrier.setEtat(EtatCourrier.ENREGISTRE);
        List<String> stored=new ArrayList<>();
        try{
            if(fichiers!=null)for(MultipartFile f:fichiers){if(f==null||f.isEmpty())continue;var doc=storage.store(f);stored.add(doc.storedName());courrier.ajouterPieceJointe(new PieceJointe(doc.originalName(),doc.storedName(),doc.path(),doc.mimeType(),doc.size()));}
            Courrier saved=courriers.save(courrier);return mapper.toDto(saved);
        }catch(IOException | RuntimeException ex){stored.forEach(storage::delete);throw ex;}
    }
    @Transactional public CourrierDto imputer(Long id,ImputationRequest req){
        Agent auteur=current.get();if(!current.isDirection(auteur))throw new SecurityException("Seul un directeur peut imputer un courrier");
        Courrier courrier=courriers.findById(id).orElseThrow(()->new NoSuchElementException("Courrier introuvable"));
        Agent cible=agents.findById(req.agentTraitantId()).orElseThrow(()->new NoSuchElementException("Agent traitant introuvable"));
        if(cible.getProfil()!=ProfilAgent.AGENT_TRAITANT)throw new IllegalArgumentException("Le destinataire doit avoir le rôle Agent traitant");
        Directeur directeur=(Directeur)auteur;
        courrier.getImputations().stream().filter(i->i.getEtat()==EtatImputation.EN_ATTENTE||i.getEtat()==EtatImputation.EN_COURS).forEach(i->i.setEtat(EtatImputation.REORIENTEE));
        Imputation imputation=directeur.imputer(courrier,cible,req.instructions(),req.delai());
        imputation.setAccesRestreint(courrier.isConfidentiel()||req.accesRestreint());
        if(imputation.isAccesRestreint())directeur.restreindreAcces(courrier);
        courrier.ajouterImputation(imputation);courrier.changerEtat(EtatCourrier.EN_TRAITEMENT);
        return mapper.toDto(courriers.save(courrier));
    }
    @Transactional public CourrierDto changerEtat(Long id,EtatRequest req){
        Courrier courrier=courriers.findById(id).orElseThrow(()->new NoSuchElementException("Courrier introuvable"));
        Agent user=current.get();
        if(!peutConsulter(courrier,user))throw new SecurityException("Accès interdit");
        if(user.getProfil()==ProfilAgent.AGENT_TRAITANT && req.etat()!=EtatCourrier.EN_TRAITEMENT && req.etat()!=EtatCourrier.TRAITE)throw new SecurityException("Action non autorisée pour ce rôle");
        if(req.etat()==EtatCourrier.ARCHIVE && user.getProfil()!=ProfilAgent.ARCHIVISTE && !current.isDirection(user))throw new SecurityException("Seul l’archiviste peut archiver un courrier");
        courrier.changerEtat(req.etat());return mapper.toDto(courriers.save(courrier));
    }
    @Transactional(readOnly=true) public CourrierDto suiviPublic(String recepisse){
        Courrier c=courriers.findByNumeroRecepisse(recepisse).orElseThrow(()->new NoSuchElementException("Numéro de récépissé inconnu"));
        if(c.isConfidentiel())throw new NoSuchElementException("Suivi indisponible pour ce récépissé");
        return new CourrierDto(c.getId(),"ARRIVE",c.getNumeroOrdre(),c.getNumeroRecepisse(),c.getDateEnregistrement(),
            c instanceof CourrierArrive a?a.getDateReception():null,null,c.getObjet(),null,false,c.getEtat(),null,null,null,List.of(),List.of());
    }
    private Correspondant creerCorrespondant(CourrierCreateRequest req){
        if(req.expediteurNom()==null||req.expediteurNom().isBlank())throw new IllegalArgumentException("Nom de l’expéditeur obligatoire");
        Correspondant c;
        if(req.expediteurOrganisme())c=new Organisme(req.expediteurNom(),null);
        else c=new PersonnePhysique(req.expediteurNom(),req.expediteurPrenom());
        c.setEmail(req.expediteurEmail());return correspondants.save(c);
    }
    private String genererNumero(String type){return (type.equals("DEPART")?"CD":"CA")+"-"+LocalDate.now().getYear()+"-"+String.format("%06d",courriers.count()+1);}
    private boolean peutConsulter(Courrier c,Agent user){
        if(current.isDirection(user)||user.getProfil()==ProfilAgent.BUREAU_ORDRE)return true;
        if(user.getProfil()==ProfilAgent.ARCHIVISTE)return c.getEtat()==EtatCourrier.TRAITE||c.getEtat()==EtatCourrier.ARCHIVE;
        boolean affecte=c.getImputations().stream().anyMatch(i->Objects.equals(i.getAgentTraitant().getId(),user.getId()));
        if(!affecte)return false;
        return !c.isConfidentiel()||c.getImputations().stream().anyMatch(i->Objects.equals(i.getAgentTraitant().getId(),user.getId())&&i.isAccesRestreint());
    }
}