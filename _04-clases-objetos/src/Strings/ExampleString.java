package Strings;

public class ExampleString {
    public static void main(String[] args) {
        String name = "Luciano";

        // Un String es inmutable, en este ejemplo se ve que genera un nuevo String para convertirlo a mayúsculas
        System.out.println("Hola " + name.toUpperCase());
        System.out.println("Hola " + name);

        Person person = new Person("Luciano", "Reguera");
        System.out.println(person.toString());
    }
}
