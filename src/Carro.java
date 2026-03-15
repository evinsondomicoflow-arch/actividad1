public class Carro {
    // atributos
    String marca;
    String modelo;
    int velocidad;

    // construtor
    public Carro(String marca, String modelo, int velocidad) {

        this.marca = marca;
            this.modelo = modelo;
            this.velocidad = velocidad;


            Public void mostrarDtos() {
            System.out.println("marca: " + marca);
            System.out.println("modelo: " + modelo);
            System.out.println("velocidad: " + velocidad + ", km/h");

            public static void main (String[]args){

                Carro carro1 = new Carro("Toyota", "corolla", 120);

                carro1.mostrarDatos();

            }

        }