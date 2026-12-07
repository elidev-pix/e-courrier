package esmt.e_courrier.dto;
import esmt.e_courrier.entity.EtatImputation;
import java.time.LocalDate;
import java.time.LocalDateTime;
public record ImputationDto(Long id,LocalDateTime dateImputation,String instructions,LocalDate delai,EtatImputation etat,String agentTraitant,boolean accesRestreint){}