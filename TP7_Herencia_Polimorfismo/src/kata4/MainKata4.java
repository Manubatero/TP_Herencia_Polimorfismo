package kata4;

import java.util.ArrayList;
import java.util.List;

public class MainKata4 {
    public static void main(String[] args) {
        List<Animal> animales = new ArrayList<>();
        animales.add(new Perro());
        animales.add(new Gato());
        animales.add(new Vaca());

        for (Animal a : animales) {
            a.describirAnimal();
            a.hacerSonido(); // Polimorfismo dinámico
        }
    }
}