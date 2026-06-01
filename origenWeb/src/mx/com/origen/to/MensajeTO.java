package mx.com.origen.to;

/**
 * Clase TO de un Mensaje.
 * 
 * @author MakeIT Soluciones en Tecnologías de la Información S.A. de C.V.
 * @since 27/06/2016
 */

import java.io.Serializable;

public class MensajeTO implements Serializable {


	private static final long serialVersionUID = 8842586270642056766L;
	public static final int SATISFACTORIO		= 1;
	public static final int ERROR				= -1;
	
	private int idMensaje;
	private String mensaje;
	
	public MensajeTO() {
		
	}
	
	public MensajeTO(int idMensaje, String mensaje) {
		this.idMensaje = idMensaje;
		this.mensaje = mensaje;
	}
	
	public int getIdMensaje() {
		return idMensaje;
	}
	public void setIdMensaje(int idMensaje) {
		this.idMensaje = idMensaje;
	}
	public String getMensaje() {
		return mensaje;
	}
	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

}
