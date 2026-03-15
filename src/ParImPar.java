import java.util.Scanner;
public class ParImPar {
    public static void main(String[] args) {
       Scanner leer = new
               Scanner(System.in);
       int numero;
       System.out.println("Ingrese un numero:");
       numero = leer.nextInt();
       if (numero % 2== 0) {
           System.out.println("El numero es PAR");

       }else {
           System.out.print("El numero es IMPAR");
       }

    }
}


