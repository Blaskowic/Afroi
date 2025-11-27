/*
 * Esta clase contiene un método para obtener 
la fecha actual en el formato que necesitas. :*/
package Config;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author SISTEMAS
 */
public class FechaUtils {
    public static String obtenerFechaActual() {
        // Define el formato de fecha que deseas
        SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd");
        // Obtén la fecha actual
        Date fechaActual = new Date();
        // Devuelve la fecha formateada como String
        return formatoFecha.format(fechaActual);
    }
}
