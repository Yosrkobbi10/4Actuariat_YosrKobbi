package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void addProjetDetaille() {
        ProjetDetaille detail = ProjetDetaille.builder().description("Description").build();
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertSame(detail, projetDetailleService.addProjetDetaille(detail));
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void updateProjetDetaille() {
        ProjetDetaille detail = ProjetDetaille.builder().id(1L).description("Modifiée").build();
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertSame(detail, projetDetailleService.updateProjetDetaille(detail));
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void deleteProjetDetaille() {
        projetDetailleService.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleById() {
        ProjetDetaille detail = ProjetDetaille.builder().id(1L).description("Description").build();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(detail));

        assertSame(detail, projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void getProjetDetailleByIdWhenNotFound() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetDetailleService.getProjetDetailleById(99L));
    }

    @Test
    void getAllProjetsDetailles() {
        List<ProjetDetaille> details = List.of(
                ProjetDetaille.builder().id(1L).description("A").build(),
                ProjetDetaille.builder().id(2L).description("B").build()
        );
        when(projetDetailleRepository.findAll()).thenReturn(details);

        assertEquals(2, projetDetailleService.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet() {
        List<ProjetDetaille> details = List.of(
                ProjetDetaille.builder().description("Détail A").build()
        );
        when(projetDetailleRepository.findByProjetId(5L)).thenReturn(details);

        assertEquals(details, projetDetailleService.getProjetDetaillesByProjet(5L));
        verify(projetDetailleRepository).findByProjetId(5L);
    }

    @Test
    void assignProjetDetailleToProjet() {
        ProjetDetaille detail = ProjetDetaille.builder().id(1L).build();
        Projet projet = Projet.builder().id(2L).sujet("Projet test").build();

        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(detail));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        ProjetDetaille result = projetDetailleService.assignProjetDetailleToProjet(1L, 2L);

        assertSame(projet, result.getProjet());
        verify(projetDetailleRepository).save(detail);
    }
}
