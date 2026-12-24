package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    @Test
    void addEntreprise() {
        Entreprise entreprise = Entreprise.builder().nom("Esprit").build();
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        assertSame(entreprise, entrepriseService.addEntreprise(entreprise));
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void updateEntreprise() {
        Entreprise entreprise = Entreprise.builder().id(1L).nom("Esprit Updated").build();
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        assertSame(entreprise, entrepriseService.updateEntreprise(entreprise));
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void deleteEntreprise() {
        entrepriseService.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseById() {
        Entreprise entreprise = Entreprise.builder().id(1L).nom("Esprit").build();
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));

        assertSame(entreprise, entrepriseService.getEntrepriseById(1L));
    }

    @Test
    void getEntrepriseByIdWhenNotFound() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(entrepriseService.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprises() {
        List<Entreprise> entreprises = List.of(
                Entreprise.builder().id(1L).nom("Esprit").build(),
                Entreprise.builder().id(2L).nom("Sopra").build()
        );
        when(entrepriseRepository.findAll()).thenReturn(entreprises);

        assertEquals(2, entrepriseService.getAllEntreprises().size());
        verify(entrepriseRepository).findAll();
    }
}
