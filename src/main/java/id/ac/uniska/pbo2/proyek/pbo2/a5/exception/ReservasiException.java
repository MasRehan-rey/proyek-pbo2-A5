package id.ac.uniska.pbo2.proyek.pbo2.a5.exception;

/** Base exception for application-level reservation errors. */
public class ReservasiException extends RuntimeException {
    public ReservasiException(String message) { super(message); }
    public ReservasiException(String message, Throwable cause) { super(message, cause); }
}
