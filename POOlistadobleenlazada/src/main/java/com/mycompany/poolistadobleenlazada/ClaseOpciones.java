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


public class ClaseOpciones {
    private LinkedList<String> historial = new LinkedList<>();
    private ListIterator<String> iterador = historial.listIterator();
    private String actual = null;

    // Método para visitar nueva URL
    public void visitar(String url) {
        while (iterador.hasNext()) iterador.next(); // ir al final
        iterador.add(url);
        actual = url;
        System.out.println("Visitando: " + actual);
    }

    // Método para retroceder
    public void atras() {
        if (iterador.hasPrevious()) {
            actual = iterador.previous();
            System.out.println("Retrocedió a: " + actual);
        } else {
            System.out.println("No hay páginas anteriores.");
        }
    }

    // Método para avanzar
    public void adelante() {
        if (iterador.hasNext()) {
            actual = iterador.next();
            System.out.println("Avanzando a: " + actual);
        } else {
            System.out.println("No hay páginas siguientes.");
        }
    }
}
