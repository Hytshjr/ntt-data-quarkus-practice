package org.ejemplo.client;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.ejemplo.dto.TipoCambioExternoDTO;

@Path("/")
@RegisterRestClient(configKey = "tipo-cambio-api")
public interface TipoCambioClient {

    @GET
    @Path("/tipo-cambio/today.json")
    TipoCambioExternoDTO obtenerTipoCambio();
}
