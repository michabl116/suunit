package Tehtava20;


import java.util.Iterator;


public class FibonacciIterator implements Iterator<Integer> {
    // Cantidad de números que ya se han generado.
    private int count = 0;
    // Límite de números que debe entregar este iterador.
    private final int maxCount;
    // Dos valores anteriores usados para calcular el siguiente número.
    private int prev = 0;
    private int curr = 1;

    public FibonacciIterator(int maxCount) {
        this.maxCount = maxCount;
    }

    @Override
    public boolean hasNext() {
        // Hay otro elemento mientras no se alcance la cantidad solicitada.
        return count < maxCount;
    }

    @Override
    public Integer next() {
        // Guarda el número actual para devolverlo y avanza la secuencia.
        count++;
        int nextValue = curr;
        int temp = curr;
        curr = curr + prev;
        prev = temp;
        return nextValue;
    }
}
