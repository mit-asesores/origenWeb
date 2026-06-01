package mx.com.origen.mvc;

import org.apache.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;

import mx.com.origen.exception.ExceptionTO;
import mx.com.origen.exception.MakeitException;
import mx.com.origen.exception.SesionException;


@ControllerAdvice
public class ManejoExceptionesController {
	private static final Logger logger = Logger.getLogger(ManejoExceptionesController.class);
	
	@ExceptionHandler(MakeitException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ModelAndView handleMiExcepcion(MakeitException ex) {
       logExceptionChain(ex);
		
		ModelAndView modelAndView = new ModelAndView("/comunes/request_ajax");
		ExceptionTO mensajeErrorTO = new ExceptionTO();
		mensajeErrorTO.setMensaje(ex.getMessage());		
		modelAndView.addObject("mensaje", ex.getMsg()); 
        
		return modelAndView;
    }
	
	
	
	@ExceptionHandler(SesionException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
	public ModelAndView handleSesionExcepcion(SesionException ex) {
		logExceptionChain(ex);
		
		ModelAndView modelAndView = new ModelAndView("/comunes/error403");
		ExceptionTO mensajeErrorTO = new ExceptionTO();
		mensajeErrorTO.setMensaje(ex.getMessage());		
		modelAndView.addObject("mensajeErrorTO", mensajeErrorTO);
		
		
	    return modelAndView;
	}
	
	@ExceptionHandler(NullPointerException.class)
    public ResponseEntity<String> handleNullPointerException(NullPointerException ex) {
		logExceptionChain(ex);
		
        logger.error("Manejando NullPointerException: {}", ex);
        return new ResponseEntity<>("Se encontró un puntero nulo", HttpStatus.INTERNAL_SERVER_ERROR);
    }
	
	
	private void logExceptionChain(Exception ex) {
        logger.error("Excepción:", ex);
        //logger.error("Excepción: {"+ ex.getMessage() +"}");
        
        Throwable cause = ex.getCause();
        while (cause != null) {
            logger.error("Causa:", ex);
            cause = cause.getCause();
        }
        logger.error("-------------------------------------------------------------------------------");
    }
	
}
