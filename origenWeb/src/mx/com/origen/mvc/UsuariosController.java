package mx.com.origen.mvc;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import mx.com.origen.exception.MakeitException;
import mx.com.origen.exception.SesionException;
import mx.com.origen.facade.UsuariosFacade;
import mx.com.origen.to.MensajeTO;
import mx.com.origen.to.PerfilTO;
import mx.com.origen.to.UsuarioTO;
import mx.com.origen.utils.Constantes;



@Controller
public class UsuariosController {
	private static Logger logger = LogManager.getLogger(UsuariosController.class);
	
	@RequestMapping({"/usuarios.do"})
	public String usuarios(HttpServletRequest request, ModelMap modelMap) {
		logger.info("Inicia usuarios");
		
		HttpSession session = request.getSession(false);
		if(session == null || session.getAttribute("usuarioTO") == null){
			throw new SesionException();
		}
		
		UsuariosFacade usuariosFacade = UsuariosFacade.getInstance();
		
		try {
			
			
			PerfilTO perfilTO = new PerfilTO();
			perfilTO.setEstatus(Constantes.ESTATUS_ACTIVO);
			
			List<PerfilTO> perfiles = usuariosFacade.buscaPerfiles(perfilTO);
			modelMap.addAttribute("perfiles", perfiles);
			
			
		} catch (MakeitException e) {
			MensajeTO mensajeTO = new MensajeTO();
			mensajeTO.setIdMensaje(e.getId());
			mensajeTO.setMensaje(e.getMessage());
			modelMap.addAttribute("mensajeErrorTO", mensajeTO);
			return "comunes/error";
		}
		
		return "usuarios/usuarios";		
	}
	
	/**
	 * Método utilizado para consultar a los usuarios activos en el sistema
	 * 
	 * @param request, Interfaz para proporcionar información a solicitud de servlets HTTP.
	 * @param modelMap, Implementación de Map para uso en la construcción de un modelo de datos en interfaces de usuario.
	 * @return El nombre del result al que se va a redirigir.
	 */
	@RequestMapping({"/buscaUsuarios.do"})
	public String buscaUsuarios(HttpServletRequest request, @ModelAttribute UsuarioTO usuarioIN,
			@ModelAttribute PerfilTO perfilTO, ModelMap modelMap){
		logger.info("Inicia buscaUsuarios");
		HttpSession session = request.getSession(false);
		if(session == null || session.getAttribute("usuarioTO") == null){
			throw new SesionException();
		}
		
		List<UsuarioTO> usuarios = null;
		UsuariosFacade usuariosFacade = UsuariosFacade.getInstance();
		
		try {
			usuarioIN.setPerfil(perfilTO);
			usuarios = usuariosFacade.buscaUsuarios(usuarioIN);
			modelMap.addAttribute("usuarios", usuarios);
						
		} catch (MakeitException e) {
			MensajeTO mensajeTO = new MensajeTO();
			mensajeTO.setIdMensaje(e.getId());
			mensajeTO.setMensaje(e.getMessage());
			modelMap.addAttribute("mensajeErrorTO", mensajeTO);
			return "comunes/error";
		}		
		return "usuarios/resultUsuarios";		
	}
	
	@RequestMapping({"/muestraModuloAltaUsuario.do"})
	public String muestraModuloAltaUsuario(HttpServletRequest request, ModelMap modelMap){
		logger.info("Inicia muestraModuloAltaUsuario");
		HttpSession session = request.getSession(false);
		if(session == null || session.getAttribute("usuarioTO") == null){
			throw new SesionException();
		}
		UsuariosFacade usuariosFacade = UsuariosFacade.getInstance();
		
		try {
			PerfilTO perfilTO = new PerfilTO();
			perfilTO.setEstatus(Constantes.ESTATUS_ACTIVO);
			
			//PuestoTO puestoTO = new PuestoTO();
			//puestoTO.setEstatus(Constantes.ESTATUS_ACTIVO);
			
			List<PerfilTO> perfiles = usuariosFacade.buscaPerfiles(perfilTO);
			
			modelMap.addAttribute("perfiles", perfiles);
			
		} catch (MakeitException e) {
			MensajeTO mensajeTO = new MensajeTO();
			mensajeTO.setIdMensaje(e.getId());
			mensajeTO.setMensaje(e.getMessage());
			modelMap.addAttribute("mensajeErrorTO", mensajeTO);
			return "comunes/error";
		}
		
		return "usuarios/altaUsuario";
	}
	
	/**
	 * Método utilizado para agregar nuevos usuarios
	 * @param request, Interfaz para proporcionar información a solicitud de servlets HTTP.
	 * @param modelMap, Implementación de Map para uso en la construcción de un modelo de datos en interfaces de usuario.
	 * @return El nombre del result al que se va a redirigir.
	 */
	@RequestMapping({"/altaUsuario.do"})
	public String altaUsuario(HttpServletRequest request,			
			@ModelAttribute UsuarioTO usuarioIN, 
			@ModelAttribute PerfilTO perfilIN, 
			ModelMap modelMap){
		logger.info("Inicia altaUsuario");
		HttpSession session = request.getSession(false);
		if(session == null || session.getAttribute("usuarioTO") == null){
			throw new SesionException();
		}
		UsuariosFacade usuariosFacade = UsuariosFacade.getInstance();
		MensajeTO mensajeTO = new MensajeTO();
		
		try {
			UsuarioTO usuarioTO = (UsuarioTO) session.getAttribute("usuarioTO");
			
			usuarioIN.setEstatus(Constantes.ESTATUS_ACTIVO);
			usuarioIN.setPerfil(perfilIN);
			
			mensajeTO = usuariosFacade.altaUsuario(usuarioIN, usuarioTO);
			if(mensajeTO.getIdMensaje() == MensajeTO.ERROR) {
				modelMap.addAttribute("mensajeErrorTO", mensajeTO);
				return "comunes/error";
			}
			
		} catch (MakeitException e) {
			mensajeTO.setIdMensaje(e.getId());
			mensajeTO.setMensaje(e.getMessage());
			modelMap.addAttribute("mensajeErrorTO", mensajeTO);
			return "comunes/error";
		}

		modelMap.addAttribute("mensaje", mensajeTO.getMensaje());		
		return "comunes/request_ajax";
	}
	
	/**
	 * Método que muestra el modulo de actualizacion de usuarios.
	 * 
	 * @param request, Interfaz para proporcionar información a solicitud de servlets HTTP.
	 * @param modelMap, Implementación de Map para uso en la construcción de un modelo de datos en interfaces de usuario.
	 * @return El nombre del result al que se va a redirigir.
	 */
	
	@RequestMapping({"/muestraModuloActualizacionUsuario.do"})
	public String muestraModuloActualizacionUsuario(HttpServletRequest request, 
			@ModelAttribute UsuarioTO usuarioIN, ModelMap modelMap){
		logger.info("Inicia muestraModuloActualizacionUsuario");
		HttpSession session = request.getSession(false);
		if(session == null || session.getAttribute("usuarioTO") == null){
			throw new SesionException();
		}
		UsuariosFacade usuariosFacade = UsuariosFacade.getInstance();
		
		try {
			PerfilTO perfilTO = new PerfilTO();
			perfilTO.setEstatus(Constantes.ESTATUS_ACTIVO);
			List<PerfilTO> perfiles = usuariosFacade.buscaPerfiles(perfilTO);
			
			usuarioIN.setEstatus(Constantes.ESTATUS_NA);
			UsuarioTO usuarioTO = usuariosFacade.consultaUsuario(usuarioIN);
			
			modelMap.addAttribute("perfiles", perfiles);
			modelMap.addAttribute("usuarioTO", usuarioTO);
			
		} catch (MakeitException e) {
			MensajeTO mensajeTO = new MensajeTO();
			mensajeTO.setIdMensaje(e.getId());
			mensajeTO.setMensaje(e.getMessage());
			modelMap.addAttribute("mensajeErrorTO", mensajeTO);
			return "comunes/error";
		}
		
		return "usuarios/modificaUsuario";
	}
	
	/**
	 * Método que muestra el modulo de actualizacion de usuarios ya con valores.
	 * 
	 * @param request, Interfaz para proporcionar información a solicitud de servlets HTTP.
	 * @param modelMap, Implementación de Map para uso en la construcción de un modelo de datos en interfaces de usuario.
	 * @return El nombre del result al que se va a redirigir.
	 */
	
	@RequestMapping({"/actualizacionUsuario.do"})
	public String actualizacionUsuario(HttpServletRequest request, ModelMap modelMap, @ModelAttribute UsuarioTO usuarioIN, 
			@ModelAttribute PerfilTO perfilIN){
		logger.info("Inicia actualizacionUsuario");
		HttpSession session = request.getSession(false);
		if(session == null || session.getAttribute("usuarioTO") == null){
			throw new SesionException();
		}
		UsuariosFacade usuariosFacade = UsuariosFacade.getInstance();
		MensajeTO mensajeTO = new MensajeTO();
		int isEditaPwd = Integer.parseInt(request.getParameter("isEditaPwd"));
		
		try {
			UsuarioTO usuarioTO = (UsuarioTO) session.getAttribute("usuarioTO");
			
			usuarioIN.setPerfil(perfilIN);
			
			mensajeTO = usuariosFacade.modificaUsuario(usuarioIN, isEditaPwd, usuarioTO);
			if(mensajeTO.getIdMensaje() == MensajeTO.ERROR) {
				modelMap.addAttribute("mensajeErrorTO", mensajeTO);
				return "comunes/error";
			}
			
		} catch (MakeitException e) {
			mensajeTO.setIdMensaje(e.getId());
			mensajeTO.setMensaje(e.getMessage());
			modelMap.addAttribute("mensajeErrorTO", mensajeTO);
			return "comunes/error";
		}

		modelMap.addAttribute("mensaje", mensajeTO.getMensaje());		
		return "comunes/request_ajax";
	}
	
	/**
	 * Método utilizado para inhabilitar o dar de baja a un usuario
	 * 
	 * @param request, Interfaz para proporcionar información a solicitud de servlets HTTP.
	 * @param modelMap, Implementación de Map para uso en la construcción de un modelo de datos en interfaces de usuario.
	 * @param usuarioTO, objeto que contiene el idUsuario que se elimina.
	 * @return El nombre del result al que se va a redirigir.
	 */
	@RequestMapping({"/bajaUsuario.do"})
	public String bajaUsuario(HttpServletRequest request, ModelMap modelMap,
			@ModelAttribute UsuarioTO usuarioIN){
		logger.info("Inicia bajaUsuario");
		HttpSession session = request.getSession(false);
		if(session == null || session.getAttribute("usuarioTO") == null){
			throw new SesionException();
		}
		MensajeTO mensajeTO = new MensajeTO();
		try {
			UsuarioTO usuarioTO = (UsuarioTO) session.getAttribute("usuarioTO");
			
			UsuariosFacade usuariosFacade = UsuariosFacade.getInstance();
			
			usuarioIN.setEstatus(Constantes.ESTATUS_INACTIVO);
			mensajeTO = usuariosFacade.bajaUsuario(usuarioIN, usuarioTO);
			
			if(mensajeTO.getIdMensaje() == MensajeTO.ERROR) {
				modelMap.addAttribute("mensajeErrorTO", mensajeTO);
				return "comunes/error";
			}
			
		} catch (MakeitException e) {
			mensajeTO.setIdMensaje(e.getId());
			mensajeTO.setMensaje(e.getMessage());
			modelMap.addAttribute("mensajeErrorTO", mensajeTO);
			return "comunes/error";
		} catch (Exception e) {
			mensajeTO.setIdMensaje(MensajeTO.ERROR);
			mensajeTO.setMensaje(e.getMessage());
			modelMap.addAttribute("mensajeErrorTO", mensajeTO);
			return "comunes/error";
		}
		modelMap.addAttribute("mensaje", mensajeTO.getMensaje());		
		return "comunes/request_ajax";
	}

}
