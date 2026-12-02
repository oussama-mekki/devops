package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl service;

    @Test
    void addEntreprise() {
        Entreprise e = Entreprise.builder().id(1L).nom("Esprit").adresse("Tunis").build();
        when(entrepriseRepository.save(e)).thenReturn(e);
        assertEquals("Esprit", service.addEntreprise(e).getNom());
        verify(entrepriseRepository).save(e);
    }

    @Test
    void updateEntreprise() {
        Entreprise e = Entreprise.builder().id(1L).nom("Nouveau").build();
        when(entrepriseRepository.save(e)).thenReturn(e);
        assertEquals("Nouveau", service.updateEntreprise(e).getNom());
    }

    @Test
    void deleteEntreprise() {
        service.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseByIdFound() {
        Entreprise e = Entreprise.builder().id(1L).nom("Esprit").build();
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(e));
        assertSame(e, service.getEntrepriseById(1L));
    }

    @Test
    void getEntrepriseByIdNotFound() {
        when(entrepriseRepository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getEntrepriseById(9L));
    }

    @Test
    void getAllEntreprises() {
        List<Entreprise> list = Arrays.asList(new Entreprise(), new Entreprise());
        when(entrepriseRepository.findAll()).thenReturn(list);
        assertEquals(2, service.getAllEntreprises().size());
    }
}
