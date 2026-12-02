package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    IProjetService service;

    @InjectMocks
    ProjetController controller;

    @Test
    void endpoints() {
        Projet p = Projet.builder().id(1L).sujet("DevOps").build();
        when(service.addProjet(p)).thenReturn(p);
        when(service.updateProjet(p)).thenReturn(p);
        when(service.getProjetById(1L)).thenReturn(p);
        when(service.getAllProjets()).thenReturn(Collections.singletonList(p));
        assertSame(p, controller.addProjet(p));
        assertSame(p, controller.updateProjet(p));
        assertSame(p, controller.getProjetById(1L));
        assertEquals(1, controller.getAllProjets().size());
        controller.deleteProjet(1L);
        verify(service).deleteProjet(1L);
    }
}
