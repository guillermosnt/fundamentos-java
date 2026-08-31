package com.fundamentos;

import java.util.Scanner;

public class gestionEmpleados {

    double[] salarios = { 1350, 1800, 1250, 2100, 1600, 1450 };

    public void mostrarSalarios() {

        

    }

    public void gestionEmpleados() {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\nGESTIÓN DE EMPLEADOS");
            System.out.println("-------------------------");
            System.out.println("1. Mostrar todos los salarios");
            System.out.println("2. Calcular salario medio");
            System.out.println("3. Mostrar salario más alto");
            System.out.println("4. Mostrar salario más bajo");
            System.out.println("5. Contar salarios superiores a 1500$");
            System.out.println("6. Salir");
            System.out.print("\nSelecciona una opcíon: ");
            int seleccion = scanner.nextInt();


            if (seleccion == 1){
                mostrarSalarios();
            }
        }

    }

}
