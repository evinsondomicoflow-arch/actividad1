import java.util.Scanner;
public class SalarioDescuento {
    public static void main(String[] args) {
        Scanner entrada = new
                Scanner(System.in);
        double salario;
        double salud;
        double pension;
        double totalDescuento;
        double salarioFinal;

        System.out.print("Ingrese el salario: ");
        salario = entrada.nextDouble();

        // Descuentos
    salud = salario * 0.04;
    pension = salario * 0.04;

    totalDescuento = salud + pension;
    salarioFinal = salario - totalDescuento;

    System.out.println("Descuento salud): " + salud);
    System.out.println("Descuento pension): " + pension);
    System.out.println("Total descuento): " + totalDescuento);
    System.out.println("Salario final): " + salarioFinal);







