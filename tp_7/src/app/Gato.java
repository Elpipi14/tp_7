package app;

public class Gato extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Miau miau");
    }

    @Override
    public void describir() {
        System.out.println("Soy un gato.");
    }
}
