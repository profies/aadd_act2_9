package es.palomafp.aadd.inm.dao;

import es.palomafp.aadd.inm.excepcion.CineException;
import es.palomafp.aadd.inm.vo.Continente;

/**
 *
 * IContinenteDAO: Interfaz que representa las operaciones a realizar sobre
 * Continente
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 2 oct 2025
 */

public interface IContinenteDAO {

	public void crearContinente(Continente continente) throws CineException;

	public void borrarContinente(String codigoContinente) throws CineException;
}
