package mx.tecnm.culiacan;

/**
 * Representa un par ordenado del producto cartesiano.
 * @param <T> Tipo de los elementos.
 * @param primerConjunto Elemento del primer conjunto.
 * @param segundoConjunto Elemento del segundo conjunto.
 */
public record ParConjuntos<T>(T primerConjunto, T segundoConjunto) {
    /** @return Representación del par entre paréntesis. */
    @Override public String toString() {
        return "(" + primerConjunto + ", " + segundoConjunto + ")";
    }
}
