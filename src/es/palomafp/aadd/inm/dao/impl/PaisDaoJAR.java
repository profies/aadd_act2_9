package es.palomafp.aadd.inm.dao.impl;

import java.util.List;

import es.palomafp.aadd.inm.dao.IPaisDAO;
import es.palomafp.aadd.inm.excepcion.CineException;
import es.palomafp.aadd.inm.vo.Continente;
import es.palomafp.aadd.inm.vo.Pais;
import inm.mapamundi.dao.impl.PaisINMDaoJDBC;
import inm.mapamundi.inm.dao.IPaisINMDAO;

/**
 *
 * PaisDaoGeneral: Clase que representa la implementación de un Pais
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 2 oct 2025
 */

public class PaisDaoJAR implements IPaisDAO {

	@Override
	public Pais obtenerPaisPorId(int identificadorPais) throws CineException {
		Pais pais = null;
		IPaisINMDAO paisINMDAO = new PaisINMDaoJDBC();
		try {
			inm.mapamundi.vo.Pais paisINM = paisINMDAO.obtenerPaisPorID(identificadorPais);

			if (paisINM != null) {
				// Información del Continente
				Continente continente = new Continente();
				continente.setCodigo(paisINM.getContinente().getCodigo());
				continente.setNombre(paisINM.getContinente().getNombre());

				// Información del País
				pais = new Pais();
				pais.setIdentificador(identificadorPais);
				pais.setNombre(paisINM.getNombre());
				pais.setCapital(paisINM.getCapital());

				pais.setContinente(continente);
			}
		} catch (Exception e) {
			throw new CineException(e, getClass(), CineException.ERROR_CONSULTA);
		}
		return pais;
	}

	@Override
	public void actualizarPais(Pais pais) throws CineException {
		IPaisINMDAO paisINMDAO = new PaisINMDaoJDBC();
		try {
			// Información del País
			inm.mapamundi.vo.Pais paisINM = new inm.mapamundi.vo.Pais();
			paisINM.setIdentificador(pais.getIdentificador());
			paisINM.setNombre(pais.getNombre());
			paisINM.setCapital(pais.getCapital());
			// Información del Continente
			inm.mapamundi.vo.Continente continenteINM = new inm.mapamundi.vo.Continente();
			continenteINM.setCodigo(pais.getContinente().getCodigo());
			continenteINM.setNombre(pais.getContinente().getNombre());
			paisINM.setContinente(continenteINM);

			paisINMDAO.actualizarPais(paisINM);
		} catch (Exception e) {
			throw new CineException(e, getClass(), CineException.ERROR_ACTUALIZACION);
		}
	}

	@Override
	public List<Pais> obtenerListaPaisesAmericanosEmpiezanSa() throws CineException {
		List<Pais> listaPaises = null;
		IPaisINMDAO paisINMDAO = new PaisINMDaoJDBC();
		try {
			List<inm.mapamundi.vo.Pais> listaPaisesINM = paisINMDAO.obtenerListaPaisesAmericanosEmpiezanSa();
			if (listaPaisesINM != null) {
				listaPaises = new java.util.ArrayList<Pais>();
				for (inm.mapamundi.vo.Pais paisINM : listaPaisesINM) {
					// Información del Continente
					Continente continente = new Continente();
					continente.setCodigo(paisINM.getContinente().getCodigo());
					continente.setNombre(paisINM.getContinente().getNombre());

					// Información del País
					Pais pais = new Pais();
					pais.setIdentificador(paisINM.getIdentificador());
					pais.setNombre(paisINM.getNombre());
					pais.setCapital(paisINM.getCapital());
					pais.setContinente(continente);

					listaPaises.add(pais);
				}
			}
		} catch (Exception e) {
			throw new CineException(e, getClass(), CineException.ERROR_CONSULTA);
		}
		return listaPaises;
	}

}
