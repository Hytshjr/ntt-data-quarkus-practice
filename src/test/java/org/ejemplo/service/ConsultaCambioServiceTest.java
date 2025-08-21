package org.ejemplo.service;

import org.ejemplo.repository.ConsultaCambioRepository;
import org.ejemplo.client.TipoCambioClient;
import org.ejemplo.dto.ConsultaResponseDTO;
import org.ejemplo.dto.TipoCambioExternoDTO;
import org.ejemplo.model.ConsultaCambio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class ConsultaCambioServiceTest {

    private ConsultaCambioService service;
    private ConsultaCambioRepository repository;
    private TipoCambioClient tipoCambioClient;

    @BeforeEach
    void setUp() {
        repository = mock(ConsultaCambioRepository.class);
        tipoCambioClient = mock(TipoCambioClient.class);
        service = new ConsultaCambioService();
        service.repository = repository;
        service.tipoCambioClient = tipoCambioClient;
    }

    @Test
    void testLimiteConsultas() {
        when(repository.contarConsultasHoyPorDni("123")).thenReturn(10L);

        ConsultaResponseDTO response = service.consultarTipoCambio("123");
        assertEquals("Límite de consultas alcanzado", response.getMensaje());
    }

    @Test
    void testConsultaExitosa() {
        when(repository.contarConsultasHoyPorDni("123")).thenReturn(2L);
        TipoCambioExternoDTO externo = new TipoCambioExternoDTO();
        // ...set valores de externo si es necesario...
        when(tipoCambioClient.obtenerTipoCambio()).thenReturn(externo);

        ConsultaResponseDTO response = service.consultarTipoCambio("123");
        assertNull(response.getMensaje());
        assertEquals("123", response.getDni());
        // ...agregar más asserts según los campos de externo...
        verify(repository).persist(any(ConsultaCambio.class));
    }
}
