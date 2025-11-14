package bucles;

public class Bucle {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Valor: " + i);
        }
        System.out.println("Fin Bucle For");

        int counter = 1;
        int acum = 0;
        while (counter <= 5) {
            System.out.println("Counter: " + counter);
            acum = acum + counter;
            counter++;
        }
        System.out.println("Acumulador: " + acum);
        System.out.println("Fin Bucle While");

        int counter2 = 1;
        int acum2 = 0;
        do {
            System.out.println("Counter 2: " + counter2);
            acum2 = acum2 + counter2;
            counter2++;
        } while (counter2 <= 5);
        System.out.println("Acumulador 2: " + acum2);
        System.out.println("Fin Bucle Do While");

        // Buenas prácticas con bucles
        final int MAX_COUNT = 5;
        for (int currentNumber = 1; currentNumber <= MAX_COUNT; currentNumber++) {
            System.out.println("Current Number: " + currentNumber);
        }
    }
}
