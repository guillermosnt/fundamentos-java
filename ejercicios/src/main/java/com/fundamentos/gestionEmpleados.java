package com.fundamentos;

import java.util.Scanner;

public class gestionEmpleados {

    double[] salarios = { 1350, 1800, 1250, 2100, 1600, 1450 };

    public void mostrarSalarios() {

        for (int i = 0; i < salarios.length; i++) {
            System.out.println("\nSalarios: " + salarios[i]);
        }
    }

    public void calcularSalario() {

        double suma = 0;

        for (int i = 0; i < salarios.length; i++) {
            suma += salarios[i];
        }

        double mediaSalarios = suma / salarios.length;
        System.out.println("\nSalario medio: " + mediaSalarios);

    }

    public double mostrarSalarioAlto() {

        double salarioAlto = salarios[0];

        for (int i = 1; i < salarios.length; i++) {
            if (salarios[i] > salarioAlto) {
                salarioAlto = salarios[i];
            }
        }

        System.out.println("\nSalario más alto: " + salarioAlto);
        return salarioAlto;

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
            System.out.print("\nSelecciona una opción: ");
            int seleccion = scanner.nextInt();

            switch (seleccion) {
                case 1:
                    mostrarSalarios();
                    break;

                case 2:
                    calcularSalario();
                    break;

                case 3:
                    mostrarSalarioAlto();
                    break;
            }
        }

    }

}
