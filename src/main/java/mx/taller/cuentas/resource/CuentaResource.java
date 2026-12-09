package mx.taller.cuentas.resource;

import java.net.URI;
import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import mx.taller.cuentas.dto.AbrirCuentaDto;
import mx.taller.cuentas.dto.ActualizarTitularDto;
import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.service.CuentaService;

@Component
@Path("/cuentas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CuentaResource {

    // Inyeccion de Spring
    private final CuentaService cuentaService;

    public CuentaResource(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    @GET
    public List<Cuenta> listar() {
        return cuentaService.listar();
    }

    @GET
    @Path("/{id}")
    public Cuenta consultar(@PathParam("id") Long id) {
        return cuentaService.consultar(id);
    }
    @PUT
@Path("/{id}")
public Cuenta actualizarTitular(
        @PathParam("id") Long id,
        ActualizarTitularDto dto) {

    return cuentaService.actualizarTitular(
        id,
        dto.titular()
    );
}
@DELETE
@Path("/{id}")
public Response cerrar(@PathParam("id") Long id) {

    cuentaService.cerrar(id);

    return Response.noContent().build();
}
@POST
public Response abrir(AbrirCuentaDto dto, @Context UriInfo uriInfo) {

    Cuenta cuenta = cuentaService.abrir(
        dto.titular(),
        dto.saldoInicial()
    );

    URI location = uriInfo.getAbsolutePathBuilder()
        .path(cuenta.getId().toString())
        .build();

    return Response.created(location)
        .entity(cuenta)
        .build();
}
}