package mx.com.origen.mvc;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import mx.com.origen.exception.ExceptionTO;
import mx.com.origen.exception.MakeitException;
import mx.com.origen.exception.SesionException;
import mx.com.origen.facade.LoginFacade;
import mx.com.origen.facade.UsuariosFacade;
import mx.com.origen.to.MensajeTO;
import mx.com.origen.to.UsuarioTO;
import mx.com.origen.utils.Constantes;
import mx.com.origen.utils.EncripcionUtils;

/**
 * Clase MVC para Login
 * 
 * @author MakeIT Soluciones en Tecnologías de la Información S.A. de C.V.
 * @since 24/07/2023
 */

@Controller
public class LoginController {
	private static Logger logger = LogManager.getLogger(LoginController.class);
	
	/**
	 * Método que muestra el login
	 * 
	 * @param request, Interfaz para proporcionar información a solicitud de servlets HTTP.
	 * @param modelMap, Implementación de Map para uso en la construcción de un modelo de datos en interfaces de usuario.
	 * @return El nombre del result al que se va a redirigir.
	 */
	@RequestMapping({"/muestraLogin.do"})
	public String muestraLogin(HttpServletRequest request, ModelMap modelMap){
		
		return "login/login";
		
	}
	
	/**
	 * Método que muestra la forma para recuperar contraseña
	 * 
	 * @param request, Interfaz para proporcionar información a solicitud de servlets HTTP.
	 * @param modelMap, Implementación de Map para uso en la construcción de un modelo de datos en interfaces de usuario.
	 * @return El nombre del result al que se va a redirigir.
	 */
	@RequestMapping({"/recuperaPassword.do"})
	public String recuperaPassword(HttpServletRequest request, ModelMap modelMap){
		
		return "login/enviaCorreo";
		
	}
	
	@RequestMapping({"/resetPassword.do"})
	public String resetPassword(HttpServletRequest request, @RequestParam("token") String token, ModelMap modelMap){
			
		try {

			UsuariosFacade usuariosFacade = UsuariosFacade.getInstance();
			
			UsuarioTO usuarioTO = new UsuarioTO();
			usuarioTO.setTokenResetPwd(token);
			usuarioTO = usuariosFacade.buscaUsuarioPorTokenResetPwd(token);
			
			if(usuarioTO == null) {
				MensajeTO mensajeTO = new MensajeTO();
				mensajeTO.setIdMensaje(MensajeTO.ERROR);
				mensajeTO.setMensaje("Token inválido para recuperación de password.");
				modelMap.addAttribute("mensajeErrorTO", mensajeTO);
				
				return "comunes/error";
			} else if(usuarioTO.getEstatus() == Constantes.ESTATUS_INACTIVO) {
				MensajeTO mensajeTO = new MensajeTO();
				mensajeTO.setIdMensaje(MensajeTO.ERROR);
				mensajeTO.setMensaje("Token expirado para recuperación de password.");
				modelMap.addAttribute("mensajeErrorTO", mensajeTO);
				
				return "comunes/error";
			}			
			
			modelMap.addAttribute("token", token);
			modelMap.addAttribute("cveUsuario", usuarioTO.getCveUsuario());
		
		} catch (MakeitException e) {
			logger.error("[LoginController.resetPassword]:"+ e.toString());
			
			MensajeTO mensajeTO = new MensajeTO();
			mensajeTO.setIdMensaje(e.getId());
			mensajeTO.setMensaje(e.getMessage());
			
			modelMap.addAttribute("mensajeErrorTO", mensajeTO);
			return "comunes/error";
		}
		
		return "login/resetPass";
		
	}
	
	/**
	 * Método que resetea el password de cualquier usuario
	 * 
	 * @param request, Interfaz para proporcionar información a solicitud de servlets HTTP.
	 * @param modelMap, Implementación de Map para uso en la construcción de un modelo de datos en interfaces de usuario.
	 * @return El nombre del result al que se va a redirigir.
	 */
	@RequestMapping({"/reseteaPassword.do"})
	public String reseteaPassword(HttpServletRequest request, @ModelAttribute UsuarioTO usuarioIN, ModelMap modelMap){
		MensajeTO mensajeTO = new MensajeTO();
		UsuariosFacade usuariosFacade = UsuariosFacade.getInstance();
		
		try {
			UsuarioTO usuarioTO = new UsuarioTO();
			
			usuarioTO.setCveUsuario(usuarioIN.getCveUsuario());
			usuarioTO.setTokenResetPwd(usuarioIN.getTokenResetPwd());
			usuarioTO.setEstatus(Constantes.ESTATUS_ACTIVO);
			usuarioTO = usuariosFacade.consultaUsuario(usuarioTO);
			
			if (usuarioTO != null ) {
				usuarioTO.setPassword(usuarioIN.getPassword());
				mensajeTO = usuariosFacade.modificaUsuario(usuarioTO, 1, usuarioTO);
			} else {
				modelMap.addAttribute("mensaje", "Usuario inactivo o token incorrecto para recuperación de password.");
				return "comunes/request_ajax";
			}
					
			modelMap.addAttribute("mensaje", mensajeTO.getMensaje());
		} catch (MakeitException e) {
			logger.error("[LoginController.reseteaPassword]:"+ e.toString());
			
			mensajeTO = new MensajeTO();
			mensajeTO.setIdMensaje(e.getId());
			mensajeTO.setMensaje(e.getMessage());
			
			modelMap.addAttribute("mensajeErrorTO", mensajeTO);
			return "comunes/error";
		}
		
		return "comunes/request_ajax";
		
	}
	
	@RequestMapping({"/login.do"})
	public String login(@ModelAttribute UsuarioTO usuarioTO, HttpServletRequest request, ModelMap modelMap) {
		
		try {		
			LoginFacade facade = LoginFacade.getInstance();	
			//Metodo que realiza la validacion de usuario
			MensajeTO mensajeTO = facade.validaUsuario(usuarioTO);
			
			if(mensajeTO.getIdMensaje() == MensajeTO.ERROR) {
				throw new SesionException();
			}
			
			HttpSession session = request.getSession(false);
			session = request.getSession();
			session.setAttribute("usuarioTO", usuarioTO);
			
			
		} catch (MakeitException e) {
			throw new SesionException();
		}
		return "inicio/inicio";
	}

	@RequestMapping({"/logout.do"})
	public String logout(@ModelAttribute UsuarioTO usuarioTO, HttpServletRequest request) {
		
		HttpSession session = request.getSession();
		session.removeAttribute("usuarioTO");
		
		return "login/login";
	}
	
	@RequestMapping({"/enviaCorreoReset.do"})
	public String enviaCorreoReset(HttpServletRequest request, @ModelAttribute UsuarioTO usuarioIN, ModelMap modelMap){
		
		String mensaje = "";
		
		try {
			UsuariosFacade usuariosFacade = UsuariosFacade.getInstance();
			
			usuarioIN.setEstatus(Constantes.ESTATUS_NA);
			UsuarioTO usuarioTO = usuariosFacade.consultaUsuario(usuarioIN);
			
			if (usuarioTO != null) {
				if(usuarioTO.getEstatus() == Constantes.ESTATUS_INACTIVO) {
					mensaje = "La cuenta del usuario se encuentra inactiva.";
				} else {
					
					String tokenResetPwd = EncripcionUtils.encriptar(String.valueOf(System.currentTimeMillis()));
					usuarioTO.setTokenResetPwd(tokenResetPwd);
					
					usuariosFacade.actualizarTokenResetPwd(usuarioTO);
					
					// Envia correo
					//EmailUtils.enviaCorreoRecuperaContrasenia(usuarioTO.getEmail(), "Administración FERPANO - Cambio de Contraseña", "", usuarioTO.getTokenResetPwd());
					mensaje = "Se envio un correo electronico a la cuenta que proporciono, con las indicaciones para cambiar el password.";	
				}				
			} else {
				mensaje = "La clave de usuario que proporcionó no es valida.";
			}
					
			modelMap.addAttribute("mensaje", mensaje);
		} catch (MakeitException e) {
			logger.error("[LoginController.enviaCorreoReset]:"+ e.toString());
			
			MensajeTO mensajeTO = new MensajeTO();
			mensajeTO.setIdMensaje(e.getId());
			mensajeTO.setMensaje(e.getMessage());
			
			modelMap.addAttribute("mensajeErrorTO", mensajeTO);
			return "comunes/error";
		}
		
		return "comunes/request_ajax";
		
	}
	
	@RequestMapping({"/home.do"})
	public String home(HttpServletRequest request, ModelMap modelMap){
		logger.debug(">>> Home");
		HttpSession session = request.getSession(false);
		if(session == null || session.getAttribute("usuarioTO") == null){		
			ExceptionTO mensajeErrorTO = new ExceptionTO();
			mensajeErrorTO.setMensaje("La sesión ha terminado. Vuelva ingresar al sistema por favor");
			
			modelMap.addAttribute("mensajeErrorTO", mensajeErrorTO);
			return "comunes/error"; 			
		}
		
		
		return "inicio/pendientes";
	}
	
}
