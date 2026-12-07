package esmt.e_courrier.dto;
import esmt.e_courrier.entity.EtatCourrier;
import java.time.LocalDate;
import java.util.List;
public record CourrierDto(Long id,String type,String numeroOrdre,String numeroRecepisse,LocalDate dateEnregistrement,LocalDate dateReception,LocalDate dateEnvoi,String objet,String reference,boolean confidentiel,EtatCourrier etat,String expediteur,String destinataire,String courrierOrigine,List<PieceJointeDto> piecesJointes,List<ImputationDto> imputations){}