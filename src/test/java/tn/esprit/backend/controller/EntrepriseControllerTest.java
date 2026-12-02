package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    IEntrepriseService service;

    @InjectMocks
    EntrepriseController controller;

    @Test
    void crud() {
        Entreprise e = Entreprise.builder().id(1L).nom("Esprit").build();
        when(service.addEntreprise(e)).thenReturn(e);
        when(service.updateEntreprise(e)).thenReturn(e);
        when(service.getEntrepriseById(1L)).thenReturn(e);
        when(service.getAllEntreprises()).thenReturn(Collections.singletonList(e));
        assertSame(e, controller.addEntreprise(e));
        assertSame(e, controller.updateEntreprise(e));
        assertSame(e, controller.getEntrepriseById(1L));
        assertEquals(1, controller.getAllEntreprises().size());
        controller.deleteEntreprise(1L);
        verify(service).deleteEntreprise(1L);
    }
}
