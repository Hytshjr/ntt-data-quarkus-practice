package org.ejemplo.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.ejemplo.repository.ConsultaCambioRepository;
import org.ejemplo.client.TipoCambioClient;
import org.ejemplo.dto.ConsultaResponseDTO;
import org.ejemplo.dto.TipoCambioExternoDTO;
import org.ejemplo.model.ConsultaCambio;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class ConsultaCambioService {

    @Inject
    ConsultaCambioRepository repository;

    @Inject
    @RestClient
    TipoCambioClient tipoCambioClient;

    @Transactional
    public ConsultaResponseDTO consultarTipoCambio(String dni) {
        long consultasHoy = repository.contarConsultasHoyPorDni(dni);
        if (consultasHoy >= 10) {
            return new ConsultaResponseDTO(dni, null, null, "Límite de consultas alcanzado");
        }
        TipoCambioExternoDTO externo = tipoCambioClient.obtenerTipoCambio();

        ConsultaCambio consulta = new ConsultaCambio(
            dni,
            LocalDate.now(),
            LocalDateTime.now()
        );
        repository.persist(consulta);

        return new ConsultaResponseDTO(
            dni,
            externo.getCompra(),
            externo.getVenta(),
            null
        );
    }
}
