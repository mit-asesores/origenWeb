package mx.com.origen.facade;

import mx.com.origen.dao.LoginDAO;
import mx.com.origen.exception.MakeitException;
import mx.com.origen.to.MensajeTO;
import mx.com.origen.to.UsuarioTO;

public class LoginFacade {
	private static LoginFacade loginFacade;
	private LoginDAO loginDAO;
	
	private LoginFacade() throws MakeitException {
		loginDAO = new LoginDAO();
	}
	
	public static LoginFacade getInstance() throws MakeitException {
		if(loginFacade==null) {
			loginFacade = new LoginFacade();
		}
		return loginFacade;
	}
	
	public MensajeTO validaUsuario(UsuarioTO usuarioIN) throws MakeitException {
		return loginDAO.validaUsuario(usuarioIN);
	}
	
	public MensajeTO modificaPwdUsuario(UsuarioTO usuarioIN) throws MakeitException {
		return loginDAO.modificaPwdUsuario(usuarioIN);
	}
		
}
