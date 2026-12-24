package tn.esprit.backend.dto;

import java.time.LocalDate;

public record CreateProjetDetailleRequest(
        String description,
        String technologie,
        Double coutProvisoire,
        LocalDate dateDebut,
        IdReference projet
) {
}
