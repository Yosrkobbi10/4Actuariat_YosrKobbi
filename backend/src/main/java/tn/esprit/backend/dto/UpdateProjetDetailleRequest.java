package tn.esprit.backend.dto;

import java.time.LocalDate;

public record UpdateProjetDetailleRequest(
        Long id,
        String description,
        String technologie,
        Double coutProvisoire,
        LocalDate dateDebut,
        IdReference projet
) {
}
