package finalProject;

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean repeat;
        String name;

        do {
            System.out.println("Ingrese el nombre del alumno");
            name = scanner.nextLine();

            System.out.println("Ingrese las notas");
            float grade1 = scanner.nextFloat();
            float grade2 = scanner.nextFloat();
            float grade3 = scanner.nextFloat();

            float average = (grade1 + grade2 + grade3) / 3;

            if (average >= 6) {
                System.out.println("Alumno: " + name + " - Promedio: " + average + " - Condición: Aprobado");
            } else {
                System.out.println("Alumno: " + name + " - Promedio: " + average + " - Condición: Desaprobado");
            }

            System.out.println("¿Desea cargar mas datos?[1-si / 0-no]");
            int option = scanner.nextInt();
            repeat = option == 1;

            // Consumir el '\n' que dejó nextInt()
            scanner.nextLine();
        } while (repeat);

        System.out.println("Fin App");
        scanner.close();
    }
}
