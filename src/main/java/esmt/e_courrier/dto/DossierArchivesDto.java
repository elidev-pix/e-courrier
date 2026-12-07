package esmt.e_courrier.dto;
import java.time.LocalDate;
public record DossierArchivesDto(Long id,String titre,String description,String emplacement,LocalDate dateCreation,long nombreCourriers){}