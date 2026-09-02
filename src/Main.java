import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Animal> animais = new ArrayList<>();

        animais.add(new CaoVoador("Banzai", 100));
        animais.add(new GatoLaser("X Gato", 50));
        animais.add(new GatoTeleporte("/tp @a", 100));

        for (Animal animal : animais) {

            System.out.println("\n====================");

            animal.identificar();
            animal.brincar();

        }
    }
}