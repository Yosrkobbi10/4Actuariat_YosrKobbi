package tn.esprit.backend.dto;

public record UpdateEquipeRequest(
        Long id,
        String nom,
        String specialite,
        IdReference entreprise
) {
}
