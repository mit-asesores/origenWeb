package mx.com.origen.utils;

/**
 * Clase Encripcion de utilerias.
 * 
 * @author MakeIT Soluciones en Tecnologías de la Información S.A. de C.V.
 * @since 27/06/2016
 */

import java.security.MessageDigest;

public class EncripcionUtils {
	
private static MessageDigest digester;
	
	public static String encriptar(String str) {
		
		StringBuffer hexString = new StringBuffer();
		
        try {
        	
        	if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("El texto no puede ser nulo o estar vacío");
            }
            digester = MessageDigest.getInstance("MD5"); 

            digester.update(str.getBytes());
            byte[] hash = digester.digest();
            
            for (int i = 0; i < hash.length; i++) {
                if ((0xff & hash[i]) < 0x10) {
                    hexString.append("0" + Integer.toHexString((0xFF & hash[i])));
                }
                else {
                    hexString.append(Integer.toHexString(0xFF & hash[i]));
                }
            }
        	
        } catch(Exception e) {
        	
        }
        return hexString.toString();
    }


}
