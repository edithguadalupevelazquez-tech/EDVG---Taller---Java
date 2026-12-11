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
import mx.taller.cuentas.dto.ClienteRequestDto;
import mx.taller.cuentas.model.Cliente;
import mx.taller.cuentas.service.ClienteService;

@Component
@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteResource {

    private final ClienteService clienteService;

    public ClienteResource(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GET
    public List<Cliente> listar() {
        return clienteService.listar();
    }

    @GET
    @Path("/{id}")
    public Cliente consultar(@PathParam("id") Long id) {
        return clienteService.buscarPorId(id);
    }

    @POST
    public Response crear(
            ClienteRequestDto dto,
            @Context UriInfo uriInfo) {

        Cliente cliente = clienteService.crear(
            dto.nombre(),
            dto.correo()
        );

        URI location = uriInfo.getAbsolutePathBuilder()
            .path(cliente.getId().toString())
            .build();

        return Response.created(location)
            .entity(cliente)
            .build();
    }

    @PUT
    @Path("/{id}")
    public Cliente actualizar(
            @PathParam("id") Long id,
            ClienteRequestDto dto) {

        return clienteService.actualizar(
            id,
            dto.nombre(),
            dto.correo()
        );
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Long id) {

        clienteService.eliminar(id);

        return Response.noContent().build();
    }
}