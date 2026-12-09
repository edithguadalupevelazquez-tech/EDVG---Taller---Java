package mx.taller.cuentas.mapper;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import mx.taller.cuentas.dto.ErrorDto;
import mx.taller.cuentas.exception.CuentaNoEncontradaException;

@Provider
public class RecursoNoEncontradoExceptionMapper
        implements ExceptionMapper<CuentaNoEncontradaException> {

    @Override
    public Response toResponse(CuentaNoEncontradaException exception) {

        ErrorDto errorDto = new ErrorDto(
            "NO_ENCONTRADO",
            exception.getMessage()
        );

        return Response.status(Response.Status.NOT_FOUND)
            .entity(errorDto)
            .type("application/json")
            .build();
    }
}