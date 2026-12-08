package esmt.e_courrier.dto;
import esmt.e_courrier.entity.EtatCourrier;
import jakarta.validation.constraints.NotNull;
public record EtatRequest(@NotNull EtatCourrier etat){}