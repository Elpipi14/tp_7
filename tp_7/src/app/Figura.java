package app;

public abstract class Figura {
    private final String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }

    public abstract double calcularArea();

    public void imprimirArea() {
        System.out.printf("%s -> Area: %.2f%n", nombre, calcularArea());
    }
}
