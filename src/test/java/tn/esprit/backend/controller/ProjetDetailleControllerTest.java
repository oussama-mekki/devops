package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    IProjetDetailleService service;

    @InjectMocks
    ProjetDetailleController controller;

    @Test
    void endpoints() {
        ProjetDetaille pd = ProjetDetaille.builder().id(1L).technologie("Spring").build();
        when(service.addProjetDetaille(pd)).thenReturn(pd);
        when(service.updateProjetDetaille(pd)).thenReturn(pd);
        when(service.getProjetDetailleById(1L)).thenReturn(pd);
        when(service.getAllProjetsDetailles()).thenReturn(Collections.singletonList(pd));
        when(service.getProjetDetaillesByProjet(2L)).thenReturn(Collections.singletonList(pd));
        when(service.assignProjetDetailleToProjet(1L, 2L)).thenReturn(pd);
        assertSame(pd, controller.addProjetDetaille(pd));
        assertSame(pd, controller.updateProjetDetaille(pd));
        assertSame(pd, controller.getProjetDetailleById(1L));
        assertEquals(1, controller.getAllProjetsDetailles().size());
        assertEquals(1, controller.getProjetDetaillesByProjet(2L).size());
        assertSame(pd, controller.assignProjetDetailleToProjet(1L, 2L));
        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }
}
