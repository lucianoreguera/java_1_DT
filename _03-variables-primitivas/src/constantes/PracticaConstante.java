package constantes;

public class PracticaConstante {
    public static void main(String[] args) {
        final double TAX_RATE = 0.10;
        float grossSalary = 3000;
        double netSalary = grossSalary * (1 - TAX_RATE);
        System.out.println("netSalary = $" + netSalary);
    }
}
