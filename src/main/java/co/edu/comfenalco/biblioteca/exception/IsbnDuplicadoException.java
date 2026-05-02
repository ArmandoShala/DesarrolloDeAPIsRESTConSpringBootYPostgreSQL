package co.edu.comfenalco.biblioteca.exception;

public class IsbnDuplicadoException extends RuntimeException {

    public IsbnDuplicadoException(String isbn) {
        super("Ya existe un libro registrado con el ISBN " + isbn);
    }
}
