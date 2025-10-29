
package com.mycompany.deber2;

import Modelo.Profesion;
import Modelo.Bombero;
import Modelo.Policia;
import Validaciones.Excepcion;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Deber2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Profesion> profesionalesRegistrados = new ArrayList<>();
        int opcion = 0;

        System.out.println("====== INICIO DEL SISTEMA DE REGISTRO PROFESIONAL ======");

        do {
            System.out.println("\n--- MENU DE REGISTRO ---");
            System.out.println("1. Registrar Policía");
            System.out.println("2. Registrar Bombero");
            System.out.println("3. Mostrar Registros Clasificados");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); // limpiar buffer
            } else {
                System.out.println("ERROR: Ingrese un número válido.");
                scanner.nextLine();
                continue;
            }

            switch (opcion) {
                case 1:
                    registrarPolicia(scanner, profesionalesRegistrados);
                    break;
                case 2:
                    registrarBombero(scanner, profesionalesRegistrados);
                    break;
                case 3:
                    mostrarRegistrosClasificados(profesionalesRegistrados);
                    break;
                case 4:
                    System.out.println("Cerrando el sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 4);

        scanner.close();
}
    
 private static void registrarPolicia(Scanner scanner, List<Profesion> lista) {
    System.out.println("\n--- REGISTRO POLICÍA ---");

    String profesion = "Policía";
    String area = "Seguridad y Orden";

    String departamento = "";
    int crimenes = 0;

    // Validar departamento
    while (true) {
        System.out.print("Ingrese el Departamento Asignado: ");
        departamento = scanner.nextLine();
        try {
            if (departamento == null || departamento.trim().isEmpty()) {
                throw new IllegalArgumentException("El departamento no puede estar vacío.");
            }
            break; // válido
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Validar cantidad de crímenes
    while (true) {
        System.out.print("Ingrese la cantidad de crímenes asignados: ");
        if (scanner.hasNextInt()) {
            crimenes = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer
            try {
                if (crimenes < 0) {
                    throw new Excepcion("El total de crímenes asignados no puede ser negativo.");
                }
                break; // válido
            } catch (Excepcion e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Error: Debe ingresar un número entero.");
            scanner.nextLine(); // limpiar buffer
        }
    }

    // Crear y añadir el objeto Policia
    try {
        Policia nuevoPolicia = new Policia(profesion, area, departamento, crimenes);
        lista.add(nuevoPolicia);
        System.out.println("Policía registrado con éxito.");
        System.out.println("------------------------------------");
    } catch (Exception e) {
        System.out.println("Error inesperado al registrar policía: " + e.getMessage());
    }
}

    private static void registrarBombero(Scanner scanner, List<Profesion> lista) {
    System.out.println("\n--- REGISTRO BOMBERO ---");

    String profesion = "Bombero";
    String area = "Emergencias y Rescate";

    String especialidad = "";
    int nivel = 0;

    // Validar especialidad
    while (true) {
        System.out.print("Ingrese la Especialidad: ");
        especialidad = scanner.nextLine();
        try {
            if (especialidad == null || especialidad.trim().isEmpty()) {
                throw new Excepcion("La especialidad no puede estar vacía.");
            }
            break; // válido
        } catch (Excepcion e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Validar nivel de incendios extinguidos
    while (true) {
        System.out.print("Ingrese el nivel promedio de incendios extinguidos (1-5): ");
        if (scanner.hasNextInt()) {
            nivel = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer
            try {
                if (nivel < 1 || nivel > 5) {
                    throw new Excepcion("El nivel debe estar entre 1 y 5.");
                }
                break; // válido
            } catch (Excepcion e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Error: Debe ingresar un número entero.");
            scanner.nextLine(); // limpiar buffer
        }
    }

    // Crear y añadir el objeto Bombero
    try {
        Bombero nuevoBombero = new Bombero(profesion, area, especialidad, nivel);
        lista.add(nuevoBombero);
        System.out.println("Bombero registrado con éxito.");
        System.out.println("------------------------------------");
    } catch (Exception e) {
        System.out.println("Error inesperado al registrar bombero: " + e.getMessage());
    }
}


    private static void mostrarRegistrosClasificados(List<Profesion> lista) {
        if (lista.isEmpty()) {
            System.out.println("\nNo hay profesionales registrados aún.");
            return;
        }

        System.out.println("\n====================================");
        System.out.println("   REGISTROS CLASIFICADOS");
        System.out.println("====================================");
        
        System.out.println("--- CLASIFICACIÓN: POLICÍAS ---");
        int countPolicia = 0;
        for (Profesion p : lista) {
            if (p instanceof Policia) {
                Policia policia = (Policia) p;
                policia.mostrarInfo();
                policia.investigarCrimenes();
                System.out.println("------------------------------------");
                countPolicia++;
            }
        }
        System.out.println("TOTAL POLICÍAS REGISTRADOS: " + countPolicia + "\n");

        System.out.println("--- CLASIFICACIÓN: BOMBEROS ---");
        int countBombero = 0;
        for (Profesion p : lista) {
            if (p instanceof Bombero) {
                Bombero bombero = (Bombero) p;
                bombero.mostrarInfo();
                bombero.extinguirIncendio(); 
                System.out.println("------------------------------------");
                countBombero++;
            }
        }
        System.out.println("TOTAL BOMBEROS REGISTRADOS: " + countBombero);
        System.out.println("====================================");
    }
}
    
