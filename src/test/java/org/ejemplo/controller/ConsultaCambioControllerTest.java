package org.ejemplo.controller;

import org.ejemplo.service.ConsultaCambioService;
import org.ejemplo.dto.ConsultaResponseDTO;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class ConsultaCambioControllerTest {

    private ConsultaCambioController controller;
    private ConsultaCambioService service;

    @BeforeEach
    void setUp() {
        service = mock(ConsultaCambioService.class);
        controller = new ConsultaCambioController();
        controller.service = service;
    }

    @Test
    void testConsultarTipoCambio_DniBlank() {
        Response response = controller.consultarTipoCambio(" ");
        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), response.getStatus());
    }

    @Test
    void testConsultarTipoCambio_Limite() {
        ConsultaResponseDTO dto = new ConsultaResponseDTO("123", null, null, "Límite de consultas alcanzado");
        when(service.consultarTipoCambio("123")).thenReturn(dto);

        Response response = controller.consultarTipoCambio("123");
        assertEquals(429, response.getStatus());
    }

    @Test
    void testConsultarTipoCambio_Ok() {
        ConsultaResponseDTO dto = new ConsultaResponseDTO("123", 3.5, 3.6, null);
        when(service.consultarTipoCambio("123")).thenReturn(dto);

        Response response = controller.consultarTipoCambio("123");
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
    }
}
