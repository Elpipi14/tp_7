package app;

public class Auto extends Vehiculo {
    private int cantidadPuertas;

    public Auto(String marca, String modelo, int cantidadPuertas) {
        super(marca, modelo);
        this.cantidadPuertas = cantidadPuertas;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Auto - Marca: " + marca + ", Modelo: " + modelo + ", Puertas: " + cantidadPuertas);
    }

    public static void demo() {
        Auto a = new Auto("Toyota", "Corolla", 4);
        a.mostrarInfo();
    }
}
