package Tehtava20;


import java.util.Iterator;

// Define una secuencia recorrible de números enteros.
public interface Sequence extends Iterable<Integer> {
    @Override
    // Proporciona el iterador que entrega los elementos de la secuencia.
    Iterator<Integer> iterator();
}
