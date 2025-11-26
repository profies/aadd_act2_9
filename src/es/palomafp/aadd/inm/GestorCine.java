package es.palomafp.aadd.inm;

import java.util.List;

import es.palomafp.aadd.inm.dao.IActorDAO;
import es.palomafp.aadd.inm.dao.IContinenteDAO;
import es.palomafp.aadd.inm.dao.IPaisDAO;
import es.palomafp.aadd.inm.dao.IRepartoDAO;
import es.palomafp.aadd.inm.dao.impl.ActorDaoJDBC;
import es.palomafp.aadd.inm.dao.impl.ContinenteDaoJAR;
import es.palomafp.aadd.inm.dao.impl.PaisDaoJAR;
import es.palomafp.aadd.inm.dao.impl.RepartoDaoJDBC;
import es.palomafp.aadd.inm.excepcion.CineException;
import es.palomafp.aadd.inm.util.ConversorTiposDatosYFormatos;
import es.palomafp.aadd.inm.vo.Continente;
import es.palomafp.aadd.inm.vo.Pais;
import es.palomafp.aadd.inm.vo.Reparto;

/**
 *
 * GestorCine: Clase que se encarga de gestionar (Continente, Pais, Actor,
 * Director, Pelicula, Reparto)
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 2 oct 2025
 */
public class GestorCine {
	public static void main(String[] args) {
		GestorCine gc = new GestorCine();
		try {
			gc.imprimirRepartoPeliculasActorTerminaEnT();

			gc.imprimirNumeroActoresPelicula();

			gc.realizarTratamientoContinente();

			gc.realizarTratamientoPais();
		} catch (CineException e) {
			String mensajeError = "Error en la clase %s al realizar una operación de %s";
			String operacion = "Operación desconocida";
			int codigoError = e.getCodigoError();
			switch (codigoError) {
			case CineException.ERROR_GESTION_CONEXION:
				operacion = "Gestión de Conexión";
				break;
			case CineException.ERROR_CONSULTA:
				operacion = "Consulta";
				break;
			case CineException.ERROR_INSERCION:
				operacion = "Inserción";
				break;
			case CineException.ERROR_BORRADO:
				operacion = "Borrado";
				break;
			case CineException.ERROR_ACTUALIZACION:
				operacion = "Actualización";
				break;
			}
			mensajeError = String.format(mensajeError, e.getClaseOrigen().getName(), operacion);
			System.out.println(mensajeError);
			e.printStackTrace();
		}

	}

	private void imprimirNumeroActoresPelicula() throws CineException {
		IActorDAO iActorDAO = new ActorDaoJDBC();
		int idPelicula = 1; // Ejemplo: película con id 1
		System.out.println("Imprimir el número de actores en la película con id " + idPelicula);
		int numeroActores = iActorDAO.obtenerNumeroActoresPelicula(idPelicula);
		System.out.println("Número de actores en la película con id " + idPelicula + ": " + numeroActores);
	}

	private void imprimirRepartoPeliculasActorTerminaEnT() throws CineException {
		IRepartoDAO iRepartoDAO = new RepartoDaoJDBC();

		System.out.println("----- FIJO -----");
		List<Reparto> listaReparto = iRepartoDAO.obtenerListaRepartoPeliculasNombreActorTerminaT();
		imprimirReparto(listaReparto);

		System.out.println("----- Con patrón -----");

		List<Reparto> listaRepartoConPatron = iRepartoDAO.obtenerListaRepartoPeliculasNombreActorConPatron("%t");
		imprimirReparto(listaRepartoConPatron);

	}

	private void imprimirReparto(List<Reparto> listaReparto) throws CineException {
		for (Reparto reparto : listaReparto) {
//			System.out.println(reparto);
			String textoImprimir = """
					%s, que nació en %s (%s), participó en la película
					'%s', rodada en %s (%s) y dirigida por
					%s que nació en %s (%s) el %s.
					""";
			String fechaNacimientoFormateada = null;
			if (reparto.getPelicula().getDirector().getFechaNacimiento() != null) {
				fechaNacimientoFormateada = ConversorTiposDatosYFormatos
						.convertirDateAString(reparto.getPelicula().getDirector().getFechaNacimiento(), "dd/MM/yyyy");
			}
			textoImprimir = String.format(textoImprimir, reparto.getActor().getNombre(),
					reparto.getActor().getPaisNacimiento().getNombre(),
					reparto.getActor().getPaisNacimiento().getContinente().getNombre(),
					reparto.getPelicula().getTitulo(), reparto.getPelicula().getPaisLocalizacion().getNombre(),
					reparto.getPelicula().getPaisLocalizacion().getContinente().getNombre(),
					reparto.getPelicula().getDirector().getNombre(),
					reparto.getPelicula().getDirector().getPaisNacimiento().getNombre(),
					reparto.getPelicula().getDirector().getPaisNacimiento().getContinente().getNombre(),
					fechaNacimientoFormateada);
			System.out.println(textoImprimir);
		}
	}
	private void realizarTratamientoContinente() throws CineException {
		IContinenteDAO iContinenteDAO = new ContinenteDaoJAR();
		// Crear continente
		String codigoContinente = "06";
		Continente continente = new Continente();
		continente.setCodigo(codigoContinente);
		continente.setNombre("Antártida");
		iContinenteDAO.crearContinente(continente);
		System.out.println("Se ha creado el continente: " + continente);

		// Borrar continente
		iContinenteDAO.borrarContinente(codigoContinente);
		System.out.println("Se ha eliminado el continente con codigo: " + codigoContinente);
		
	}
	private void realizarTratamientoPais() throws CineException {
		IPaisDAO iPaisDAO = new PaisDaoJAR();
		// Consutar países americanos que empiezan por "Sa"
		List<Pais> listaPaises = iPaisDAO.obtenerListaPaisesAmericanosEmpiezanSa();
		System.out.println(listaPaises);

		// Actualizar país
		Pais pais = iPaisDAO.obtenerPaisPorId(52); // Ejemplo: país con id 52
		System.out.println("Pais con id 52: " + pais);
		pais.setCapital("Capital City II");
		iPaisDAO.actualizarPais(pais);
		
	}
}
