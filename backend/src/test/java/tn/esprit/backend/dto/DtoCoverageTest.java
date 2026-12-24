package tn.esprit.backend.dto;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DtoCoverageTest {

    @Test
    void shouldCoverAllDtoRecords() {
        LocalDate date = LocalDate.of(2026, 12, 24);
        IdReference reference = new IdReference(1L);

        CreateEntrepriseRequest createEntreprise =
                new CreateEntrepriseRequest("Entreprise", "Tunis");
        assertEquals("Entreprise", createEntreprise.nom());
        assertEquals("Tunis", createEntreprise.adresse());

        UpdateEntrepriseRequest updateEntreprise =
                new UpdateEntrepriseRequest(1L, "Entreprise modifiée", "Sousse");
        assertEquals(1L, updateEntreprise.id());
        assertEquals("Entreprise modifiée", updateEntreprise.nom());
        assertEquals("Sousse", updateEntreprise.adresse());

        CreateEquipeRequest createEquipe =
                new CreateEquipeRequest("Equipe", "IT", reference);
        assertEquals("Equipe", createEquipe.nom());
        assertEquals("IT", createEquipe.specialite());
        assertEquals(reference, createEquipe.entreprise());

        UpdateEquipeRequest updateEquipe =
                new UpdateEquipeRequest(2L, "Equipe modifiée", "Dev", reference);
        assertEquals(2L, updateEquipe.id());
        assertEquals("Equipe modifiée", updateEquipe.nom());
        assertEquals("Dev", updateEquipe.specialite());
        assertEquals(reference, updateEquipe.entreprise());

        CreateProjetRequest createProjet = new CreateProjetRequest("Projet");
        assertEquals("Projet", createProjet.sujet());

        UpdateProjetRequest updateProjet = new UpdateProjetRequest(3L, "Projet modifié");
        assertEquals(3L, updateProjet.id());
        assertEquals("Projet modifié", updateProjet.sujet());

        CreateProjetDetailleRequest createDetail =
                new CreateProjetDetailleRequest(
                        "Description", "Java", 1000.0, date, reference
                );
        assertEquals("Description", createDetail.description());
        assertEquals("Java", createDetail.technologie());
        assertEquals(1000.0, createDetail.coutProvisoire());
        assertEquals(date, createDetail.dateDebut());
        assertEquals(reference, createDetail.projet());

        UpdateProjetDetailleRequest updateDetail =
                new UpdateProjetDetailleRequest(
                        4L, "Description modifiée", "Spring", 2000.0, date, reference
                );
        assertEquals(4L, updateDetail.id());
        assertEquals("Description modifiée", updateDetail.description());
        assertEquals("Spring", updateDetail.technologie());
        assertEquals(2000.0, updateDetail.coutProvisoire());
        assertEquals(date, updateDetail.dateDebut());
        assertEquals(reference, updateDetail.projet());

        assertEquals(1L, reference.id());
    }
}
