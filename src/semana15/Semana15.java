/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana15;
import java.util.ArrayList;
import java.util.HashSet;

/**
 *
 * @author USER
 */
public class Semana15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       

        ArrayList<String> estudiantes = new ArrayList<>();

        estudiantes.add("Carlos");
        estudiantes.add("Ana");
        estudiantes.add("Luis");
        estudiantes.add("Ana");
        estudiantes.add("Pedro");
        estudiantes.add("Carlos");

        System.out.println("Lista de estudiantes (con repetidos):");
        System.out.println(estudiantes);

        HashSet<String> estudiantesUnicos = new HashSet<>(estudiantes);
        System.out.println("Estudiantes sin duplicados:");
        System.out.println(estudiantesUnicos);

        String buscar = "Ana";
        if (estudiantes.contains(buscar)) {
            System.out.println("El estudiante " + buscar + " sí está en la lista.");
        } else {
            System.out.println("El estudiante " + buscar + " no está en la lista.");
        }

        estudiantes.remove("Luis");
        System.out.println("Lista después de eliminar a Luis:");
        System.out.println(estudiantes);

        System.out.println("Recorrido de la lista:");
        for (String nombre : estudiantes) {
            System.out.println(nombre);
        }
    }
}
