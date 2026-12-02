package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl service;

    @Test
    void addProjet() {
        Projet p = Projet.builder().id(1L).sujet("DevOps").build();
        when(projetRepository.save(p)).thenReturn(p);
        assertEquals("DevOps", service.addProjet(p).getSujet());
    }

    @Test
    void updateProjet() {
        Projet p = Projet.builder().id(1L).sujet("CI/CD").build();
        when(projetRepository.save(p)).thenReturn(p);
        assertEquals("CI/CD", service.updateProjet(p).getSujet());
    }

    @Test
    void deleteProjet() {
        service.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById() {
        Projet p = Projet.builder().id(1L).build();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(p));
        when(projetRepository.findById(2L)).thenReturn(Optional.empty());
        assertSame(p, service.getProjetById(1L));
        assertNull(service.getProjetById(2L));
    }

    @Test
    void getAllProjets() {
        when(projetRepository.findAll()).thenReturn(Arrays.asList(new Projet(), new Projet(), new Projet()));
        assertEquals(3, service.getAllProjets().size());
    }
}
