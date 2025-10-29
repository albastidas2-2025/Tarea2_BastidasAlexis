
package Modelo;

import Validaciones.Excepcion;

public class Policia extends Profesion {
    private String departamento;
    private int crimenesAsignadosTotal; 

    // constructor
    public Policia(String profesion, String area, String departamento, int crimenesAsignadosTotal) {
        super(profesion, area);
        this.departamento = departamento;
        this.crimenesAsignadosTotal = crimenesAsignadosTotal;
    }

    // geter y setter
    public String getDepartamento() {
        return departamento;
    }
    public void setDepartamento(String departamento) throws Excepcion {
    if (departamento == null || departamento.trim().isEmpty()) {
        throw new Excepcion("El departamento no puede estar vacío.");
    }
    this.departamento = departamento;
     }

    public int getCrimenesAsignadosTotal() { 
        return crimenesAsignadosTotal;
    }
    public void setCrimenesAsignadosTotal(int crimenesAsignadosTotal) throws Excepcion {
    if (crimenesAsignadosTotal < 0) {
        throw new Excepcion("El total de crímenes asignados no puede ser negativo.");
    }
    this.crimenesAsignadosTotal = crimenesAsignadosTotal;
    }

    // MÉTODO PROPIO
    public void investigarCrimenes() {
        System.out.println("El oficial está investigando " + this.crimenesAsignadosTotal + " crímenes actualmente.");
    }
    
    // MÉTODO HEREDADO SOBRESCRITO
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Profesión: " + getProfesion());
        System.out.println("Área: " + getArea());
        System.out.println("Departamento: " + getDepartamento());
        System.out.println("Total de Crímenes Asignados: " + getCrimenesAsignadosTotal());
        System.out.println("==============================");
    }
}