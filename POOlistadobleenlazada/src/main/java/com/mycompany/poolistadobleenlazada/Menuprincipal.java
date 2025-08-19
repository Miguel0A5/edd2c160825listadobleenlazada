/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poolistadobleenlazada;

import java.util.*;

/**
 *
 * @author migue
 */

public class Menuprincipal {
    Scanner entrada = new Scanner(System.in);
    ClaseOpciones co = new ClaseOpciones(); // usamos la nueva clase

    public void menu() {
        int opcion = 0;

        do {
            System.out.println("\n--- MENÚ HISTORIAL DE NAVEGACIÓN ---");
            System.out.println("1.- Visitar URL");
            System.out.println("2.- Atrás");
            System.out.println("3.- Adelante");
            System.out.println("4.- Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(entrada.nextLine()); 
                switch (opcion) {
                    case 1:
                        System.out.print("Ingresa la URL: ");
                        String url = entrada.nextLine();
                        co.visitar(url);
                        break;

                    case 2:
                        co.atras();
                        break;

                    case 3:
                        co.adelante();
                        break;

                    case 4:
                        System.out.println("Hasta luego.");
                        break;

                    default:
                        System.out.println("Valor no válido.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Valor no válido.");
            }
        } while (opcion != 4);

        entrada.close();
    }
}
