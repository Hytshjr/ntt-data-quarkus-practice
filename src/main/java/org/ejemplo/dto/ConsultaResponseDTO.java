package org.ejemplo.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConsultaResponseDTO {
    private String dni;
    private Double tipoCambioCompra;
    private Double tipoCambioVenta;
    private String mensaje;
}
