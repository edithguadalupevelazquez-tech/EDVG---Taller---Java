package mx.taller.cuentas.exception;

public class CuentaNoEncontradaException
        extends RecursoNoEncontradoException {

    public CuentaNoEncontradaException(String message) {
        super(message);
    }
}