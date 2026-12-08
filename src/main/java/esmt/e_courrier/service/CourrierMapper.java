package esmt.e_courrier.service;

import esmt.e_courrier.dto.*;
import esmt.e_courrier.entity.*;
import org.springframework.stereotype.Component;

@Component
public class CourrierMapper {
    public CourrierDto toDto(Courrier c){
        String type=c instanceof CourrierArrive?"ARRIVE":"DEPART";
        var pieces=c.getPiecesJointes().stream().map(p->new PieceJointeDto(p.getId(),p.getNomFichier(),p.getTypeMime(),p.getTaille())).toList();
        var imputations=c.getImputations().stream().map(i->new ImputationDto(i.getId(),i.getDateImputation(),i.getInstructions(),i.getDelai(),i.getEtat(),i.getAgentTraitant().getNomComplet(),i.isAccesRestreint())).toList();
        return new CourrierDto(c.getId(),type,c.getNumeroOrdre(),c.getNumeroRecepisse(),c.getDateEnregistrement(),
            c instanceof CourrierArrive a?a.getDateReception():null,c instanceof CourrierDepart d?d.getDateEnvoi():null,
            c.getObjet(),c.getReference(),c.isConfidentiel(),c.getEtat(),
            c.getExpediteur()==null?null:c.getExpediteur().getNomAffichage(),
            c.getDestinataire()==null?null:c.getDestinataire().getNomAffichage(),
            c instanceof CourrierDepart d&&d.getCourrierOrigine()!=null?d.getCourrierOrigine().getNumeroOrdre():null,pieces,imputations);
    }
    public AgentDto toDto(Agent a){return new AgentDto(a.getId(),a.getMatricule(),a.getNom(),a.getPrenom(),a.getEmail(),a.getProfil(),a.getService()==null?null:a.getService().getLibelle());}
}