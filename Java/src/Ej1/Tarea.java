package Ej1;

import java.util.ArrayList;
import java.util.Scanner;

public class Tarea {

    String nombreTarea;
    String empleadoResponsable;
    String descripcionTarea;
    int duracion;
    String estado;

    public Tarea(String nombreTarea, String empleadoResponsable, String descripcionTarea, int duracion, String estado) {
        this.nombreTarea = nombreTarea;
        this.empleadoResponsable = empleadoResponsable;
        this.descripcionTarea = descripcionTarea;
        this.duracion = duracion;
        this.estado = estado;
    }

    public Tarea() {}

    public void registrarTarea (Scanner sc, ArrayList<Tarea> tareas) {
        System.out.println("Tarea a realizar: ");
        String tarea = sc.nextLine();
        System.out.println("Empleado a cargo: ");
        String empleado = sc.nextLine();
        System.out.println("Descripción: ");
        String descripcion = sc.nextLine();
        System.out.println("Duracion aproximada (en min): ");
        int duracion = sc.nextInt();
        sc.nextLine();
        System.out.println("Estado: ");
        String estado = sc.nextLine();

        Tarea tarea1 = new Tarea(tarea, empleado, descripcion, duracion, estado);
        tareas.add(tarea1);

        System.out.println("Tarea registrada correctamente");
    }

    public void verTareas (ArrayList<Tarea> tareas) {

        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas");
            return;
        }

        for (Tarea tarea : tareas) {
            System.out.println ("Tarea: " + tarea.nombreTarea);
            System.out.println("Empleado a cargo: " + tarea.empleadoResponsable);
            System.out.println("Descricpion: " + tarea.descripcionTarea);
            System.out.println("Duracion: " + tarea.duracion + "min");
            System.out.println("Estado: " + tarea.estado);
            System.out.println();
        }
    }

    public void editarTareas (Scanner sc, ArrayList<Tarea> tareas) {

        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas");
            return;
        }
        for (int i = 0; i < tareas.size(); i++) {
            System.out.println((i + 1) + ". " + tareas.get(i).nombreTarea);
        }

        System.out.println("Selecciona la tarea a editar");
        int eleccion = sc.nextInt();
        int tareaElegida = eleccion - 1;

        Tarea tarea = tareas.get(tareaElegida);
        System.out.println("Selecciona el campo a editar");
        int eleccionCampo = sc.nextInt();

        switch (eleccionCampo) {
            case 1:
                System.out.println("Introduce el nombre:");
                tarea.nombreTarea = sc.nextLine();
                break;
            case 2:
                System.out.println("Introduce el empleado a cargo:");
                tarea.empleadoResponsable = sc.nextLine();
                break;
            case 3:
                System.out.println("Descripcion: ");
                tarea.descripcionTarea = sc.nextLine();
                break;
            case 4:
                System.out.println("Duracion: ");
                tarea.duracion = sc.nextInt();
                break;
            case 5:
                System.out.println("Estado: ");
                tarea.estado = sc.nextLine();
                break;
        }
        System.out.println("Tarea actualizada");
    }
}
