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
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl entrepriseService;

    private Entreprise entreprise(Long id, String nom) {
        Entreprise e = new Entreprise();
        e.setId(id);
        e.setNom(nom);
        return e;
    }

    @Test
    void addEntreprise_sauvegarde() {
        Entreprise e = entreprise(null, "ESPRIT");
        when(entrepriseRepository.save(e)).thenReturn(entreprise(1L, "ESPRIT"));

        assertEquals(1L, entrepriseService.addEntreprise(e).getId());
    }

    @Test
    void updateEntreprise_sauvegarde() {
        Entreprise e = entreprise(1L, "ESPRIT Tunis");
        when(entrepriseRepository.save(e)).thenReturn(e);

        assertEquals("ESPRIT Tunis", entrepriseService.updateEntreprise(e).getNom());
    }

    @Test
    void deleteEntreprise_appelleDeleteById() {
        entrepriseService.deleteEntreprise(1L);

        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseById_trouve() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise(1L, "ESPRIT")));

        assertEquals("ESPRIT", entrepriseService.getEntrepriseById(1L).getNom());
    }

    @Test
    void getEntrepriseById_introuvableRetourneNull() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(entrepriseService.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprises_retourneLaListe() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(entreprise(1L, "A"), entreprise(2L, "B")));

        assertEquals(2, entrepriseService.getAllEntreprises().size());
    }
}
