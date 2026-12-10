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
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl projetService;

    private Projet projet(Long id, String sujet) {
        Projet p = new Projet();
        p.setId(id);
        p.setSujet(sujet);
        return p;
    }

    @Test
    void addProjet_sauvegardeEtRetourneLeProjet() {
        Projet p = projet(null, "DevOps");
        when(projetRepository.save(p)).thenReturn(projet(1L, "DevOps"));

        Projet result = projetService.addProjet(p);

        assertEquals(1L, result.getId());
        assertEquals("DevOps", result.getSujet());
        verify(projetRepository).save(p);
    }

    @Test
    void updateProjet_sauvegardeLeProjet() {
        Projet p = projet(1L, "Nouveau sujet");
        when(projetRepository.save(p)).thenReturn(p);

        assertEquals("Nouveau sujet", projetService.updateProjet(p).getSujet());
    }

    @Test
    void deleteProjet_appelleDeleteById() {
        projetService.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById_trouve() {
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet(1L, "DevOps")));

        assertEquals("DevOps", projetService.getProjetById(1L).getSujet());
    }

    @Test
    void getProjetById_introuvableRetourneNull() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(99L));
    }

    @Test
    void getAllProjets_retourneLaListe() {
        when(projetRepository.findAll()).thenReturn(List.of(projet(1L, "A"), projet(2L, "B")));

        assertEquals(2, projetService.getAllProjets().size());
    }
}
