package tn.esprit.backend.dto;

public record CreateEquipeRequest(
        String nom,
        String specialite,
        IdReference entreprise
) {
}
