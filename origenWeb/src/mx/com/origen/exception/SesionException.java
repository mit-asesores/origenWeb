package mx.com.origen.exception;

public class SesionException extends RuntimeException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public SesionException() {
        super("La sesión es inválida, ingrese al sistema nuevamente.");
    }
	
	public SesionException(String mensaje) {
        super(mensaje);
    }
}