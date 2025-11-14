package Statics.Methods;

import java.util.Scanner;

public class MathMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa un número");
        int number1 = scanner.nextInt();
        System.out.println("Ingresa un número");
        int number2 = scanner.nextInt();
        System.out.println("Ingresar operación: [1-suma/2-resta]");
        int option = scanner.nextInt();
        int result = 0;

        if (option == 1) {
            result = Math.add(number1, number2);
        } else {
            result = Math.substract(number1, number2);
        }
        System.out.println("El resultado de la operación es: " + result);
    }
}
