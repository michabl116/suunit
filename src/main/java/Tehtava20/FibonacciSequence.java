package Tehtava20;


import java.util.Iterator;


// Representa una secuencia de Fibonacci que puede recorrerse con un for-each.
public class FibonacciSequence implements Sequence {
    // Cantidad máxima de números que producirá la secuencia.
    private final int maxCount;

    public FibonacciSequence(int maxCount) {
        this.maxCount = maxCount;
    }

    @Override
    public Iterator<Integer> iterator() {
        // Cada recorrido obtiene un iterador nuevo que empieza desde el inicio.
        return new FibonacciIterator(maxCount);
    }
}
