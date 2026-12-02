package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    IEquipeService service;

    @InjectMocks
    EquipeController controller;

    @Test
    void endpoints() {
        Equipe e = Equipe.builder().id(1L).nom("Alpha").build();
        when(service.addEquipe(e)).thenReturn(e);
        when(service.updateEquipe(e)).thenReturn(e);
        when(service.getEquipeById(1L)).thenReturn(e);
        when(service.getAllEquipes()).thenReturn(Collections.singletonList(e));
        when(service.getEquipesByEntreprise(2L)).thenReturn(Collections.singletonList(e));
        when(service.assignEquipeToEntreprise(1L, 2L)).thenReturn(e);
        when(service.assignEquipeToProjet(1L, 3L)).thenReturn(e);
        assertSame(e, controller.addEquipe(e));
        assertSame(e, controller.updateEquipe(e));
        assertSame(e, controller.getEquipeById(1L));
        assertEquals(1, controller.getAllEquipes().size());
        assertEquals(1, controller.getEquipesByEntreprise(2L).size());
        assertSame(e, controller.assignEquipeToEntreprise(1L, 2L));
        assertSame(e, controller.assignEquipeToProjet(1L, 3L));
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }
}
