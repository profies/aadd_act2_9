package es.palomafp.aadd.inm.dao;

import es.palomafp.aadd.inm.excepcion.CineException;

/**
*
* IActrorDAO: Interfaz que representa las operaciones a realizar sobre Actor
* 
* @author Isidoro Nevares Martín - IES Virgen de la Paloma
* @date 2 oct 2025
*/

public interface IActorDAO {
	int obtenerNumeroActoresPelicula(int idPelicula) throws CineException;
}
