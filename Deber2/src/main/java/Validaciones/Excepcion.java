
package Validaciones;


/**
 * Excepción personalizada para manejar errores de validación de dominio
 * dentro del sistema profesional.
 * 
 * @author Alexis
 */
public class Excepcion extends Exception {

    /**
     * Constructor que recibe un mensaje descriptivo del error.
     * 
     * @param mensaje Mensaje que describe la causa de la excepción.
     */
    public Excepcion(String mensaje) {
        super(mensaje);
    }
}