package app;

import java.util.List;

public class Vaca extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Muuu");
    }

    @Override
    public void describir() {
        System.out.println("Soy una vaca.");
    }

    public static void demo() {
        List<Animal> animales = List.of(new Perro(), new Gato(), new Vaca());
        for (Animal a : animales) {
            a.describir();
            a.hacerSonido();
        }
    }
}
