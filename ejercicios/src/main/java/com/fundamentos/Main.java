package com.fundamentos;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int seleccion = 0;

        System.out.println("\nMENU DE EJERCICIOS");
        System.out.println("------------------");
        System.out.println("1. Ejercicio 1 - Analizador de números");
        System.out.println("2. Ejercicio 2 - Sistema de gestión de notas");
        System.out.println("3. Ejercicio 3 - Cajero automático");
        System.out.println("4. Ejercicio 4 - Gestión de empleados");
        System.out.print("Escriba aquí su seleccion: ");
        seleccion = scanner.nextInt();

        switch (seleccion) {

            case 0:
                System.out.println("[❌] No existe ningún ejercicio con el valor 0...");
                break;

            case 1:
                numeros num = new numeros();
                num.ejercicio1();
                break;

            case 2:
                gestionNotas gestion = new gestionNotas();
                gestion.gestionNotas();
                break;

            case 3:
                cajeroAutomatico cajero = new cajeroAutomatico();
                cajero.cajeroAutomatico();
                break; 
                
            case 4:
                gestionEmpleados gestionEmpleados = new gestionEmpleados();
                gestionEmpleados.gestionEmpleados();
                break;    
        }

    }

}