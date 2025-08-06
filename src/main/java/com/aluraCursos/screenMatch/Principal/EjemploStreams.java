package com.aluraCursos.screenMatch.Principal;

import java.util.Arrays;
import java.util.List;

public class EjemploStreams {
    public void muestraEjemplo(){
        List<String> nombres = Arrays.asList("Lorena", "Luis", "Jonhatan", "Pamela");
        nombres.stream()//STREAM PERMITE REALIZAR VARIAS OPERACIONES
                .sorted()//ORDENAR ALFABETICAMENTE
                .limit(3)//limita la lista a 3 elementos
                .filter(n -> n.startsWith("J"))//filtrar elementos que comiencen con J
                .map(n -> n.toUpperCase())// convertir a mayusculas el elemento filtrado
                .forEach(System.out::println);//IMPRIMIR
    }
}
