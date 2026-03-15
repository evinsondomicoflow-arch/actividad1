public class Biblioteca {


             String title;
             String author;
                     int age;
     boolean avalaible;

     public Biblioteca (String title, String author int  age, boolean avaible) {

         this.title = title;
         this.author = author;
         this.age = age;
         this.avaible = avaible;

         public void mostrarLibro() {
         System.out.println("Titulo: " + title);
         System.out.println(" autor: " + author);
         System.out.println( " Año: " + age);
         System.out.println( " Disponible: " + avaible);

         public static void main(String[] arggs) {

             Biblioteca libro1 = new Biblioteca("cien años de soledad", " grabiel garcia marquez", 1967, true);
             Biblioteca libro2 = new Biblioteca("Don quijote","Miguel de cervantes", 1605, false);

             libro1.mostrarLibro();

             System.out.println("-------------------");
             libro2.mostrarLibro();
             }


             }


     }









}
