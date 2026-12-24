package tn.esprit.backend.dto;

public record UpdateEntrepriseRequest(
        Long id,
        String nom,
        String adresse
) {
}
