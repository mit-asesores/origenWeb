package mx.com.origen.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import mx.com.origen.exception.MakeitException;
import mx.com.origen.to.MensajeTO;
import mx.com.origen.to.PerfilTO;
import mx.com.origen.to.UsuarioTO;
import mx.com.origen.utils.Constantes;
import mx.com.origen.utils.EncripcionUtils;
import mx.com.origen.utils.ServiceLocator;

public class UsuariosDAO {
	
	/**
	 * Método para dar de alta y realizar busquedas de un usuario.
	 * @param UsuarioIN, datos del usuarioTO a insertar.
	 * @return boolean, exitoso o no exitoso.
	 * @throws MakeitException, Subclase para manejar exepciones internas.
	 */
	public MensajeTO altaUsuario(UsuarioTO usuarioTO, UsuarioTO usuarioMovimiento) throws MakeitException {
		MensajeTO mensajeTO = null;
		
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet resultSet = null;
		
		StringBuilder query =  new StringBuilder(); 
		
		try {
			
			query.append("SELECT COUNT(*) ");
			query.append("FROM ").append(Constantes.SCHEMA).append("CTL_USUARIOS ");
			query.append("WHERE CVE_USUARIO = ? ");
			
			conn = ServiceLocator.getInstance().getConnection(ServiceLocator.jdbcOrigen);
			conn.setAutoCommit(false);
			
			stmt = conn.prepareStatement(query.toString());
			stmt.setString(1, usuarioTO.getCveUsuario());
			
			resultSet = stmt.executeQuery();
			
			boolean existeUsuario = false;
			
			if(resultSet .next()) {
				long count = resultSet.getLong(1);
				if(count > 0) {
					existeUsuario = true;
				}
			}
			
			if(!existeUsuario) {
				
				if(stmt != null) {	stmt.close();	}
				if(resultSet != null) {	resultSet.close();	}
				
				query = new StringBuilder();
				
				query.append("INSERT INTO ");
				query.append(Constantes.SCHEMA).append("CTL_USUARIOS ");
				query.append("(ID_PERFIL, NOMBRE, AP_PATERNO, AP_MATERNO, EMAIL, ");
				query.append("CVE_USUARIO, PWD, ESTATUS)");
				query.append(" VALUES ");
				query.append("(?,?,?,?,?,?,?,?)");
				
				int idx = 0;
				
				stmt = conn.prepareStatement(query.toString());
				
				stmt.setInt(++idx, usuarioTO.getPerfil().getIdPerfil());
				stmt.setString(++idx, usuarioTO.getNombre());
				stmt.setString(++idx, usuarioTO.getApPaterno());
				stmt.setString(++idx, usuarioTO.getApMaterno());
				stmt.setString(++idx, usuarioTO.getEmail());
				stmt.setString(++idx, usuarioTO.getCveUsuario());
				
				String pwdEncripted = EncripcionUtils.encriptar(usuarioTO.getPassword());
				usuarioTO.setPassword(pwdEncripted);
				
				stmt.setString(++idx, usuarioTO.getPassword());
				stmt.setInt(++idx, usuarioTO.getEstatus());
				
				stmt.executeUpdate();
				mensajeTO = new MensajeTO();
				mensajeTO.setIdMensaje(MensajeTO.SATISFACTORIO);
				mensajeTO.setMensaje("Se inserto satisfactoriamente el usuario.");
				
				
			} else { 
				mensajeTO = new MensajeTO();
				mensajeTO.setIdMensaje(MensajeTO.ERROR);
				mensajeTO.setMensaje("No es posible insertar el usuario, ya existe un usuario con cve de usuario: " + 
						usuarioTO.getCveUsuario() + ".");
			}
			
			conn.commit();
			
		} catch (Exception e) {
			try {	conn.rollback();	} catch (SQLException e1) {}	
			throw new MakeitException(MakeitException.ID_ERROR, "[UsuariosDAO.altaUsuario]:"+ e.toString());
		} finally {
			if(resultSet!= null) {	try {	resultSet.close();	} catch (SQLException e) {}	}
			if(stmt!= null) {	try {	stmt.close();	} catch (SQLException e) {}	}
			if(conn!= null) {	try { conn.setAutoCommit(true); 	conn.close();	} catch (SQLException e) {}	}
		}
		
		return mensajeTO;
	}
		
	/**
	 * Método para dar de baja un usuario.
	 * 
	 * @param IdUsuario, datos del usuario a eliminar.
	 * @return boolean, exitoso o no exitoso.
	 * @throws MakeitException, Subclase para manejar exepciones internas.
	 */
	public MensajeTO bajaUsuario(UsuarioTO usuarioTO, UsuarioTO usuarioMovimiento) throws MakeitException {
		MensajeTO mensajeTO = new MensajeTO();
		
		Connection conn = null;
		PreparedStatement stmt = null;
		
		StringBuilder query = new StringBuilder();
		
		query.append("DELETE FROM ");
		query.append(Constantes.SCHEMA).append("CTL_USUARIOS ");
		query.append("WHERE ID_USUARIO = ? ");
				
		try {
			conn = ServiceLocator.getInstance().getConnection(ServiceLocator.jdbcOrigen);
			conn.setAutoCommit(false);
			
			stmt = conn.prepareStatement(query.toString());
			stmt.setInt(1, usuarioTO.getIdUsuario());
			stmt.executeUpdate();
			
			mensajeTO.setIdMensaje(MensajeTO.SATISFACTORIO);
			mensajeTO.setMensaje(Constantes.CODIGO_RESPUESTA_ELIMINAR +": Se elimino el usuario satisfactoriamente.");
			
			conn.commit();
			
		} catch (SQLException e) {
			
			if(e.getErrorCode() == Constantes.MYSQL_ERROR_CODE_PARENTKEY_CONSTAINT) {
				query = new StringBuilder();
				
				query.append("UPDATE ");
				query.append(Constantes.SCHEMA).append("CTL_USUARIOS ");
				query.append("SET ESTATUS = ? ");
				query.append("WHERE ID_USUARIO = ? ");
				
				try {
					
					if(stmt != null) {
						stmt.close();
					}
					
					stmt = conn.prepareStatement(query.toString());
					
					stmt.setInt(1, Constantes.ESTATUS_INACTIVO);
					stmt.setInt(2, usuarioTO.getIdUsuario());
					
					stmt.executeUpdate();
					
					mensajeTO.setIdMensaje(MensajeTO.SATISFACTORIO);
					mensajeTO.setMensaje(Constantes.CODIGO_RESPUESTA_INACTIVAR +": Se inactivo satisfactoriamente el usuario.");
					
					
					conn.commit();
					
				} catch (SQLException e1) {
					throw new MakeitException(MakeitException.ID_ERROR, "[UsuariosDAO.bajaUsuario]:"+ e.toString());
				}
				
			} else {
				throw new MakeitException(MakeitException.ID_ERROR, "[UsuariosDAO.bajaUsuario]:"+ e.toString());
			}
		} catch (Exception e) {
			mensajeTO.setIdMensaje(MensajeTO.ERROR);
			mensajeTO.setMensaje("Error al eliminar el usuario.");
		} finally {
			if(stmt!= null) {	try {	stmt.close();	} catch (SQLException e) {}	}
			if(conn!= null) {	try { conn.setAutoCommit(true);	conn.close();	} catch (SQLException e) {}	}
		}
		
		return mensajeTO;
	}
	
	/**
	 * Método para modificar Usuarios.
	 * 
	 * @param IdUsuario, datos del  a eliminar.
	 * @return boolean, exitoso o no exitoso.
	 * @throws MakeitException, Subclase para manejar exepciones internas.
	 */
	
	public MensajeTO modificaUsuario(UsuarioTO usuarioTO, int isEditaPwd, UsuarioTO usuarioMovimiento) throws MakeitException {
		
		MensajeTO mensajeTO = null;
		
		Connection conn = null;
		PreparedStatement stmt = null;
		
		StringBuilder query = new StringBuilder();
		
		query.append("UPDATE CTL_USUARIOS ");
		query.append("SET ID_PERFIL = ?, NOMBRE = ?, AP_PATERNO = ?, ");
		query.append("AP_MATERNO = ?, EMAIL = ?, CVE_USUARIO = ?, ");		
		if(isEditaPwd == 1) {
			query.append("PWD = ?, ");
			query.append("TOKEN_RESET_PWD = ?, ");
		}		
		query.append("ESTATUS = ? ");
		query.append("WHERE ID_USUARIO = ?");
		
		try {	
			conn = ServiceLocator.getInstance().getConnection(ServiceLocator.jdbcOrigen);
			conn.setAutoCommit(false);
			
			stmt = conn.prepareStatement(query.toString());
			
			int idx = 0;
			stmt.setInt(++idx, usuarioTO.getPerfil().getIdPerfil());
			stmt.setString(++idx, usuarioTO.getNombre());
			stmt.setString(++idx, usuarioTO.getApPaterno());
			stmt.setString(++idx, usuarioTO.getApMaterno());
			stmt.setString(++idx, usuarioTO.getEmail());
			stmt.setString(++idx, usuarioTO.getCveUsuario());
			
			if(isEditaPwd == 1) {
				String pwdEncripted = EncripcionUtils.encriptar(usuarioTO.getPassword());
				usuarioTO.setPassword(pwdEncripted);
				
				stmt.setString(++idx, usuarioTO.getPassword());
				stmt.setNull(++idx, Types.NULL);
				stmt.setNull(++idx, Types.NULL);
			}
			
			stmt.setInt(++idx, usuarioTO.getEstatus());
			stmt.setInt(++idx, usuarioTO.getIdUsuario());
			
			stmt.executeUpdate();
			
			mensajeTO = new MensajeTO();
			mensajeTO.setIdMensaje(MensajeTO.SATISFACTORIO);
			mensajeTO.setMensaje("Se realizo la actualizacion de los datos del usuario satisfactoriamente");
			
			conn.commit();
			
		} catch (Exception e) {
			mensajeTO.setIdMensaje(MensajeTO.ERROR);
			mensajeTO.setMensaje("Error al modificar el usuario.");
			throw new MakeitException(MakeitException.ID_ERROR, "[UsuariosDAO.modificaUsuario]:"+ e.toString());
		} finally {
			if(stmt!= null) {	try {	stmt.close();	} catch (SQLException e) {}	}
			if(conn!= null) {	try { conn.setAutoCommit(true);	conn.close();	} catch (SQLException e) {}	}
		}
		return mensajeTO;
	}
	
	/**
	 * Método para consultar usuarios.
	 * 
	 * @param IdUsuario, datos del usuario a consultar.
	 * @return boolean, exitoso o no exitoso.
	 * @throws MakeitException, Subclase para manejar exepciones internas.
	 */
	
	public UsuarioTO consultaUsuario(UsuarioTO usuarioTO) throws MakeitException {
		
		List<UsuarioTO> usuarios = this.buscaUsuarios(usuarioTO);
		if(usuarios.size() > 0)
			return usuarios.get(0);
		
		return null;
	}
	
	public List<UsuarioTO> buscaUsuarios(UsuarioTO usuarioIN) throws MakeitException {
		Connection conn 		= null;
		PreparedStatement stmt 	= null;
		ResultSet resultSet 	= null;
		
		List<UsuarioTO> usuarios = new ArrayList<UsuarioTO>(0);
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT U.ID_USUARIO,U.ESTATUS AS ESTATUS_USUARIO,U.NOMBRE ,U.AP_PATERNO,");
		query.append("U.AP_MATERNO,U.EMAIL,U.CVE_USUARIO ,U.PWD,");
		query.append("P.ID_PERFIL, P.PERFIL AS PERFIL_DESC, P.ESTATUS AS ESTATUS_PERFIL ");
		query.append("FROM ").append(Constantes.SCHEMA).append("CTL_USUARIOS U ");
		query.append("INNER JOIN ").append(Constantes.SCHEMA).append("CTL_PERFILES P ON (U.ID_PERFIL = P.ID_PERFIL) ");
		query.append("WHERE U.ID_USUARIO IS NOT NULL AND U.ID_USUARIO > 0 AND U.CVE_USUARIO <> 'makeit' ");
		if(usuarioIN != null && usuarioIN.getIdUsuario() > 0)
			query.append("AND U.ID_USUARIO = ? ");
		if(usuarioIN.getNombre() != null && !usuarioIN.getNombre().equals(""))
			query.append("AND U.NOMBRE like ? ");
		if(usuarioIN.getApPaterno() != null && !usuarioIN.getApPaterno().equals(""))
			query.append("AND U.AP_PATERNO like ? ");
		if(usuarioIN.getApMaterno() != null && !usuarioIN.getApMaterno().equals(""))
			query.append("AND U.AP_MATERNO like ? ");
		if(usuarioIN.getCveUsuario() != null && !usuarioIN.getCveUsuario().equals(""))
			query.append("AND U.CVE_USUARIO like ? ");
		if(usuarioIN.getPerfil() != null && usuarioIN.getPerfil().getIdPerfil() != 0 && usuarioIN.getPerfil().getIdPerfil() != -1)
			query.append("AND U.ID_PERFIL = ? ");
		if(usuarioIN.getEstatus() > -1)
			query.append("AND U.ESTATUS = ? ");
		if(usuarioIN.getTokenResetPwd() != null && !usuarioIN.getTokenResetPwd().equals(""))
			query.append("AND U.TOKEN_RESET_PWD = ? ");
		
		
		try {
			conn = ServiceLocator.getInstance().getConnection(ServiceLocator.jdbcOrigen);
			stmt = conn.prepareStatement(query.toString());
			
			int i = 1;
			if(usuarioIN != null && usuarioIN.getIdUsuario() > 0)
				stmt.setInt(i++, usuarioIN.getIdUsuario());
			if(usuarioIN.getNombre() != null && !usuarioIN.getNombre().equals(""))
				stmt.setString(i++, "%"+ usuarioIN.getNombre() +"%");
			if(usuarioIN.getApPaterno() != null && !usuarioIN.getApPaterno().equals(""))
				stmt.setString(i++, "%"+ usuarioIN.getApPaterno() +"%");
			if(usuarioIN.getApMaterno() != null && !usuarioIN.getApMaterno().equals(""))
				stmt.setString(i++, "%"+ usuarioIN.getApMaterno() +"%");
			if(usuarioIN.getCveUsuario() != null && !usuarioIN.getCveUsuario().equals(""))
				stmt.setString(i++, "%"+ usuarioIN.getCveUsuario() +"%");
			if(usuarioIN.getPerfil() != null && usuarioIN.getPerfil().getIdPerfil() != 0 && usuarioIN.getPerfil().getIdPerfil() != -1)
				stmt.setInt(i++, usuarioIN.getPerfil().getIdPerfil());
			if(usuarioIN.getEstatus() > -1)
				stmt.setInt(i++, usuarioIN.getEstatus());
			if(usuarioIN.getTokenResetPwd() != null && !usuarioIN.getTokenResetPwd().equals(""))
				stmt.setString(i++, usuarioIN.getTokenResetPwd());
			
			resultSet = stmt.executeQuery();
			while(resultSet.next()){
				UsuarioTO usuarioTO = new UsuarioTO();
				
				usuarioTO.setIdUsuario(resultSet.getInt("ID_USUARIO"));
				usuarioTO.setNombre(resultSet.getString("NOMBRE"));
				usuarioTO.setApPaterno(resultSet.getString("AP_PATERNO"));
				usuarioTO.setApMaterno(resultSet.getString("AP_MATERNO"));
				usuarioTO.setEmail(resultSet.getString("EMAIL"));
				usuarioTO.setCveUsuario(resultSet.getString("CVE_USUARIO"));
				usuarioTO.setPassword(resultSet.getString("PWD"));
				usuarioTO.setEstatus(resultSet.getInt("ESTATUS_USUARIO"));
				
				PerfilTO perfilTO = new PerfilTO();
				perfilTO.setDescripcion(resultSet.getString("PERFIL_DESC"));
				perfilTO.setEstatus(resultSet.getInt("ESTATUS_PERFIL"));
				perfilTO.setIdPerfil(resultSet.getInt("ID_PERFIL"));
				
				usuarioTO.setPerfil(perfilTO);
				usuarios.add(usuarioTO);
			}
			
		} catch (Exception e) {
			MensajeTO mensajeTO = new MensajeTO();
			mensajeTO.setIdMensaje(MensajeTO.ERROR);
			mensajeTO.setMensaje("ERROR al buscar usuarios, " );
			
			throw new MakeitException(MakeitException.ID_ERROR, "[UsuariosDAO.buscaUsuarios]:"+ e.toString());
		} finally {
			if(resultSet!= null) {	try {	resultSet.close();	} catch (SQLException e) {}	}
			if(stmt!= null) {	try {	stmt.close();	} catch (SQLException e) {}	}
			if(conn!= null) {	try {	conn.close();	} catch (SQLException e) {}	}
		}
		
		return usuarios;
	}
	
	
	/**
	 * Método para consultar perfiles.
	 * 
	 * @param PerfilTO perfilIN, datos del perfil a consultar.
	 * @return boolean, exitoso o no exitoso.
	 * @return List<PerfilTO>, lista completa de perfiles.
	 * @throws MakeitException, Subclase para manejar exepciones internas.
	 */
	public List<PerfilTO> buscaPerfiles(PerfilTO perfilIN) throws MakeitException {
		Connection conn 		= null;
		PreparedStatement stmt 	= null;
		ResultSet resultSet 	= null;
		
		List<PerfilTO> perfiles = new ArrayList<PerfilTO>(0);
		
		StringBuilder query = new StringBuilder();
		
		query.append("SELECT P.ID_PERFIL, P.PERFIL, P.DESCRIPCION, P.ESTATUS ");
		query.append("FROM ").append(Constantes.SCHEMA).append("CTL_PERFILES P ");
		query.append("WHERE P.ID_PERFIL IS NOT NULL ");
		if(perfilIN != null && perfilIN.getIdPerfil() != 0)
			query.append("AND P.ID_PERFIL = ? ");
		if(perfilIN != null && perfilIN.getPerfil() != null && !perfilIN.getPerfil().equals(""))
			query.append("AND P.PERFIL like ? ");
		if(perfilIN != null && perfilIN.getDescripcion() != null && !perfilIN.getDescripcion().equals(""))
			query.append("AND P.DESCRIPCION like ? ");
		if(perfilIN != null && perfilIN.getEstatus() != 0)
			query.append("AND P.ESTATUS = ? ");
				
		try {
			conn = ServiceLocator.getInstance().getConnection(ServiceLocator.jdbcOrigen);
			stmt = conn.prepareStatement(query.toString());
			
			int i = 1;
			if(perfilIN != null && perfilIN.getIdPerfil() != 0)
				stmt.setInt(i++, perfilIN.getIdPerfil());
			if(perfilIN != null && perfilIN.getPerfil() != null && !perfilIN.getPerfil().equals(""))
				stmt.setString(i++, "%"+ perfilIN.getPerfil() +"%");
			if(perfilIN != null && perfilIN.getDescripcion() != null && !perfilIN.getDescripcion().equals(""))
				stmt.setString(i++, "%"+ perfilIN.getDescripcion() +"%");
			if(perfilIN != null && perfilIN.getEstatus() != 0)
				stmt.setInt(i++, perfilIN.getEstatus());
				
			resultSet = stmt.executeQuery();
			while(resultSet.next()){
				PerfilTO perfilTO = new PerfilTO();
				
				perfilTO.setPerfil(resultSet.getString("PERFIL"));
				perfilTO.setDescripcion(resultSet.getString("DESCRIPCION"));
				perfilTO.setEstatus(resultSet.getInt("ESTATUS"));
				perfilTO.setIdPerfil(resultSet.getInt("ID_PERFIL"));
				
				perfiles.add(perfilTO);
			}
			
		} catch (Exception e) {
			MensajeTO mensajeTO = new MensajeTO();
			mensajeTO.setIdMensaje(MensajeTO.ERROR);
			mensajeTO.setMensaje("ERROR al buscar perfiles, " );

			throw new MakeitException(MakeitException.ID_ERROR, "[UsuariosDAO.buscaPerfiles]:"+ e.toString());
		} finally {
			if(resultSet!= null) {	try {	resultSet.close();	} catch (SQLException e) {}	}
			if(stmt!= null) {	try {	stmt.close();	} catch (SQLException e) {}	}
			if(conn!= null) {	try {	conn.close();	} catch (SQLException e) {}	}
		}
		
		return perfiles;
	}
	
	/**
	 * Método para modificar Usuarios.
	 * 
	 * @param IdUsuario, datos del  a eliminar.
	 * @return boolean, exitoso o no exitoso.
	 * @throws BoxlityException, Subclase para manejar exepciones internas.
	 */
	
	public MensajeTO modificaPwdUsuario(UsuarioTO usuarioTO, UsuarioTO usuarioMovimiento) throws MakeitException {
		
		MensajeTO mensajeTO = null;
		
		Connection conn = null;
		PreparedStatement stmt = null;
		
		StringBuilder query = new StringBuilder();
		
		query.append("UPDATE ").append(Constantes.SCHEMA).append("CTL_USUARIOS ");
		query.append("SET PWD = ? ");
		query.append("WHERE ID_USUARIO = ? ");
		
		try {	
			conn = ServiceLocator.getInstance().getConnection(ServiceLocator.jdbcOrigen);
			conn.setAutoCommit(false);
			stmt = conn.prepareStatement(query.toString());
			
			int idx = 0;
			
			String pwdEncripted = EncripcionUtils.encriptar(usuarioTO.getPassword());
			usuarioTO.setPassword(pwdEncripted);
			stmt.setString(++idx, usuarioTO.getPassword());
			stmt.setInt(++idx, usuarioTO.getIdUsuario());
			
			stmt.executeUpdate();
			
			mensajeTO = new MensajeTO();
			mensajeTO.setIdMensaje(MensajeTO.SATISFACTORIO);
			mensajeTO.setMensaje("Se realizo la actualizacion de los datos del usuario satisfactoriamente");
			
			
			conn.commit();
			
		} catch (Exception e) {
			try {	conn.rollback();	} catch (SQLException e1) {}	
			throw new MakeitException(MakeitException.ID_ERROR, "[UsuariosDAO.modificaPwdUsuario]:"+ e.toString());
		} finally {
			if(stmt!= null) {	try {	stmt.close();	} catch (SQLException e) {}	}
			if(conn!= null) {	try { conn.setAutoCommit(true);	conn.close();	} catch (SQLException e) {}	}
		}
		return mensajeTO;
	}
	
	public MensajeTO actualizarTokenResetPwd(UsuarioTO usuarioIN) throws MakeitException {
		
		MensajeTO mensajeTO = null;
		
		Connection conn = null;
		PreparedStatement stmt = null;
		
		StringBuilder query = new StringBuilder();
		
		query.append("UPDATE ").append(Constantes.SCHEMA).append("CTL_USUARIOS ");
		query.append("SET TOKEN_RESET_PWD = ?, ");
		query.append("HORA_TOKEN = NOW() ");
		query.append("WHERE ID_USUARIO = ?");
		
		try {	
			conn = ServiceLocator.getInstance().getConnection(ServiceLocator.jdbcOrigen);
			stmt = conn.prepareStatement(query.toString());
			
			int idx = 0;
			
			stmt.setString(++idx, usuarioIN.getTokenResetPwd());
			stmt.setInt(++idx, usuarioIN.getIdUsuario());
			
			stmt.executeUpdate();
			
			mensajeTO = new MensajeTO();
			mensajeTO.setIdMensaje(MensajeTO.SATISFACTORIO);
			mensajeTO.setMensaje("Atualización de Token satisfactorio.");
			
		} catch (Exception e) {
			throw new MakeitException(MakeitException.ID_ERROR, "[UsuariosDAO.actualizarTokenResetPwd]:"+ e.toString());
		} finally {
			if(stmt!= null) {	try {	stmt.close();	} catch (SQLException e) {}	}
			if(conn!= null) {	try {	conn.close();	} catch (SQLException e) {}	}
		}
		return mensajeTO;
	}
	
	
	public UsuarioTO buscaUsuarioPorTokenResetPwd(String token) throws MakeitException {
		
		UsuarioTO usuarioTO = null;
		
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet resultSet = null;
		
		StringBuilder query = new StringBuilder();
		
		query.append("SELECT CVE_USUARIO, TIMESTAMPDIFF(HOUR, HORA_TOKEN, now()) AS HORAS, ESTATUS FROM ").append(Constantes.SCHEMA).append("CTL_USUARIOS ");
		query.append("WHERE TOKEN_RESET_PWD = ? ");
		
		try {	
			conn = ServiceLocator.getInstance().getConnection(ServiceLocator.jdbcOrigen);
			stmt = conn.prepareStatement(query.toString());
			
			int idx = 0;
			
			stmt.setString(++idx, token);			
			resultSet = stmt.executeQuery();
			if(resultSet.next()){
				usuarioTO = new UsuarioTO();
				usuarioTO.setCveUsuario(resultSet.getString("CVE_USUARIO"));
				if(resultSet.getInt("HORAS") <= 24 && resultSet.getInt("ESTATUS") != Constantes.ESTATUS_INACTIVO) {
					usuarioTO.setEstatus(Constantes.ESTATUS_ACTIVO);
				}
			}
						
		} catch (Exception e) {
			throw new MakeitException(MakeitException.ID_ERROR, "[UsuariosDAO.buscaUsuarioPorTokenResetPwd]:"+ e.toString());
		} finally {
			if(stmt!= null) {	try {	stmt.close();	} catch (SQLException e) {}	}
			if(conn!= null) {	try {	conn.close();	} catch (SQLException e) {}	}
		}
		return usuarioTO;
	}
}
