package es.palomafp.aadd.inm.dao.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Types;

import es.palomafp.aadd.inm.dao.IActorDAO;
import es.palomafp.aadd.inm.excepcion.CineException;
import es.palomafp.aadd.inm.gestor.GestorConexionJDBC;

/**
 *
 * ActorDaoGeneral: Clase que representa la implementación de un Actor
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 2 oct 2025
 */

public class ActorDaoJDBC implements IActorDAO {

	@Override
	public int obtenerNumeroActoresPelicula(int idPelicula) throws CineException{
		int numeroActores = 0;
		// try con recursos "cerrables": Connection, Statement, ResultSet
		try (Connection conexion = GestorConexionJDBC.obtenerConexionJDBC();
				CallableStatement cstmt = conexion.prepareCall("{? = call obtenerNumeroActoresPelicula(?)}");) {

			// El parámetro de salida y el de entrada
		    cstmt.registerOutParameter(1, Types.INTEGER);
			cstmt.setInt(2, idPelicula);

			cstmt.execute();
			// Obtener el valor del parámetro de salida
			numeroActores= cstmt.getInt(1);
		} catch (Exception e) {
			throw new CineException(e, getClass(), CineException.ERROR_CONSULTA);
		}

		return numeroActores;
	}

}
