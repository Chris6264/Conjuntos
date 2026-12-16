package mx.tecnm.culiacan;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;


/**
 * Implementación genérica de conjuntos finitos mediante LinkedHashSet.
 * Las operaciones no modifican los conjuntos originales.
 * @param <T> Tipo de los elementos.
 */
public class ConjuntoGenerico<T> implements Conjunto<T> {
    private final Set<T> conjunto;
    private final Set<T> conjuntoUniversal;

    /** Crea un conjunto vacío con universo vacío. */
    public ConjuntoGenerico() { this(Collections.emptySet()); }

    /**
     * Crea un conjunto cuyo universo inicial son sus propios elementos.
     * @param elementos Elementos iniciales.
     */
    public ConjuntoGenerico(Collection<? extends T> elementos) {
        this(elementos, elementos);
    }

    /**
     * Crea un conjunto con universo explícito.
     * @param elementos Elementos iniciales.
     * @param universo Universo de referencia para el complemento.
     * @throws IllegalArgumentException Si algún elemento no pertenece al universo.
     */
    public ConjuntoGenerico(Collection<? extends T> elementos, Collection<? extends T> universo) {
        conjunto = new LinkedHashSet<>(elementos);
        conjuntoUniversal = new LinkedHashSet<>(universo);
        if (!conjuntoUniversal.containsAll(conjunto))
            throw new IllegalArgumentException("Los elementos deben pertenecer al universo");
    }

    /** @inheritDoc */
    @Override public boolean isEmpty() { return conjunto.isEmpty(); }

    /** @inheritDoc */
    @Override public boolean contains(T elemento) { return conjunto.contains(elemento); }

    /** @inheritDoc */
    @Override public boolean subSet(Conjunto<T> segundoConjunto) {
        return segundoConjunto.getConjunto().containsAll(conjunto);
    }

    /** @inheritDoc */
    @Override public boolean subSetP(Conjunto<T> segundoConjunto) {
        return subSet(segundoConjunto) && size() < segundoConjunto.size();
    }

    /**
     * Construye un resultado conservando el universo actual y ampliándolo
     * si aparecen elementos nuevos.
     * @param elementos Elementos del resultado.
     * @return Nuevo conjunto.
     */
    protected ConjuntoGenerico<T> crear(Collection<? extends T> elementos) {
        Set<T> universo = new LinkedHashSet<>(conjuntoUniversal);
        universo.addAll(elementos);
        return new ConjuntoGenerico<>(elementos, universo);
    }

    /** @inheritDoc */
    @Override public Conjunto<T> union(Conjunto<T> segundoConjunto) {
        Set<T> resultado = getConjunto();
        resultado.addAll(segundoConjunto.getConjunto());
        return crear(resultado);
    }

    /** @inheritDoc */
    @Override public Conjunto<T> intersection(Conjunto<T> segundoConjunto) {
        Set<T> resultado = getConjunto();
        resultado.retainAll(segundoConjunto.getConjunto());
        return crear(resultado);
    }

    /** @inheritDoc */
    @Override public Conjunto<T> difference(Conjunto<T> segundoConjunto) {
        Set<T> resultado = getConjunto();
        resultado.removeAll(segundoConjunto.getConjunto());
        return crear(resultado);
    }

    /** @inheritDoc */
    @Override public Conjunto<T> complement() {
        Set<T> resultado = new LinkedHashSet<>(conjuntoUniversal);
        resultado.removeAll(conjunto);
        return crear(resultado);
    }

    /** @inheritDoc */
    @Override public Conjunto<T> cloneConjunto() { return crear(conjunto); }

    /** @inheritDoc */
    @Override public Conjunto<ParConjuntos<T>> productC(Conjunto<T> segundoConjunto) {
        Set<ParConjuntos<T>> resultado = new LinkedHashSet<>();
        productoRecursivo(new ArrayList<>(conjunto), new ArrayList<>(segundoConjunto.getConjunto()), 0, resultado);
        return new ConjuntoGenerico<>(resultado);
    }

    /**
     * Recorre recursivamente el primer conjunto y combina cada elemento con el segundo.
     * @param a Elementos del primer conjunto.
     * @param b Elementos del segundo conjunto.
     * @param i Índice actual.
     * @param resultado Acumulador de pares ordenados.
     */
    private void productoRecursivo(List<T> a, List<T> b, int i, Set<ParConjuntos<T>> resultado) {
        if (i == a.size() || b.isEmpty()) return;
        for (T elemento : b) resultado.add(new ParConjuntos<>(a.get(i), elemento));
        productoRecursivo(a, b, i + 1, resultado);
    }

    /** @inheritDoc */
    @Override public Conjunto<Conjunto<T>> pow() {
        Set<Conjunto<T>> resultado = new LinkedHashSet<>();
        potenciaRecursiva(new ArrayList<>(conjunto), 0, new LinkedHashSet<>(), resultado);
        return new ConjuntoGenerico<>(resultado);
    }

    /**
     * Genera subconjuntos incluyendo o excluyendo cada elemento.
     * @param elementos Lista de elementos originales.
     * @param i Índice actual.
     * @param actual Subconjunto en construcción.
     * @param resultado Acumulador de subconjuntos.
     */
    private void potenciaRecursiva(List<T> elementos, int i, Set<T> actual, Set<Conjunto<T>> resultado) {
        if (i == elementos.size()) {
            resultado.add(crear(actual));
            return;
        }
        potenciaRecursiva(elementos, i + 1, actual, resultado);
        T elemento = elementos.get(i);
        actual.add(elemento);
        potenciaRecursiva(elementos, i + 1, actual, resultado);
        actual.remove(elemento);
    }

    /** @inheritDoc */
    @Override public Set<T> getConjunto() { return new LinkedHashSet<>(conjunto); }

    /** @inheritDoc */
    @Override public int size() { return conjunto.size(); }

    /** Compara por elementos, independientemente del orden y del universo. */
    @Override public boolean equals(Object o) {
        return o instanceof ConjuntoGenerico<?> otro && conjunto.equals(otro.conjunto);
    }

    /** @return Código hash basado en los elementos. */
    @Override public int hashCode() { return conjunto.hashCode(); }

    /** @return Representación matemática del conjunto. */
    @Override public String toString() { return FormateadorConjuntos.formatearConjunto(this); }
}
