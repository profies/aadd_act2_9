package es.palomafp.aadd.inm.dao.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import es.palomafp.aadd.inm.dao.IPaisDAO;
import es.palomafp.aadd.inm.dao.IRepartoDAO;
import es.palomafp.aadd.inm.excepcion.CineException;
import es.palomafp.aadd.inm.gestor.GestorConexionJDBC;
import es.palomafp.aadd.inm.vo.Actor;
import es.palomafp.aadd.inm.vo.Director;
import es.palomafp.aadd.inm.vo.Pais;
import es.palomafp.aadd.inm.vo.Pelicula;
import es.palomafp.aadd.inm.vo.Reparto;

/**
 *
 * RepartoDaoGeneral: Clase que representa la implementación de un Reparto con
 * JDBC
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 2 oct 2025
 */

public class RepartoDaoJDBC implements IRepartoDAO {

	@Override
	public List<Reparto> obtenerListaRepartoPeliculasNombreActorTerminaT() throws CineException {
		List<Reparto> listaReparto = null;
		String sentenciaSQL = """
				select a.nombre as nombre_actor, a.id_pais as id_pais_actor,
						p.titulo as titulo_pelicula, p.id_pais as id_pais_pelicula,
						d.nombre as nombre_director, d.id_pais as id_pais_director, d.fecha_nacimiento as fecha_nacimiento_director
				from reparto r join actor a
					on r.id_actor =a.identificador
					join pelicula p
					on p.identificador  =r.id_pelicula
					join director d
					on p.id_director = d.identificador
				where p.identificador IN (SELECT re.id_pelicula
										from reparto re join actor ac
											on re.id_actor = ac.identificador
											join pelicula pe
											on re.id_pelicula = pe.identificador
										where ac.nombre like '%t');
				""";

		// try con recursos "cerrables": Connection, Statement, ResultSet
		try (Connection conexion = GestorConexionJDBC.obtenerConexionJDBC();
				PreparedStatement pstm = conexion.prepareStatement(sentenciaSQL);
				ResultSet resultado = pstm.executeQuery();) {
			listaReparto = new ArrayList<Reparto>();
			while (resultado.next()) {
				IPaisDAO paisDAO = new PaisDaoJAR();
				// Información del Actor
				String nombreActor = resultado.getString("nombre_actor");
				int idPaisNacimientoActor = resultado.getInt("id_pais_actor");
				Pais paisNacimientoActor = paisDAO.obtenerPaisPorId(idPaisNacimientoActor);
				Actor actor = new Actor();
				actor.setNombre(nombreActor);
				actor.setPaisNacimiento(paisNacimientoActor);

				// Información del Director
				String nombreDirector = resultado.getString("nombre_director");
				int idPaisNacimientoDirector = resultado.getInt("id_pais_director");
				Pais paisNacimientoDirector = paisDAO.obtenerPaisPorId(idPaisNacimientoDirector);
				Date fechaNacimientoDirector = resultado.getDate("fecha_nacimiento_director");
				Director director = new Director();
				director.setNombre(nombreDirector);
				director.setPaisNacimiento(paisNacimientoDirector);
				director.setFechaNacimiento(fechaNacimientoDirector);

				// Información de la Película
				String tituloPelicula = resultado.getString("titulo_pelicula");
				int idPaisLocalizacionPelicula = resultado.getInt("id_pais_pelicula");
				Pais paisLocalizacionPelicula = paisDAO.obtenerPaisPorId(idPaisLocalizacionPelicula);
				Pelicula pelicula = new Pelicula();
				pelicula.setTitulo(tituloPelicula);
				pelicula.setPaisLocalizacion(paisLocalizacionPelicula);
				pelicula.setDirector(director);

				// Completar los atributos de Reparto
				Reparto reparto = new Reparto();
				reparto.setActor(actor);
				reparto.setPelicula(pelicula);

				listaReparto.add(reparto);
			}
		} catch (SQLException e) {
			throw new CineException(e, getClass(), CineException.ERROR_CONSULTA);
		}
		return listaReparto;
	}

	@Override
	public List<Reparto> obtenerListaRepartoPeliculasNombreActorConPatron(String patron) throws CineException{
		List<Reparto> listaReparto = null;
		// try con recursos "cerrables": Connection, Statement, ResultSet
		try (Connection conexion = GestorConexionJDBC.obtenerConexionJDBC();
				CallableStatement cstmt = conexion.prepareCall("{call obtenerRepartoPeliculasPorActor(?)}");) {
			
			// El parámetro es el patrón por el que se va a buscar
			cstmt.setString(1, patron); 
			ResultSet resultado = cstmt.executeQuery();
			
			listaReparto = new ArrayList<Reparto>();
			while (resultado.next()) {
				IPaisDAO paisDAO = new PaisDaoJAR();
				// Información del Actor
				String nombreActor = resultado.getString("nombre_actor");
				int idPaisNacimientoActor = resultado.getInt("id_pais_actor");
				Pais paisNacimientoActor = paisDAO.obtenerPaisPorId(idPaisNacimientoActor);
				Actor actor = new Actor();
				actor.setNombre(nombreActor);
				actor.setPaisNacimiento(paisNacimientoActor);

				// Información del Director
				String nombreDirector = resultado.getString("nombre_director");
				int idPaisNacimientoDirector = resultado.getInt("id_pais_director");
				Pais paisNacimientoDirector = paisDAO.obtenerPaisPorId(idPaisNacimientoDirector);
				Date fechaNacimientoDirector = resultado.getDate("fecha_nacimiento_director");
				Director director = new Director();
				director.setNombre(nombreDirector);
				director.setPaisNacimiento(paisNacimientoDirector);
				director.setFechaNacimiento(fechaNacimientoDirector);

				// Información de la Película
				String tituloPelicula = resultado.getString("titulo_pelicula");
				int idPaisLocalizacionPelicula = resultado.getInt("id_pais_pelicula");
				Pais paisLocalizacionPelicula = paisDAO.obtenerPaisPorId(idPaisLocalizacionPelicula);
				Pelicula pelicula = new Pelicula();
				pelicula.setTitulo(tituloPelicula);
				pelicula.setPaisLocalizacion(paisLocalizacionPelicula);
				pelicula.setDirector(director);

				// Completar los atributos de Reparto
				Reparto reparto = new Reparto();
				reparto.setActor(actor);
				reparto.setPelicula(pelicula);

				listaReparto.add(reparto);
			}
		} catch (SQLException e) {
			throw new CineException(e, getClass(), CineException.ERROR_CONSULTA);
		}
		return listaReparto;
	}

}
