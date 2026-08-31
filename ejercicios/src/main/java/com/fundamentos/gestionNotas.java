package com.fundamentos;

import java.util.Scanner;

public class gestionNotas {

    public void gestionNotas() {

        Scanner scanner = new Scanner(System.in);

        int notas = 0;
        int contador = 0;
        int nota_media = 0;
        int suma_notas = 0;
        int nota_alta = 0;
        int nota_baja = 0;

        System.out.println("\nEJERCICIO 2 -> SISTEMA DE GESTIÓN DE NOTAS");

        while (true) {
            System.out.print("Introduce una nota (0-10) o -1 para terminar: ");
            notas = scanner.nextInt();

            if (notas == -1) {
                break;
            }

            contador++;
            suma_notas += notas;
            nota_media = suma_notas / contador;

        }

        System.out.println("\n   RESULTADOS");
        System.out.println("------------------");
        System.out.println("Cantidad de notas: " + contador);
        System.out.println("Nota media: " + nota_media);

        scanner.close();

    }

}
