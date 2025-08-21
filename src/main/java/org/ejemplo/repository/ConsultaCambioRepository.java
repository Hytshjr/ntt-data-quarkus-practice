package org.ejemplo.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.ejemplo.model.ConsultaCambio;
import java.time.LocalDate;

@ApplicationScoped
public class ConsultaCambioRepository implements PanacheRepository<ConsultaCambio> {

    public long contarConsultasHoyPorDni(String dni) {
        LocalDate hoy = LocalDate.now();
        return count("dni = ?1 and fechaConsulta = ?2", dni, hoy);
    }
}
