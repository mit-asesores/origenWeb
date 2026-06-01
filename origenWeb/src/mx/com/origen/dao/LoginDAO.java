package mx.com.origen.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import mx.com.origen.exception.MakeitException;
import mx.com.origen.to.MensajeTO;
import mx.com.origen.to.PerfilTO;
import mx.com.origen.to.PermisoTO;
import mx.com.origen.to.UsuarioTO;
import mx.com.origen.utils.Constantes;
import mx.com.origen.utils.EncripcionUtils;
import mx.com.origen.utils.ServiceLocator;


public class LoginDAO {
	
	/**
	 * Método para validar usuario y contraseña en el inicio de sesión
	 * 
	 * @param usuarioIN, datos del UsuarioTO a validar.
	 * @return UsuarioTO completo.
	 * @throws MakeitException, Subclase para manejar exepciones internas.
	 */
	public MensajeTO validaUsuario(UsuarioTO usuarioTO) throws MakeitException {
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet resultSet = null;
	
		MensajeTO mensajeTO = new MensajeTO();
		mensajeTO.setIdMensaje(MensajeTO.SATISFACTORIO);
		mensajeTO.setMensaje("Consulta de usuario satisfactoria.");
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT U.PWD,U.ID_USUARIO,U.ID_PERFIL,P.DESCRIPCION,U.NOMBRE,");
		query.append("U.AP_PATERNO,U.AP_MATERNO,U.EMAIL,U.ESTATUS,P.ESTATUS AS ESTATUS_PERFIL ");
		query.append("FROM ").append(Constantes.SCHEMA).append("CTL_USUARIOS U ");
		query.append("INNER JOIN ").append(Constantes.SCHEMA).append("CTL_PERFILES P ON (U.ID_PERFIL = P.ID_PERFIL) ");
		query.append("WHERE U.CVE_USUARIO = ? ");
		
		try {
			conn = ServiceLocator.getInstance().getConnection(ServiceLocator.jdbcOrigen);
			stmt = conn.prepareStatement(query.toString());
			stmt.setString(1, usuarioTO.getCveUsuario());
			
			resultSet = stmt.executeQuery();
			if(resultSet.next()) {
				usuarioTO.setIdUsuario(resultSet.getInt("ID_USUARIO"));
				
				PerfilTO perfilTO = new PerfilTO();
				perfilTO.setIdPerfil(resultSet.getInt("ID_PERFIL"));
				perfilTO.setDescripcion(resultSet.getString("DESCRIPCION"));
				perfilTO.setEstatus(resultSet.getInt("ESTATUS_PERFIL"));
				usuarioTO.setPerfil(perfilTO);
				
				usuarioTO.setNombre(resultSet.getString("NOMBRE"));
				usuarioTO.setApPaterno(resultSet.getString("AP_PATERNO"));
				usuarioTO.setApMaterno(resultSet.getString("AP_MATERNO"));
				usuarioTO.setEmail(resultSet.getString("EMAIL"));
				usuarioTO.setEstatus(resultSet.getInt("ESTATUS"));
				
				String pwd=resultSet.getString("PWD");
				String pwdEncripted = EncripcionUtils.encriptar(usuarioTO.getPassword());
				
				if(!pwdEncripted.equals(pwd)) {
					mensajeTO.setIdMensaje(MensajeTO.ERROR);
					mensajeTO.setMensaje("El password es incorrecto");
				}
				if(usuarioTO.getEstatus() == Constantes.ESTATUS_INACTIVO) {
					mensajeTO.setIdMensaje(MensajeTO.ERROR);
					mensajeTO.setMensaje("El usuario esta inactivo.");
				}
				if(usuarioTO.getPerfil().getEstatus() == Constantes.ESTATUS_INACTIVO) {
					mensajeTO.setIdMensaje(MensajeTO.ERROR);
					mensajeTO.setMensaje("El perfil esta inactivo.");
				}
				
				usuarioTO.setPermisos(obtienePermisos(conn,usuarioTO.getPerfil().getIdPerfil()));
			} else {
				mensajeTO.setIdMensaje(MensajeTO.ERROR);
				mensajeTO.setMensaje("El usuario: " + usuarioTO.getCveUsuario() + ", no existe.");
			}
									
			
		} catch (Exception e) {
			throw new MakeitException(MakeitException.ID_ERROR, e.toString());
		} finally {
			if(resultSet!= null) {	try {	resultSet.close();	} catch (SQLException e) {}	}
			if(stmt!= null) {	try {	stmt.close();	} catch (SQLException e) {}	}
			if(conn!= null) {	try {	conn.close();	} catch (SQLException e) {}	}
		}
		return mensajeTO;
	}
	
	private List<PermisoTO> obtienePermisos(Connection conn, int idPerfil) throws Exception {
		PreparedStatement stmt = null;
		ResultSet resultSet = null;
	
		List<PermisoTO> permisos = new ArrayList<PermisoTO>();	
		PermisoTO permisoTO = null;
		
		StringBuilder query = new StringBuilder();
		query.append(" SELECT P.ID_PERMISO, P.DESCRIPCION ");
		query.append(" FROM ").append(Constantes.SCHEMA).append("TBL_PERMISOS_PERFIL PP ");
		query.append(" INNER JOIN ").append(Constantes.SCHEMA).append("CTL_PERMISOS P ON (PP.ID_PERMISO = P.ID_PERMISO) ");
		query.append(" WHERE PP.ID_PERFIL = ? AND P.ESTATUS = ? ");
		
		try {
			stmt = conn.prepareStatement(query.toString());
			stmt.setInt(1, idPerfil);
			stmt.setInt(2, Constantes.ESTATUS_ACTIVO);
			
			resultSet = stmt.executeQuery();
			while (resultSet.next()) {
				permisoTO = new PermisoTO();

				permisoTO.setIdPermiso(resultSet.getInt("ID_PERMISO"));
				permisoTO.setDescripcion(resultSet.getString("DESCRIPCION"));

				permisos.add(permisoTO);
				
			}									
			
		} catch (Exception e) {
			throw new Exception();
		} finally {
			if(resultSet!= null) {	try {	resultSet.close();	} catch (SQLException e) {}	}
			if(stmt!= null) {	try {	stmt.close();	} catch (SQLException e) {}	}
		}
		return permisos;
	}
	
	public MensajeTO modificaPwdUsuario(UsuarioTO usuarioTO) throws MakeitException {
		
		MensajeTO mensajeTO = null;
		
		Connection conn = null;
		PreparedStatement stmt = null;
		
		StringBuilder query = new StringBuilder();
		
		query.append("UPDATE ").append(Constantes.SCHEMA).append(" CTL_MEDICOS ");
		query.append("SET PWD = ? ");
		query.append("WHERE ID_MEDICO = ? ");
		
		try {	
			conn = ServiceLocator.getInstance().getConnection(ServiceLocator.jdbcOrigen);
			stmt = conn.prepareStatement(query.toString());
			
			int idx = 0;
			
			String pwdEncripted = EncripcionUtils.encriptar(usuarioTO.getPassword());
			usuarioTO.setPassword(pwdEncripted);
			stmt.setString(++idx, usuarioTO.getPassword());
			stmt.setInt(++idx, usuarioTO.getIdUsuario());
			stmt.executeUpdate();
			
			mensajeTO = new MensajeTO();
			mensajeTO.setIdMensaje(MensajeTO.SATISFACTORIO);
			mensajeTO.setMensaje("Se actualizo satisfactoriamente la contraseña del usuario.");
			
		} catch (Exception e) {
			throw new MakeitException(MakeitException.ID_ERROR, "ERROR al actualizar la contraseña del usuario.");
		} finally {
			if(stmt!= null) {	try {	stmt.close();	} catch (SQLException e) {}	}
			if(conn!= null) {	try {	conn.close();	} catch (SQLException e) {}	}
		}
		return mensajeTO;
	}
	
}
