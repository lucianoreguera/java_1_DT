package condicionales;

public class Condicionales {
    public static void main(String[] args) {
        int age = 25;
        int day = 5;
        float average = 7.5F;

        if (age > 18) {
            System.out.println("Es mayor a 18");
        } else if (age == 18) {
            System.out.println("Tiene 18");
        } else {
            System.out.println("Es menor a 18");
        }

        // Buenas prácticas para condicionales
        // Supongamos necesito evaluar si es mayor en varios lados conviene hacer la evaluación fuera del if
        boolean isAdult = age > 17;
        boolean hasAverage = average > 7;

        if (isAdult) {
            System.out.println("Es mayor");
        }

        if (isAdult && hasAverage) {
            System.out.println("El alumno cumple con los requisitos");
        }

        switch (day) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sábado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Dato no válido");
                break;
        }
    }
}
