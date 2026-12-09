package mx.tecnm.culiacan;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Integer> listaPrimerConjunto = List.of(1, 2, 2, 3, 3);
        Conjunto<Integer> primerConjunto = new ConjuntoInteger(listaPrimerConjunto);

        List<Integer> listaSegundoConjunto = List.of(1, 2, 2, 3);
        Conjunto<Integer> segundoConjunto = new ConjuntoInteger(listaSegundoConjunto);

        List<Integer> listaTercerConjunto = List.of(2, 4, 6, 8);
        Conjunto<Integer> tercerConjunto = new ConjuntoInteger(listaTercerConjunto);

        System.out.println("--- Conjuntos Enteros ---");

        System.out.println("Primer conjunto: " + primerConjunto);
        System.out.println("Segundo conjunto: " + segundoConjunto);
        System.out.println("Tercer conjunto: " + tercerConjunto);

        System.out.println();

        System.out.println("Esta vacio: " + primerConjunto.isEmpty());
        System.out.println("Contiene elemento 5: " + primerConjunto.contains(5));
        System.out.println("Contiene elemento 3: " + primerConjunto.contains(3));
        System.out.println("Es subconjunto: " + primerConjunto.subSet(segundoConjunto));
        System.out.println("Es subconjunto propio: " + primerConjunto.subSetP(segundoConjunto));
        System.out.println("Union: " + FormateadorConjuntos.formatearConjunto(primerConjunto.union(segundoConjunto)));
        System.out.println("Interseccion: " + FormateadorConjuntos.formatearConjunto(primerConjunto.intersection(segundoConjunto)));
        System.out.println("Diferencia: " + FormateadorConjuntos.formatearConjunto(primerConjunto.difference(segundoConjunto)));
        System.out.println("Complemento: " + FormateadorConjuntos.formatearConjunto(primerConjunto.complement()));
        System.out.println("Clonacion: " + FormateadorConjuntos.formatearConjunto(primerConjunto.cloneConjunto()));
        System.out.println("Son iguales: " + primerConjunto.equals(segundoConjunto));
        System.out.println("Producto cartesiano: " + FormateadorConjuntos.formatearConjuntoProductoCartesiano(primerConjunto.productC(segundoConjunto)));
        System.out.println("Conjunto potencia: " + FormateadorConjuntos.formatearConjuntoPotencia(primerConjunto.pow()));
        tercerConjunto = primerConjunto.union(segundoConjunto);
        System.out.println("Tercer conjunto actualizado: " + tercerConjunto);

        System.out.println("\n---- Conjuntos Genericos ----");

        List<String> universo = List.of("A", "B", "C", "D", "E");

        Conjunto<String> conjuntoA = new ConjuntoGenerico<>(List.of("A", "B", "C"), universo);
        Conjunto<String> conjuntoB = new ConjuntoGenerico<>(List.of("B", "C", "D"), universo);

        System.out.println("Conjunto A: " + conjuntoA);
        System.out.println("Conjunto B: " + conjuntoB);

        System.out.println();

        System.out.println("Esta vacio: " + conjuntoA.isEmpty());
        System.out.println("Contiene A: " + conjuntoA.contains("A"));
        System.out.println("Es subconjunto: " + conjuntoA.subSet(conjuntoB));
        System.out.println("Es subconjunto propio: " + conjuntoA.subSetP(conjuntoB));
        System.out.println("Union: " + FormateadorConjuntos.formatearConjunto(conjuntoA.union(conjuntoB)));
        System.out.println("Interseccion: " + FormateadorConjuntos.formatearConjunto(conjuntoA.intersection(conjuntoB)));
        System.out.println("Diferencia: " + FormateadorConjuntos.formatearConjunto(conjuntoA.difference(conjuntoB)));
        System.out.println("Complemento: " + FormateadorConjuntos.formatearConjunto(conjuntoA.complement()));
        System.out.println("Clonacion: " + FormateadorConjuntos.formatearConjunto(conjuntoA.cloneConjunto()));
        System.out.println("Son iguales: " + conjuntoA.equals(conjuntoB));
        System.out.println("Producto cartesiano: " + FormateadorConjuntos.formatearConjuntoProductoCartesiano(conjuntoA.productC(conjuntoB)));
        System.out.println("Conjunto potencia: " + FormateadorConjuntos.formatearConjuntoPotencia(conjuntoA.pow()));
    }
}