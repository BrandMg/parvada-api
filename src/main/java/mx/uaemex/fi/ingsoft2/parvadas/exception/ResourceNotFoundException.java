package mx.uaemex.fi.ingsoft2.parvadas.exception;

public class ResourceNotFoundException
extends RuntimeException {

    public ResourceNotFoundException(
            String mensaje) {

        super(mensaje);
    }
}