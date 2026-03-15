public class Estudiantes {
    String nombre;
    int edad;
    String carrera;


    public static void main(String[] args) {

        Estudiante alumno = new Estudiante();
        alumno.nombre = "juan";
        alumno.edad = 18;
        alumno.carrera = "Ingenieria";

        System.out.println("Nombre: " + alumno.nombre);
        System.out.println("Edad: " + alumno.edad);
        System.out.println("Carrera: " + alumno.carrera);

    }

}
