package mx.taller.cuentas.exception;

public class ClienteNoEncontradoException
        extends RecursoNoEncontradoException {

    public ClienteNoEncontradoException(String message) {
        super(message);
    }
}