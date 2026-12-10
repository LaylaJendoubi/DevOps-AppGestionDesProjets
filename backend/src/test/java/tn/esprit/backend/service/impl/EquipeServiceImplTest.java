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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;

    @Mock
    EntrepriseRepository entrepriseRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl equipeService;

    private Equipe equipe(Long id, String nom) {
        Equipe e = new Equipe();
        e.setId(id);
        e.setNom(nom);
        e.setProjets(new ArrayList<>());
        return e;
    }

    @Test
    void addEquipe_sauvegarde() {
        Equipe e = equipe(null, "Backend");
        when(equipeRepository.save(e)).thenReturn(equipe(1L, "Backend"));

        assertEquals(1L, equipeService.addEquipe(e).getId());
        verify(equipeRepository).save(e);
    }

    @Test
    void updateEquipe_sauvegarde() {
        Equipe e = equipe(1L, "Frontend");
        when(equipeRepository.save(e)).thenReturn(e);

        assertEquals("Frontend", equipeService.updateEquipe(e).getNom());
    }

    @Test
    void deleteEquipe_appelleDeleteById() {
        equipeService.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeById_trouve() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe(1L, "Backend")));

        assertEquals("Backend", equipeService.getEquipeById(1L).getNom());
    }

    @Test
    void getEquipeById_introuvableRetourneNull() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(99L));
    }

    @Test
    void getAllEquipes_retourneLaListe() {
        when(equipeRepository.findAll()).thenReturn(List.of(equipe(1L, "A"), equipe(2L, "B")));

        assertEquals(2, equipeService.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise_retourneLesEquipes() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(equipe(1L, "A")));

        assertEquals(1, equipeService.getEquipesByEntreprise(5L).size());
    }

    @Test
    void assignEquipeToEntreprise_associeLEntreprise() {
        Equipe e = equipe(1L, "Backend");
        Entreprise ent = new Entreprise();
        ent.setId(5L);
        ent.setNom("ESPRIT");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.of(ent));
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(inv -> inv.getArgument(0));

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 5L);

        assertEquals("ESPRIT", result.getEntreprise().getNom());
    }

    @Test
    void assignEquipeToProjet_ajouteLeProjet() {
        Equipe e = equipe(1L, "Backend");
        Projet p = new Projet();
        p.setId(3L);
        p.setSujet("DevOps");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(p));
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(inv -> inv.getArgument(0));

        Equipe result = equipeService.assignEquipeToProjet(1L, 3L);

        assertEquals(1, result.getProjets().size());
        assertEquals("DevOps", result.getProjets().get(0).getSujet());
    }
}
