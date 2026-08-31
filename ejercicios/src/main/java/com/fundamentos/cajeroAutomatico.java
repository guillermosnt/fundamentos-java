package com.fundamentos;

import java.util.Scanner;

public class cajeroAutomatico {

    public void cajeroAutomatico() {

        Scanner scanner = new Scanner(System.in);

        int saldo = 1000;

        while (true) {

            System.out.println("\nCAJERO AUTOMÁTICO");
            System.out.println("----------------------");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Ingresar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Salir");
            System.out.print("\nSelecciona una opción: ");
            int seleccion = scanner.nextInt();

            if (seleccion == 1) {
                System.out.println("\nTu saldo actual es: " + saldo + "$");
            }

            if (seleccion == 2) {
                System.out.println("\n¿Cuánto dinero quieres ingresar?");
                System.out.print("Escribe aqui: ");
                int ingresar = scanner.nextInt();

                saldo+=ingresar;
            }

            if (seleccion == 3){
                System.out.println("\n¿Cuánto dinero quieres retirar?");
                System.out.print("Escribe aqui: ");
                int retirar = scanner.nextInt();

                if (retirar > saldo){
                    System.out.println("\n[❌] No puedes retirar una cantidad mayor al saldo actual");
                    System.out.println("Saldo actual: " + saldo);
                } else {
                    saldo-=retirar;
                }
            }

            if (seleccion == 4) {
                System.out.println("\nGracias por utilizar el cajero");
            }

        }

    }
}
