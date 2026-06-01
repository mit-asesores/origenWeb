package mx.com.origen.exception;

/**
 * Subclase para manejar las excepciones internas.
 * 
 * @author MakeIT Soluciones en Tecnologías de la Información S.A. de C.V.
 * @since 27/06/2016
 */
public class MakeitException extends Exception {

	private static final long serialVersionUID = -6412778147811324439L;
	public static final int ID_EXITOSO	= 1;
	public static final int ID_ERROR	= -1;
	public static final int ID_ERROR_CONTROLADO = 0;
	public static final int ID_ERROR_CFDI = -2;
	private int id;
	private String msg;
	
	public MakeitException(int id, String msg) {
		super(msg);
		this.id = id;
		this.msg = msg;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}
	
}