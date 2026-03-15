import java.util.Scanner;

   public class NotasIngresadas {
       public static void main(String[] args) {
           Scanner leer = new Scanner(System.in);
           double nota1,nota2,nota3, promedio;
           System.out.println("Ingrese la primera nota:");
           nota1 = leer.nextDouble();

           System.out.println("Ingrese la segunda nota:");
           nota2 = leer.nextDouble();

           System.out .println("Ingrese la tercera nota");
           nota3 = leer.nextDouble();

           promedio =( nota1 + nota2 + nota3) / 3;
           // if para validar
           if(promedio>=3) {
               System.out.println(" Aprobado con promedio: " + promedio);
           }else{
                   System.out.println("Reprobado con promedio:" + promedio);
               }
       }
}
