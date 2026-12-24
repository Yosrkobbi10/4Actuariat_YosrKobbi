package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.*;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.service.*;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ControllerCoverageTest {

    @Test
    void entrepriseController_shouldCoverAllMethods() {
        IEntrepriseService service = mock(IEntrepriseService.class);
        EntrepriseController controller = new EntrepriseController(service);

        when(service.addEntreprise(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateEntreprise(any())).thenAnswer(i -> i.getArgument(0));

        Entreprise created = controller.addEntreprise(
                new CreateEntrepriseRequest("Entreprise A", "Tunis")
        );
        assertEquals("Entreprise A", created.getNom());
        assertEquals("Tunis", created.getAdresse());

        Entreprise updated = controller.updateEntreprise(
                new UpdateEntrepriseRequest(1L, "Entreprise B", "Sousse")
        );
        assertEquals(1L, updated.getId());
        assertEquals("Entreprise B", updated.getNom());

        controller.deleteEntreprise(1L);
        controller.getEntrepriseById(1L);
        controller.getAllEntreprises();

        verify(service).deleteEntreprise(1L);
        verify(service).getEntrepriseById(1L);
        verify(service).getAllEntreprises();
    }

    @Test
    void equipeController_shouldCoverAllMethodsAndReferences() {
        IEquipeService service = mock(IEquipeService.class);
        EquipeController controller = new EquipeController(service);

        when(service.addEquipe(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateEquipe(any())).thenAnswer(i -> i.getArgument(0));

        Equipe created = controller.addEquipe(
                new CreateEquipeRequest("Equipe A", "IT", new IdReference(10L))
        );
        assertEquals("Equipe A", created.getNom());
        assertEquals(10L, created.getEntreprise().getId());

        Equipe updated = controller.updateEquipe(
                new UpdateEquipeRequest(2L, "Equipe B", "Dev", new IdReference(20L))
        );
        assertEquals(2L, updated.getId());
        assertEquals(20L, updated.getEntreprise().getId());

        // Référence absente
        Equipe withoutReference = controller.addEquipe(
                new CreateEquipeRequest("Equipe C", "Test", null)
        );
        assertNull(withoutReference.getEntreprise());

        // Référence présente mais sans identifiant
        Equipe withoutId = controller.addEquipe(
                new CreateEquipeRequest("Equipe D", "Test", new IdReference(null))
        );
        assertNull(withoutId.getEntreprise());

        controller.deleteEquipe(1L);
        controller.getEquipeById(1L);
        controller.getAllEquipes();
        controller.getEquipesByEntreprise(10L);
        controller.assignEquipeToEntreprise(1L, 10L);
        controller.assignEquipeToProjet(1L, 5L);

        verify(service).deleteEquipe(1L);
        verify(service).getEquipeById(1L);
        verify(service).getAllEquipes();
        verify(service).getEquipesByEntreprise(10L);
        verify(service).assignEquipeToEntreprise(1L, 10L);
        verify(service).assignEquipeToProjet(1L, 5L);
    }

    @Test
    void projetController_shouldCoverAllMethods() {
        IProjetService service = mock(IProjetService.class);
        ProjetController controller = new ProjetController(service);

        when(service.addProjet(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateProjet(any())).thenAnswer(i -> i.getArgument(0));

        Projet created = controller.addProjet(
                new CreateProjetRequest("Projet A")
        );
        assertEquals("Projet A", created.getSujet());

        Projet updated = controller.updateProjet(
                new UpdateProjetRequest(3L, "Projet B")
        );
        assertEquals(3L, updated.getId());
        assertEquals("Projet B", updated.getSujet());

        controller.deleteProjet(3L);
        controller.getProjetById(3L);
        controller.getAllProjets();

        verify(service).deleteProjet(3L);
        verify(service).getProjetById(3L);
        verify(service).getAllProjets();
    }

    @Test
    void projetDetailleController_shouldCoverAllMethodsAndReferences() {
        IProjetDetailleService service = mock(IProjetDetailleService.class);
        ProjetDetailleController controller = new ProjetDetailleController(service);

        when(service.addProjetDetaille(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateProjetDetaille(any())).thenAnswer(i -> i.getArgument(0));

        LocalDate date = LocalDate.of(2026, 12, 24);

        ProjetDetaille created = controller.addProjetDetaille(
                new CreateProjetDetailleRequest(
                        "Description A", "Java", 1500.0, date, new IdReference(5L)
                )
        );
        assertEquals("Description A", created.getDescription());
        assertEquals("Java", created.getTechnologie());
        assertEquals(1500.0, created.getCoutProvisoire());
        assertEquals(date, created.getDateDebut());
        assertEquals(5L, created.getProjet().getId());

        ProjetDetaille updated = controller.updateProjetDetaille(
                new UpdateProjetDetailleRequest(
                        8L, "Description B", "Spring", 2000.0, date, new IdReference(6L)
                )
        );
        assertEquals(8L, updated.getId());
        assertEquals("Description B", updated.getDescription());
        assertEquals(6L, updated.getProjet().getId());

        // Référence absente
        ProjetDetaille withoutReference = controller.addProjetDetaille(
                new CreateProjetDetailleRequest("Description", "Java", 100.0, date, null)
        );
        assertNull(withoutReference.getProjet());

        // Référence présente mais sans identifiant
        ProjetDetaille withoutId = controller.addProjetDetaille(
                new CreateProjetDetailleRequest(
                        "Description", "Java", 100.0, date, new IdReference(null)
                )
        );
        assertNull(withoutId.getProjet());

        controller.deleteProjetDetaille(8L);
        controller.getProjetDetailleById(8L);
        controller.getAllProjetsDetailles();
        controller.getProjetDetaillesByProjet(5L);
        controller.assignProjetDetailleToProjet(8L, 5L);

        verify(service).deleteProjetDetaille(8L);
        verify(service).getProjetDetailleById(8L);
        verify(service).getAllProjetsDetailles();
        verify(service).getProjetDetaillesByProjet(5L);
        verify(service).assignProjetDetailleToProjet(8L, 5L);
    }
}
