package mx.taller.cuentas.mapper;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import mx.taller.cuentas.dto.ErrorDto;
import mx.taller.cuentas.exception.DatoInvalidoException;

@Provider
public class DatoInvalidoExceptionMapper
        implements ExceptionMapper<DatoInvalidoException> {

    @Override
    public Response toResponse(DatoInvalidoException exception) {

        ErrorDto errorDto = new ErrorDto(
            "DATO_INVALIDO",
            exception.getMessage()
        );

        return Response.status(Response.Status.BAD_REQUEST)
            .entity(errorDto)
            .type(MediaType.APPLICATION_JSON)
            .build();
    }
}