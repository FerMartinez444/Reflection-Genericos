package org.example;

import org.example.entities.Persona;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) throws Exception {

        System.out.println("-".repeat(20));
        System.out.println("Ejercicio 1");
        System.out.println("-".repeat(20));
        System.out.println("OBTENCIÓN DE CONSTRUCTORES SOBRE LA CLASE PERSONA");

        Class<?> clasePersona = Persona.class;

        clasePersona.getConstructors();
        Constructor<?>[] misConstructores = clasePersona.getConstructors();

        for(Constructor c : misConstructores){
            System.out.println(c);
        }

        System.out.println("-".repeat(20));
        System.out.println("Ejercicio 2");
        System.out.println("-".repeat(20));
        System.out.println("INSTANCIACIÓN DE UN OBJETO");

        Object instanciaPersona =  misConstructores[0].newInstance("Fernando", 21);
        System.out.println(instanciaPersona);

        System.out.println("-".repeat(20));
        System.out.println("Ejercicio 3");
        System.out.println("-".repeat(20));
        System.out.println("MODIFICACIÓN DEL VALOR DE NOMBRE EN TIEMPO DE EJECUCIÓN");
        Field campoNombre = clasePersona.getDeclaredField("nombre");
        campoNombre.setAccessible(true);
        campoNombre.set(instanciaPersona, "Juan");
        System.out.println(instanciaPersona);

        System.out.println("-".repeat(20));
        System.out.println("Ejercicio 4");
        System.out.println("-".repeat(20));
        System.out.println("INVOCACIÓN DE MÉTODO QUE MUESTRE LA INFORMACIÓN DE PERSONA");

        Method metodoToString = clasePersona.getDeclaredMethod("toString");
        System.out.println(metodoToString.invoke(instanciaPersona));

        System.out.println("-".repeat(20));
        System.out.println("Ejercicio 5");
        System.out.println("-".repeat(20));
        System.out.println("MODIFICACIÓN DEL ENCAPSULAMIENTO DE Saludar()");

        Method metodoSaludar = clasePersona.getDeclaredMethod("saludar");
        metodoSaludar.setAccessible(true);
        System.out.println(metodoSaludar.invoke(instanciaPersona));;
    }
}