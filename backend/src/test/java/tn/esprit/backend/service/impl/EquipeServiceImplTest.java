package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    @Test
    void addEquipe() {
        Equipe equipe = Equipe.builder().nom("Equipe A").build();
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, equipeService.addEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void updateEquipe() {
        Equipe equipe = Equipe.builder().id(1L).nom("Equipe B").build();
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, equipeService.updateEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void deleteEquipe() {
        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeById() {
        Equipe equipe = Equipe.builder().id(1L).nom("Equipe A").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));

        assertSame(equipe, equipeService.getEquipeById(1L));
    }

    @Test
    void getEquipeByIdWhenNotFound() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(99L));
    }

    @Test
    void getAllEquipes() {
        List<Equipe> equipes = List.of(
                Equipe.builder().id(1L).nom("Equipe A").build(),
                Equipe.builder().id(2L).nom("Equipe B").build()
        );
        when(equipeRepository.findAll()).thenReturn(equipes);

        assertEquals(2, equipeService.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise() {
        List<Equipe> equipes = List.of(Equipe.builder().nom("Equipe A").build());
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(equipes);

        assertEquals(equipes, equipeService.getEquipesByEntreprise(5L));
        verify(equipeRepository).findByEntrepriseId(5L);
    }

    @Test
    void assignEquipeToEntreprise() {
        Equipe equipe = Equipe.builder().id(1L).build();
        Entreprise entreprise = Entreprise.builder().id(2L).nom("Esprit").build();

        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 2L);

        assertSame(entreprise, result.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjet() {
        Equipe equipe = Equipe.builder().id(1L).projets(new ArrayList<>()).build();
        Projet projet = Projet.builder().id(3L).sujet("Projet test").build();

        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 3L);

        assertTrue(result.getProjets().contains(projet));
        verify(equipeRepository).save(equipe);
    }
}
