package Ej1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList <Tarea> lista = new ArrayList<>();
        Tarea tarea = new Tarea();

        System.out.println("TO DO LIST");
        System.out.println("================");

        boolean menu = true;
        while (menu){

            System.out.println("1. Registrar tarea");
            System.out.println("2. Ver tareas registradas");
            System.out.println("3. Modificar tarea");
            System.out.println("4. Salir");

            int eleccion = sc.nextInt();
            sc.nextLine();

            switch (eleccion){
                case 1:
                    tarea.registrarTarea(sc, lista);
                    break;
                case 2:
                    tarea.verTareas(lista);
                    break;
                case 3:
                    tarea.editarTareas(sc, lista);
                    break;
                case 4:
                    menu = false;
                    break;
            }
        }

    }
}
