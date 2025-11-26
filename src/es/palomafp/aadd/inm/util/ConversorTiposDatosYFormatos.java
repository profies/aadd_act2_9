package es.palomafp.aadd.inm.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 *
 * ConversorTiposDatos: Clase que realiza conversiones entre tipos de datos y formatos.
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 14 nov 2025
 * 
 * 
 */

public class ConversorTiposDatosYFormatos {
	public static String convertirDateAString(Date fecha, String formato) {
		String fechaFormateada = null;
		fechaFormateada= LocalDate.parse(fecha.toString())
	                    .format(DateTimeFormatter.ofPattern(formato));
		
		return fechaFormateada;
	}
}

