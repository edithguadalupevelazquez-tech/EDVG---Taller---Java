package mx.taller.cuentas.exception;

public class CuentaNoEncontradaException extends ReglaNegocioException {

    public CuentaNoEncontradaException(String message) {
        super(message);
    }
}