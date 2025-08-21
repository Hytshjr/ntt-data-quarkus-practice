package org.ejemplo.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoCambioExternoDTO {
    private Double compra;

    private Double venta;
}
