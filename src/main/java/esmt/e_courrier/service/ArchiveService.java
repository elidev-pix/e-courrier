package esmt.e_courrier.service;
import esmt.e_courrier.dto.DossierArchivesDto;
import esmt.e_courrier.entity.*;
import esmt.e_courrier.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class ArchiveService {
 private final DossierArchivesRepository dossiers; private final CourrierRepository courriers; private final CurrentAgentService current;
 public ArchiveService(DossierArchivesRepository d,CourrierRepository c,CurrentAgentService a){dossiers=d;courriers=c;current=a;}
 @Transactional public DossierArchivesDto creer(String titre,String description,String emplacement,Long courrierId){
  Agent user=current.get();if(user.getProfil()!=ProfilAgent.ARCHIVISTE&&!current.isDirection(user))throw new SecurityException("Accès réservé à l’archiviste");
  DossierArchives dossier=dossiers.save(new DossierArchives(titre,description,emplacement));
  if(courrierId!=null){Courrier courrier=courriers.findById(courrierId).orElseThrow(()->new java.util.NoSuchElementException("Courrier introuvable"));dossier.ajouterCourrier(courrier);}
  return toDto(dossiers.save(dossier));
 }
 @Transactional(readOnly=true) public List<DossierArchivesDto> lister(){
  Agent user=current.get();if(user.getProfil()!=ProfilAgent.ARCHIVISTE&&!current.isDirection(user))throw new SecurityException("Accès réservé à l’archiviste");
  return dossiers.findAll().stream().map(this::toDto).toList();
 }
 private DossierArchivesDto toDto(DossierArchives d){return new DossierArchivesDto(d.getId(),d.getTitre(),d.getDescription(),d.getEmplacement(),d.getDateCreation(),d.getCourriers().size());}
}