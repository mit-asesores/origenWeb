package mx.com.origen.to;

public class PermisoTO {

	private int idPermiso;
	private String descripcion;
	private int estatus;
	
	private int idPerfil;
	private String permisosMultipleSelected;

	
	public int getIdPermiso() {
		return idPermiso;
	}
	public void setIdPermiso(int idPermiso) {
		this.idPermiso = idPermiso;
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
	public int getIdPerfil() {
		return idPerfil;
	}
	public void setIdPerfil(int idPerfil) {
		this.idPerfil = idPerfil;
	}
	public String getPermisosMultipleSelected() {
		return permisosMultipleSelected;
	}
	public void setPermisosMultipleSelected(String permisosMultipleSelected) {
		this.permisosMultipleSelected = permisosMultipleSelected;
	}
	
}
