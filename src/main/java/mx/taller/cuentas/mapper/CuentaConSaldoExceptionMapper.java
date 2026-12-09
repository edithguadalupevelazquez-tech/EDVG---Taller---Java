package mx.taller.cuentas.mapper;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import mx.taller.cuentas.dto.ErrorDto;
import mx.taller.cuentas.exception.CuentaConSaldoException;

@Provider
public class CuentaConSaldoExceptionMapper
        implements ExceptionMapper<CuentaConSaldoException> {

    @Override
    public Response toResponse(CuentaConSaldoException exception) {

        ErrorDto errorDto = new ErrorDto(
            "CUENTA_CON_SALDO",
            exception.getMessage()
        );

        return Response.status(Response.Status.CONFLICT)
            .entity(errorDto)
            .type(MediaType.APPLICATION_JSON)
            .build();
    }
}