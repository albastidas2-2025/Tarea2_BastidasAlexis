
package Modelo;

import Validaciones.Excepcion;

public class Bombero extends Profesion {
    private String especialidad;
    private int nivelIncendioExtinguido;

    // constructor
    public Bombero(String profesion, String area, String especialidad, int nivelIncendioExtinguido) {
        super(profesion, area);
        this.especialidad = especialidad;
        this.nivelIncendioExtinguido = nivelIncendioExtinguido;
    }

    // getter y setter
    public String getEspecialidad() {
        return especialidad;
    }
    public void setEspecialidad(String especialidad) throws Excepcion {
    if (especialidad == null || especialidad.trim().isEmpty()) {
        throw new Excepcion("La especialidad no puede estar vacía.");
    }
    this.especialidad = especialidad;
}

    public int getNivelIncendioExtinguido() { 
        return nivelIncendioExtinguido;
    }
    public void setNivelIncendioExtinguido(int nivelIncendioExtinguido) throws Excepcion {
    if (nivelIncendioExtinguido < 1 || nivelIncendioExtinguido > 5) {
        throw new Excepcion("El nivel de incendios extinguidos debe estar entre 1 y 5.");
    }
    this.nivelIncendioExtinguido = nivelIncendioExtinguido;
}

    // MÉTODO PROPIO
    public void extinguirIncendio() {
        System.out.println("El bombero extinguió un incendio de nivel " + this.nivelIncendioExtinguido + ".");
    }

    // MÉTODO HEREDADO SOBRESCRITO
    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // muestra los datos de Profesion
        System.out.println("====== INFORMACIÓN BOMBERO ======");
        System.out.println("Especialidad: " + getEspecialidad());
        System.out.println("Incendios Nivel Extinguido (Promedio): " + getNivelIncendioExtinguido());
        System.out.println("==============================");
    }
}