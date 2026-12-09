package mx.tecnm.culiacan;

import java.util.Set;
import java.util.stream.Stream;

/**
 * Define las operaciones fundamentales de la teoría de conjuntos.
 * @param <T> Tipo de los elementos.
 *
 * Permite realizar operaciones de pertenencia, subconjuntos,
 * unión, intersección, diferencia, complemento, clonación,
 * producto cartesiano y conjunto potencia.
 */
public interface Conjunto<T> {

    /**
     * Comprueba si el conjunto está vacío.
     *
     * @return true si el conjunto no contiene elementos, false en caso contrario.
     */
    boolean isEmpty();

    /**
     * Comprueba si un elemento pertenece al conjunto.
     *
     * @param elemento Elemento que se desea buscar.
     * @return true si el elemento pertenece al conjunto, false en caso contrario.
     */
    boolean contains(T elemento);

    /**
     * Determina si el conjunto actual es subconjunto del conjunto proporcionado.
     *
     * @param segundoConjunto Conjunto que podría contener al conjunto actual.
     * @return true si todos los elementos del conjunto actual pertenecen al segundo conjunto.
     */
    boolean subSet(Conjunto<T> segundoConjunto);

    /**
     * Determina si el conjunto actual es subconjunto propio del conjunto proporcionado.
     *
     * @param segundoConjunto Conjunto con el que se realizará la comparación.
     * @return true si el conjunto actual es subconjunto del segundo y ambos son diferentes.
     */
    boolean subSetP(Conjunto<T> segundoConjunto);
    /**
     * Calcula la unión del conjunto actual con otro conjunto.
     *
     * @param segundoConjunto Conjunto con el que se realizará la unión.
     * @return Conjunto que contiene todos los elementos de ambos conjuntos.
     */
    Conjunto<T> union(Conjunto<T> segundoConjunto);

    /**
     * Calcula la intersección del conjunto actual con otro conjunto.
     *
     * @param segundoConjunto Conjunto con el que se realizará la intersección.
     * @return Conjunto que contiene los elementos comunes de ambos conjuntos.
     */
    Conjunto<T> intersection(Conjunto<T> segundoConjunto);

    /**
     * Calcula la diferencia entre el conjunto actual y otro conjunto.
     *
     * @param segundoConjunto Conjunto cuyos elementos serán excluidos.
     * @return Conjunto con los elementos que pertenecen al conjunto actual,
     * pero no al segundo conjunto.
     */
    Conjunto<T> difference(Conjunto<T> segundoConjunto);

    /**
     * Calcula el complemento del conjunto actual respecto al conjunto universal.
     *
     * @return Conjunto que contiene los elementos del conjunto universal
     * que no pertenecen al conjunto actual.
     */
    Conjunto<T> complement();

    /**
     * Crea una copia independiente del conjunto actual.
     *
     * @return Nuevo conjunto que contiene los mismos elementos del original.
     */
    Conjunto<T> cloneConjunto();

    /**
     * Calcula el producto cartesiano del conjunto actual con otro conjunto.
     *
     * @param segundoConjunto Conjunto con el que se realizará el producto cartesiano.
     * @return Conjunto que contiene todos los pares ordenados posibles.
     */
    Conjunto<ParConjuntos<T>> productC(Conjunto<T> segundoConjunto);

    /**
     * Calcula el conjunto potencia del conjunto actual.
     *
     * @return Conjunto que contiene todos los subconjuntos posibles,
     * incluyendo el conjunto vacío y el conjunto original.
     */
    Conjunto<Conjunto<T>> pow();

    /**
     * Obtiene los elementos del conjunto actual.
     *
     * @return Copia de los elementos del conjunto.
     */
    Set<T> getConjunto();

    /** @return Número de elementos del conjunto. */
    default int size() { return getConjunto().size(); }

    /** @return Flujo de elementos del conjunto. */
    default Stream<T> stream() { return getConjunto().stream(); }
}