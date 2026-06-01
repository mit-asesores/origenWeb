package mx.com.origen.facade;

import java.util.List;

import mx.com.origen.dao.UsuariosDAO;
import mx.com.origen.exception.MakeitException;
import mx.com.origen.to.MensajeTO;
import mx.com.origen.to.PerfilTO;
import mx.com.origen.to.UsuarioTO;


public class UsuariosFacade 
{
	private static UsuariosFacade facade;
	private UsuariosDAO usuarioDAO;
	private UsuariosFacade() {
		usuarioDAO = new UsuariosDAO();
	}

	public static UsuariosFacade getInstance() {
		if(facade == null) {
			facade = new UsuariosFacade();
		}
		return facade;
	}
	
	//INSERTA USUARIOS
	public MensajeTO altaUsuario(UsuarioTO usuarioTO, UsuarioTO usuarioMovimiento) throws MakeitException {
		return usuarioDAO.altaUsuario(usuarioTO, usuarioMovimiento);
	}
	
	//ELIMINA USUARIO
	public MensajeTO bajaUsuario(UsuarioTO usuarioTO, UsuarioTO usuarioMovimiento) throws MakeitException {
		return usuarioDAO.bajaUsuario(usuarioTO, usuarioMovimiento);
	}
	
	//MODIFICA USUARIO
	public MensajeTO modificaUsuario(UsuarioTO usuarioTO, int isEditaPwd, UsuarioTO usuarioMovimiento) throws MakeitException {
		return usuarioDAO.modificaUsuario(usuarioTO, isEditaPwd, usuarioMovimiento);
	}
	
	//CONSULTA USUARIOS	
	public UsuarioTO consultaUsuario(UsuarioTO usuarioIN) throws MakeitException {
		return usuarioDAO.consultaUsuario(usuarioIN);
	}
	
	//BUSCA USUARIOS
	public List<UsuarioTO> buscaUsuarios(UsuarioTO usuarioIN) throws MakeitException {
		return usuarioDAO.buscaUsuarios(usuarioIN);
	}
	
	//BUSCA PERFILES
	public List<PerfilTO> buscaPerfiles(PerfilTO perfilIN) throws MakeitException {
		return usuarioDAO.buscaPerfiles(perfilIN);
	}	
	
	public MensajeTO actualizarTokenResetPwd(UsuarioTO usuarioIN) throws MakeitException {
		return usuarioDAO.actualizarTokenResetPwd(usuarioIN);
	}
	
	public UsuarioTO buscaUsuarioPorTokenResetPwd(String token) throws MakeitException {
		return usuarioDAO.buscaUsuarioPorTokenResetPwd(token);
	}
}