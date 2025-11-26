package es.palomafp.aadd.inm.excepcion;

/**
 *
 * CineException: Clase que representa una excepción genérica del proyeto Cine
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 26 nov 2025
 * 
 * 
 */

public class CineException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = -7090518753638026268L;
	
	private int codigoError;
	private Class<?> claseOrigen;
	
	public static final int ERROR_GENERAL=0;
	public static final int ERROR_GESTION_CONEXION=1;
	public static final int ERROR_CONSULTA=2;
	public static final int ERROR_INSERCION=3;
	public static final int ERROR_ACTUALIZACION=4;
	public static final int ERROR_BORRADO=5;
	/**
	 * 
	 */
	public CineException() {
		super();
	}
	/**
	 * 
	 */
	public CineException(Exception e, Class<?> clase, int codError) {
		super(e);
		claseOrigen=clase;
		codigoError=codError;
	}
	
	
	public Class<?> getClaseOrigen() {
		return claseOrigen;
	}
	public void setClaseOrigen(Class<?> claseOrigen) {
		this.claseOrigen = claseOrigen;
	}
	public int getCodigoError() {
		return codigoError;
	}
	public void setCodigoError(int codigoError) {
		this.codigoError = codigoError;
	}
	
}

