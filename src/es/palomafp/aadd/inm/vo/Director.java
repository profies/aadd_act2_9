package es.palomafp.aadd.inm.vo;

import java.util.Date;

/**
 *
 * Director: Clase que representa el contenido de un Director
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 2 oct 2025
 */
public class Director {
	private int identificador;
	private String nombre;
	private Date fechaNacimiento;
	private Pais paisNacimiento;
	
public int getIdentificador() {
		return identificador;
	}
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}
	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	public Pais getPaisNacimiento() {
		return paisNacimiento;
	}
	public void setPaisNacimiento(Pais paisNacimiento) {
		this.paisNacimiento = paisNacimiento;
	}
	@Override
	public String toString() {
		return "Actor [identificador=" + identificador + ", nombre=" + nombre + ", fechaNacimiento=" + fechaNacimiento
				+ ", paisNacimiento=" + paisNacimiento + "]";
	}
}
