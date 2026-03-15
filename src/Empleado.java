public class Empleado {
    String nombre;
    double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario; }

    public void mostrarEmpleado() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario: $" + salario);


        public static void main(String[] args) {

            Empleado emp1= new Empleado("carlos", 2000000);

            emp1.mostrarEmpleado();
        }


    }
}
