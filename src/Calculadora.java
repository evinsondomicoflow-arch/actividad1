import jdk.dynalink.beans.StaticClass;

import java.util.Scanner;

    public class Calculadora {

    public StaticClass.void main(String[] args) {

        Scanner entrada= new Scanner(System.in);

        int num1,num2;

        System.out.print("Ingrese el primer numero: ");
        num1=entrada.nextInt();

        System.out.print("Ingre el segundo numero: ");
        num2 =entrada.nextInt();

        int suma = num1 + num2;
        int resta = num1 - num2;
        int multiplicacion = num1 * num2;
        int residuo = num1 % num2;

        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("multiplicacion: " + multiplicacion);
        System.out.println("Residuo: " + residuo);





    }
}
