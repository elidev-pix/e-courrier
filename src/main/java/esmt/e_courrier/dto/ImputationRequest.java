package esmt.e_courrier.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
public record ImputationRequest(@NotNull Long agentTraitantId,@NotBlank String instructions,@NotNull LocalDate delai,boolean accesRestreint){}