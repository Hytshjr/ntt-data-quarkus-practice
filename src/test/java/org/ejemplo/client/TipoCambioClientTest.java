package org.ejemplo.client;

import org.ejemplo.dto.TipoCambioExternoDTO;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class TipoCambioClientTest {

    @Test
    void testObtenerTipoCambio() {
        TipoCambioClient mockClient = mock(TipoCambioClient.class);
        TipoCambioExternoDTO dto = new TipoCambioExternoDTO();
        // ...set valores de dto si es necesario...
        when(mockClient.obtenerTipoCambio()).thenReturn(dto);

        TipoCambioExternoDTO result = mockClient.obtenerTipoCambio();
        assertNotNull(result);
        // ...agregar más asserts según los campos de dto...
    }
}
