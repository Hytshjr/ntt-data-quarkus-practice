package org.ejemplo.controller;

import jakarta.inject.Inject;
import jakarta.validation.constraints.NotBlank;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.ejemplo.service.ConsultaCambioService;
import org.ejemplo.dto.ConsultaResponseDTO;

@Path("/api/tipo-cambio")
@Produces(MediaType.APPLICATION_JSON)
public class ConsultaCambioController {

    @Inject
    ConsultaCambioService service;

    @GET
    public Response consultarTipoCambio(@QueryParam("dni") @NotBlank String dni) {
        if (dni == null || dni.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ConsultaResponseDTO(null, null, null, "El dni es obligatorio"))
                    .build();
        }
        ConsultaResponseDTO response = service.consultarTipoCambio(dni);
        if (response.getMensaje() != null && response.getMensaje().contains("Límite")) {
            return Response.status(429).entity(response).build();
        }
        return Response.ok(response).build();
    }
}
