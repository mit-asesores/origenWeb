package mx.com.origen.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class ServiceLocator {

	public static String jdbcOrigen = "java:comp/env/jdbc/origenWeb";
	
	private static ServiceLocator serviceLocator;
	private Map<String, Object> cache;
	private InitialContext context;
	
	private ServiceLocator() {
		try {
			this.context = new InitialContext();
			this.cache = Collections.synchronizedMap(new HashMap<String, Object>());
		} catch (NamingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static ServiceLocator getInstance(){
		if(serviceLocator==null){
			serviceLocator = new ServiceLocator();
		}
		return serviceLocator;
	}
	

	public Connection getConnection(String jndi) throws Exception{
		
		Object valor = null;
		
		try{
			if(this.cache.containsKey(jndi)){
				valor = cache.get(jndi);
			} else{
				valor = context.lookup(jndi);
				cache.put(jndi, valor);
			}
		}catch(NamingException e) {
			throw new Exception("Error al buscar la connecion: " + jndi);
		}
		
		return ((DataSource)valor).getConnection();
//		return getConnection();
	}
	
	private Connection getConnection(){
		
		Connection conn = null;
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			
			String url = "jdbc:mysql://localhost:3306/origenWeb";
			String user = "root";
			String pwd = "toor";
			
			
			conn = DriverManager.getConnection(url, user, pwd);
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return conn;
		
	}

}
