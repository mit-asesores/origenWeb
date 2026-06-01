package mx.com.origen.to;

import java.util.List;

/**
 * Clase TO de un usuario.
 * 
 * @author MakeIT Soluciones en Tecnologías de la Información S.A. de C.V.
 * @since 01/08/2023
 */
public class UsuarioTO {
	
	private int idUsuario;
	private String password;
	private String cveUsuario;
	private PerfilTO perfil;
	private String nombre;
	private String apPaterno;
	private String apMaterno;
	private String email;
	private int estatus;
	
	private List<PermisoTO> permisos;

	private String tokenResetPwd;
	
	
	public int getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getCveUsuario() {
		return cveUsuario;
	}
	public void setCveUsuario(String cveUsuario) {
		this.cveUsuario = cveUsuario;
	}
	public PerfilTO getPerfil() {
		return perfil;
	}
	public void setPerfil(PerfilTO perfil) {
		this.perfil = perfil;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApPaterno() {
		return apPaterno;
	}
	public void setApPaterno(String apPaterno) {
		this.apPaterno = apPaterno;
	}
	public String getApMaterno() {
		return apMaterno;
	}
	public void setApMaterno(String apMaterno) {
		this.apMaterno = apMaterno;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getEstatus() {
		return estatus;
	}
	public void setEstatus(int estatus) {
		this.estatus = estatus;
	}
	public List<PermisoTO> getPermisos() {
		return permisos;
	}
	public void setPermisos(List<PermisoTO> permisos) {
		this.permisos = permisos;
	}
	public String getTokenResetPwd() {
		return tokenResetPwd;
	}
	public void setTokenResetPwd(String tokenResetPwd) {
		this.tokenResetPwd = tokenResetPwd;
	}
}