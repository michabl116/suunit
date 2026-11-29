package Tehtava20;


public class Main {
    public static void main(String[] args) {
        // Define cuántos números de Fibonacci se mostrarán.
        int numberOfElements = 10;
        // Crea una secuencia que producirá esa cantidad de números.
        Sequence fibonacci = new FibonacciSequence(numberOfElements);

        // Muestra los números recorriendo la secuencia uno por uno.
        System.out.println("First " + numberOfElements + " Fibonacci numbers:");
        for (Integer num : fibonacci) {
            System.out.print(num + " ");
        }
    }
}
