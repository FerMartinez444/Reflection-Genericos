package org.example;

import org.example.entities.Caja;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        //ACTIVIDAD 3
        Caja<String> cajaString = new Caja<>("Hola, soy una caja String");
        Caja<Integer> cajaInteger = new Caja<>(10);

        System.out.println("Caja String: " + cajaString.getContenido());
        System.out.println("Caja Integer: " + cajaInteger.getContenido());

        ArrayList lista = new ArrayList();
        lista.add("Hola");
        lista.add(1);

        System.out.println("Lista sin genericos: " + lista);
        //String s = (String) lista.get(1);

        //ACTIVIDAD 4
        ArrayList<String> listaSemana = new ArrayList<>();
        listaSemana.add("Lunes");
        listaSemana.add("Martes");
        listaSemana.add("Miércoles");
        listaSemana.add("Jueves");
        listaSemana.add("Viernes");

        ArrayList<Integer> listaNumeros = new ArrayList<>();
        listaNumeros.add(1);
        listaNumeros.add(2);
        listaNumeros.add(3);
        listaNumeros.add(4);
        listaNumeros.add(5);

        Caja.imprimirLista(listaSemana);
        Caja.imprimirLista(listaNumeros);
    }
}