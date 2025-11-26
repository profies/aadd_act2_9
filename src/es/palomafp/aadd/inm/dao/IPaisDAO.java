package es.palomafp.aadd.inm.dao;

import java.util.List;

import es.palomafp.aadd.inm.excepcion.CineException;
import es.palomafp.aadd.inm.vo.Pais;

/**
*
* IPaisDAO: Interfaz que representa las operaciones a realizar sobre Pais
* 
* @author Isidoro Nevares Martín - IES Virgen de la Paloma
* @date 2 oct 2025
*/
public interface IPaisDAO {
	Pais obtenerPaisPorId(int identificadorPais) throws CineException;
	void actualizarPais(Pais pais) throws CineException;
	List<Pais> obtenerListaPaisesAmericanosEmpiezanSa()throws CineException;
}
