package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    @Test
    void addProjet() {
        Projet projet = Projet.builder().sujet("Application web").build();
        when(projetRepository.save(projet)).thenReturn(projet);

        assertSame(projet, projetService.addProjet(projet));
        verify(projetRepository).save(projet);
    }

    @Test
    void updateProjet() {
        Projet projet = Projet.builder().id(1L).sujet("Projet modifié").build();
        when(projetRepository.save(projet)).thenReturn(projet);

        assertSame(projet, projetService.updateProjet(projet));
        verify(projetRepository).save(projet);
    }

    @Test
    void deleteProjet() {
        projetService.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById() {
        Projet projet = Projet.builder().id(1L).sujet("Application web").build();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));

        assertSame(projet, projetService.getProjetById(1L));
    }

    @Test
    void getProjetByIdWhenNotFound() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(99L));
    }

    @Test
    void getAllProjets() {
        List<Projet> projets = List.of(
                Projet.builder().id(1L).sujet("Projet A").build(),
                Projet.builder().id(2L).sujet("Projet B").build()
        );
        when(projetRepository.findAll()).thenReturn(projets);

        assertEquals(2, projetService.getAllProjets().size());
    }
}
