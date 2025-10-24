package app;

public class Rectangulo extends Figura {
    private final double base, altura;

    public Rectangulo(double base, double altura) {
        super("Rectangulo");
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    public static void demo() {
        Figura[] figuras = {
            new Circulo(2.5),
            new Rectangulo(3, 5),
            new Circulo(1.2)
        };
        for (Figura f : figuras) f.imprimirArea();
    }
}
