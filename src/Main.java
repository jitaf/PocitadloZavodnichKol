import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Random random = new Random();
        Auto auticko = new Auto(random.nextInt(10), "Auto 1");  //lepsi by bylo ukladat instance do Listu
        Auto auticko2 = new Auto(random.nextInt(10), "Auto 2");
        Auto auticko3 = new Auto(random.nextInt(10), "Auto 3");
        Auto auticko4 = new Auto(random.nextInt(10), "Auto 4");
        Auto auticko5 = new Auto(random.nextInt(10), "Auto 5");

        Thread autoVlano1 = new Thread(auticko); //lepsi by bylo ukladat instance do Listu
        Thread autoVlano2 = new Thread(auticko2);
        Thread autoVlano3 = new Thread(auticko3);
        Thread autoVlano4 = new Thread(auticko4);
        Thread autoVlano5 = new Thread(auticko5);

        autoVlano1.start();
        autoVlano2.start();
        autoVlano3.start();
        autoVlano4.start();
        autoVlano5.start();

        try {
            autoVlano1.join();
            autoVlano2.join();
            autoVlano3.join();
            autoVlano4.join();
            autoVlano5.join();
        } catch (InterruptedException e) {
            System.err.println("Chyba v behu vlaken.");
            throw new RuntimeException(e);
        }

        System.out.println("Zavod skoncil. Celkovy pocet ujetych kol je " + Zavod.getPocetKol());

        List<Auto> auta = List.of(auticko, auticko2, auticko3, auticko4, auticko5);

        Auto vitez = auta.get(0); // První auto jako výchozí
        for (Auto auto : auta) {
            if (auto.getCasDokonceni().isBefore(vitez.getCasDokonceni())) {
                vitez = auto; // Najdi auto s nejmenším časem
            }

        }

        System.out.println("Vitez: " + vitez.getName());
    }
}