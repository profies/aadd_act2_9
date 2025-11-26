package es.palomafp.aadd.inm.dao.impl;

import es.palomafp.aadd.inm.dao.IContinenteDAO;
import es.palomafp.aadd.inm.excepcion.CineException;
import es.palomafp.aadd.inm.vo.Continente;
import inm.mapamundi.inm.dao.IContinenteINMDAO;

/**
*
* ContinenteDaoGeneral: Clase que representa la implementación de un Continente
* 
* @author Isidoro Nevares Martín - IES Virgen de la Paloma
* @date 2 oct 2025
*/

public class ContinenteDaoJAR implements IContinenteDAO {


	@Override
	public void crearContinente(Continente continente) throws CineException {
		IContinenteINMDAO continenteINMDAO = new inm.mapamundi.dao.impl.ContinenteINMDaoJDBC();
		try {
			// Información del Continente
			inm.mapamundi.vo.Continente continenteINM = new inm.mapamundi.vo.Continente();
			continenteINM.setCodigo(continente.getCodigo());
			continenteINM.setNombre(continente.getNombre());
			continenteINMDAO.anyadirContinente(continenteINM);
		} catch (Exception e) {
			throw new CineException(e, getClass(), CineException.ERROR_INSERCION);
		}
	}

	@Override
	public void borrarContinente(String codigoContinente) throws CineException {
		IContinenteINMDAO continenteINMDAO = new inm.mapamundi.dao.impl.ContinenteINMDaoJDBC();
		try {
			continenteINMDAO.eliminarContinentePorCodigo(codigoContinente);
		} catch (Exception e) {
			throw new CineException(e, getClass(), CineException.ERROR_BORRADO);
		}
	}

}
