
package Modelo;

import Validaciones.Excepcion;
/**
 * Clase base que representa una profesión dentro del sistema.
 * Sirve como superclase para profesiones específicas como Policía o Bombero.
 * 
 * @author Alexis Bastidas
 */
public class Profesion {

    private String profesion;
    private String area;

    // 🔹 Atributo estático (contador total de profesiones)
    private static int contadorProfesiones = 0;

    /**
     * Constructor de la clase Profesion.
     * 
     * @param profesion Nombre de la profesión.
     * @param area Área o campo de trabajo.
     */
    public Profesion(String profesion, String area) {
        this.profesion = profesion;
        this.area = area;
        contadorProfesiones++;
    }

    // =====================================================
    // GETTERS Y SETTERS CON VALIDACIONES
    // =====================================================

    /**
     * Devuelve el nombre de la profesión.
     * 
     * @return Nombre de la profesión.
     */
    public String getProfesion() {
        return profesion;
    }

    /**
     * Establece la profesión.
     * 
     * @param profesion Nombre de la profesión (no puede ser nulo o vacío).
     * @throws IllegalArgumentException Si el nombre de la profesión es inválido.
     */
    public void setProfesion(String profesion) {
        if (profesion == null || profesion.trim().isEmpty()) {
            throw new IllegalArgumentException("La profesión no puede estar vacía.");
        }
        this.profesion = profesion;
    }

    /**
     * Devuelve el área profesional.
     * 
     * @return Área profesional.
     */
    public String getArea() {
        return area;
    }

    /**
     * Establece el área profesional.
     * 
     * @param area Nombre del área (debe tener al menos 3 caracteres).
     * @throws ValidacionException Si el área es demasiado corta o inválida.
     */
    public void setArea(String area) throws Excepcion {
        if (area == null || area.trim().length() < 3) {
            throw new Excepcion("El área debe contener al menos 3 caracteres.");
        }
        this.area = area;
    }
    // MÉTODOS ESTÁTICOS Y PROTEGIDOS
    /**
     * Devuelve el número total de profesiones creadas.
     * 
     * @return Contador total de objetos Profesion.
     */
    public static int getContadorProfesiones() {
        return contadorProfesiones;
    }

    /**
     * Genera un identificador interno para la profesión.
     * Solo puede ser usado por clases hijas.
     * 
     * @return ID interno basado en el contador.
     */
    protected String generarIDInterno() {
        return "PROF-" + contadorProfesiones;
    }
    // METODOS PROPIOS
    /**
     * Muestra la información general de la profesión.
     */
    public void mostrarInfo() {
        System.out.println("====== INFORMACIÓN DE PROFESIÓN ======");
        System.out.println("Profesión: " + profesion);
        System.out.println("Área: " + area);
    }
}
