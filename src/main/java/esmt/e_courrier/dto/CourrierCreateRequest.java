package esmt.e_courrier.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record CourrierCreateRequest(
    @NotBlank String type,
    String numeroOrdre,
    @NotNull LocalDate dateEnregistrement,
    LocalDate dateReception,
    LocalDate dateEnvoi,
    @NotBlank String objet,
    String reference,
    boolean confidentiel,
    Long expediteurId,
    String expediteurNom,
    String expediteurPrenom,
    String expediteurEmail,
    boolean expediteurOrganisme,
    Long destinataireId,
    Long courrierOrigineId
) {}