package com.fundamentos;

import java.util.Scanner;

public class numeros {

    public void ejercicio1() {

        Scanner scanner = new Scanner(System.in);

        int numeros = 0;
        int contador = 0;
        int suma = 0;
        int mayores = 0;
        int menores = 0;
        int num_mayor = 0;
        int num_menor = 0;
        boolean primer_numero = true;

        System.out.println("\nEJERCICIO 1 -> ANALIZADOR DE NÚMEROS");

        while (true) {
            System.out.print("Introduzca aquí los numeros que desee hasta que pulse 0: ");
            numeros = scanner.nextInt();

            if (numeros == 0) {
                break;
            }

            if (numeros > 10) {
                mayores++;
            }

            if (numeros < 10) {
                menores++;
            }

            if (primer_numero) {
                num_mayor = numeros;
                num_menor = numeros;
                primer_numero = false;
            } else {
                if (numeros > num_mayor) {
                    num_mayor = numeros;
                }

                if (numeros < num_menor) {
                    num_menor = numeros;
                }
            }

            contador++;
            suma += numeros;

        }

        System.out.println("\n   RESULTADOS");
        System.out.println("------------------");
        System.out.println("Cantidad de números: " + contador);
        System.out.println("Numeros mayores de 10: " + mayores);
        System.out.println("Números menores o iguales a 10: " + menores);
        System.out.println("Suma total: " + suma);
        System.out.println("Número mayor: " + num_mayor);
        System.out.println("Número menor: " + num_menor);
        System.out.println("\n");

        scanner.close();

    }

}
