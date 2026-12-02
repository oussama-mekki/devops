package tn.esprit.backend.service;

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
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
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
    EquipeServiceImpl service;

    @Test
    void addAndUpdateEquipe() {
        Equipe e = Equipe.builder().id(1L).nom("Alpha").specialite("Backend").build();
        when(equipeRepository.save(e)).thenReturn(e);
        assertEquals("Alpha", service.addEquipe(e).getNom());
        assertEquals("Backend", service.updateEquipe(e).getSpecialite());
        verify(equipeRepository, times(2)).save(e);
    }

    @Test
    void deleteEquipe() {
        service.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeById() {
        Equipe e = Equipe.builder().id(1L).build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(equipeRepository.findById(2L)).thenReturn(Optional.empty());
        assertSame(e, service.getEquipeById(1L));
        assertNull(service.getEquipeById(2L));
    }

    @Test
    void getAllEquipes() {
        when(equipeRepository.findAll()).thenReturn(Arrays.asList(new Equipe(), new Equipe()));
        assertEquals(2, service.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(Collections.singletonList(new Equipe()));
        List<Equipe> res = service.getEquipesByEntreprise(5L);
        assertEquals(1, res.size());
    }

    @Test
    void assignEquipeToEntreprise() {
        Equipe eq = Equipe.builder().id(1L).build();
        Entreprise en = Entreprise.builder().id(2L).nom("Esprit").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(eq));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(en));
        when(equipeRepository.save(eq)).thenReturn(eq);
        Equipe res = service.assignEquipeToEntreprise(1L, 2L);
        assertSame(en, res.getEntreprise());
    }

    @Test
    void assignEquipeToProjet() {
        Equipe eq = Equipe.builder().id(1L).build();
        eq.setProjets(new java.util.ArrayList<>());
        Projet p = Projet.builder().id(3L).build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(eq));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(p));
        when(equipeRepository.save(eq)).thenReturn(eq);
        Equipe res = service.assignEquipeToProjet(1L, 3L);
        assertTrue(res.getProjets().contains(p));
    }
}
