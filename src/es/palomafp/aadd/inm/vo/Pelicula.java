package es.palomafp.aadd.inm.vo;

/**
 *
 * Pelicula: Clase que representa el contenido de un Pelicula
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 2 oct 2025
 */
public class Pelicula {
	private int identificador;
	private String titulo;
	private int anyo;
	private String idioma;
	private boolean color;
	private String observaciones;
	private Director director;
	private Pais paisLocalizacion;

	public int getIdentificador() {
		return identificador;
	}

	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getAnyo() {
		return anyo;
	}

	public void setAnyo(int anyo) {
		this.anyo = anyo;
	}

	public String getIdioma() {
		return idioma;
	}

	public void setIdioma(String idioma) {
		this.idioma = idioma;
	}

	public boolean isColor() {
		return color;
	}

	public void setColor(boolean color) {
		this.color = color;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public Director getDirector() {
		return director;
	}

	public void setDirector(Director director) {
		this.director = director;
	}

	public Pais getPaisLocalizacion() {
		return paisLocalizacion;
	}

	public void setPaisLocalizacion(Pais paisLocalizacion) {
		this.paisLocalizacion = paisLocalizacion;
	}

	@Override
	public String toString() {
		return "Pelicula [identificador=" + identificador + ", titulo=" + titulo + ", anyo=" + anyo + ", idioma="
				+ idioma + ", color=" + color + ", observaciones=" + observaciones + ", director=" + director
				+ ", paisLocalizacion=" + paisLocalizacion + "]";
	}
}
