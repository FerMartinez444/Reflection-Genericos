package org.example.entities;

import java.util.List;

public class Caja<T> {
    private T contenido;

    //Constructor
    public Caja(T contenido) {
        this.contenido = contenido;
    }

    //Getter and Setter
    public T getContenido() {
        return contenido;
    }

    public void setContenido(T contenido) {
        this.contenido = contenido;
    }

    public static <T> void imprimirLista(List<T> lista){
        for(T t : lista){
            System.out.println(t);
        }
    }

}
