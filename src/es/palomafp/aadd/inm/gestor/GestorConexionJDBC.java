package es.palomafp.aadd.inm.gestor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import es.palomafp.aadd.inm.excepcion.CineException;

/**
 *
 * GestorConexionJDBC: Clase que realiza ....
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 6 nov 2025
 * 
 * 
 */

public class GestorConexionJDBC {

	// Constructor privado para evitar instanciación
	private GestorConexionJDBC() {
	}
	
	public static Connection obtenerConexionJDBC() throws CineException {
		Connection conexion = null;
		String driverJDBC= GestorFicheroConfiguracion.getValorDeConfiguracion("jdbc.driver");
		try {
			Class.forName(driverJDBC);

			String urlJDBC= GestorFicheroConfiguracion.getValorDeConfiguracion("jdbc.url");
			String usuario= GestorFicheroConfiguracion.getValorDeConfiguracion("jdbc.usuario");
			String password= GestorFicheroConfiguracion.getValorDeConfiguracion("jdbc.password");
			
			conexion=DriverManager.getConnection(urlJDBC, usuario, password);
		} catch (ClassNotFoundException | SQLException e) {
			throw new CineException(e, GestorConexionJDBC.class, CineException.ERROR_GESTION_CONEXION);
		}	
		return conexion;
	}
}

