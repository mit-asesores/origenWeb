package mx.com.origen.to;

/**
 * Clase TO de un Perfil.
 * 
 * @author MakeIT Soluciones en Tecnologías de la Información S.A. de C.V.
 * @since 27/06/2016
 */
public class PerfilTO {
	
	private int idPerfil;
	private String perfil;
	private String descripcion;
	private int estatus;

	public int getIdPerfil() {
		return idPerfil;
	}
	public void setIdPerfil(int idPerfil) {
		this.idPerfil = idPerfil;
	}
	public String getPerfil() {
		return perfil;
	}
	public void setPerfil(String perfil) {
		this.perfil = perfil;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public int getEstatus() {
		return estatus;
	}
	public void setEstatus(int estatus) {
		this.estatus = estatus;
	}
}
