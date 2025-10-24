package app;

public class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Guau guau");
    }

    @Override
    public void describir() {
        System.out.println("Soy un perro.");
    }
}
