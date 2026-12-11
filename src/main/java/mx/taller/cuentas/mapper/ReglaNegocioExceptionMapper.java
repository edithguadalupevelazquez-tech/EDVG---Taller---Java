package mx.taller.cuentas.mapper;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import mx.taller.cuentas.dto.ErrorDto;
import mx.taller.cuentas.exception.ReglaNegocioException;

@Provider
public class ReglaNegocioExceptionMapper
        implements ExceptionMapper<ReglaNegocioException> {

    @Override
    public Response toResponse(ReglaNegocioException exception) {

        String codigo = exception.getClass()
            .getSimpleName()
            .replaceFirst("Exception$", "")
            .replaceAll("([a-z])([A-Z])", "$1_$2")
            .toUpperCase(java.util.Locale.ROOT);

        ErrorDto errorDto = new ErrorDto(
            codigo,
            exception.getMessage()
        );

        return Response.status(Response.Status.CONFLICT)
            .entity(errorDto)
            .type(MediaType.APPLICATION_JSON)
            .build();
    }
}