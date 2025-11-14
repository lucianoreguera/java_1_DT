package scanner;

import java.util.Scanner;

public class NumberCompare {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el primer número");
        int firstNumber = scanner.nextInt();
        System.out.println("Ingrese el segundo número");
        int secondNumber = scanner.nextInt();
        int sum = firstNumber + secondNumber;
        int diff = firstNumber - secondNumber;

        System.out.println("a + b = " + sum);
        System.out.println("a - b = " + diff);

        if (firstNumber > secondNumber) {
            System.out.println(firstNumber + " es mayor");
        } else if (secondNumber > firstNumber){
            System.out.println(secondNumber + " es mayor");
        } else {
            System.out.println(firstNumber + " y " + secondNumber + " son iguales");
        }

        System.out.println("Fin de la App");
        scanner.close();
    }
}
