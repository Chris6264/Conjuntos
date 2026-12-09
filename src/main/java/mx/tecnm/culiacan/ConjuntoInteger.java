package mx.tecnm.culiacan;

import java.util.*;

/** Especialización de conjuntos para números enteros. */
public class ConjuntoInteger extends ConjuntoGenerico<Integer> {
    private static final Set<Integer> CONJUNTO_UNIVERSAL = new LinkedHashSet<>(List.of(1,2,3,4,5,6,7,8,9));

    /** Crea un conjunto vacío con el universo predeterminado. */
    public ConjuntoInteger() { this(Collections.emptySet()); }

    /** @param elementos Elementos iniciales del universo del 1 al 9. */
    public ConjuntoInteger(Collection<? extends Integer> elementos) {
        super(elementos, CONJUNTO_UNIVERSAL);
    }

    /**
     * @param elementos Elementos iniciales.
     * @param universo Universo personalizado de enteros.
     */
    public ConjuntoInteger(Collection<? extends Integer> elementos, Collection<? extends Integer> universo) {
        super(elementos, universo);
    }
}
