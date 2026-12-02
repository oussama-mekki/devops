package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.util.Arrays;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;
    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl service;

    @Test
    void addAndUpdate() {
        ProjetDetaille pd = ProjetDetaille.builder().id(1L).technologie("Spring").coutProvisoire(1000.0).build();
        when(projetDetailleRepository.save(pd)).thenReturn(pd);
        assertEquals("Spring", service.addProjetDetaille(pd).getTechnologie());
        assertEquals(1000.0, service.updateProjetDetaille(pd).getCoutProvisoire().doubleValue());
    }

    @Test
    void delete() {
        service.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getById() {
        ProjetDetaille pd = ProjetDetaille.builder().id(1L).build();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetDetailleRepository.findById(2L)).thenReturn(Optional.empty());
        assertSame(pd, service.getProjetDetailleById(1L));
        assertNull(service.getProjetDetailleById(2L));
    }

    @Test
    void getAllAndByProjet() {
        when(projetDetailleRepository.findAll()).thenReturn(Arrays.asList(new ProjetDetaille(), new ProjetDetaille()));
        when(projetDetailleRepository.findByProjetId(4L)).thenReturn(Collections.singletonList(new ProjetDetaille()));
        assertEquals(2, service.getAllProjetsDetailles().size());
        assertEquals(1, service.getProjetDetaillesByProjet(4L).size());
    }

    @Test
    void assignToProjet() {
        ProjetDetaille pd = ProjetDetaille.builder().id(1L).build();
        Projet p = Projet.builder().id(4L).build();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetRepository.findById(4L)).thenReturn(Optional.of(p));
        when(projetDetailleRepository.save(pd)).thenReturn(pd);
        assertSame(p, service.assignProjetDetailleToProjet(1L, 4L).getProjet());
    }
}
