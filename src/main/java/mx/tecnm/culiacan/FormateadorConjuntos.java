package mx.tecnm.culiacan;

import java.util.stream.Collectors;

/** Utilidad para representar conjuntos mediante notación matemática. */
public class FormateadorConjuntos {

    /**
     * @param <T> Tipo de elementos.
     * @param conjunto Conjunto a formatear.
     * @return Elementos entre llaves o el símbolo de conjunto vacío.
     */
    public static <T> String formatearConjunto(Conjunto<T> conjunto) {
        return conjunto.isEmpty() ? "∅" : conjunto.stream()
                .map(String::valueOf).collect(Collectors.joining(", ", "{", "}"));
    }

    /**
     * @param <T> Tipo de elementos de los pares.
     * @param conjuntoCartesiano Producto cartesiano.
     * @return Representación textual de los pares.
     */
    public static <T> String formatearConjuntoProductoCartesiano(Conjunto<ParConjuntos<T>> conjuntoCartesiano) {
        return formatearConjunto(conjuntoCartesiano);
    }

    /**
     * @param <T> Tipo de elementos de los subconjuntos.
     * @param conjuntoPotencia Conjunto potencia.
     * @return Representación textual de los subconjuntos.
     */
    public static <T> String formatearConjuntoPotencia(Conjunto<Conjunto<T>> conjuntoPotencia) {
        return formatearConjunto(conjuntoPotencia);
    }
}
