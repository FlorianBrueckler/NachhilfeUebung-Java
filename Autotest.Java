public class AutoTest {
    public static void main(String[] args) {

        Auto auto = new Auto("Volkswagen",2016,160);
        System.out.println(auto);
        auto.beschleunigung(13);
        System.out.println(auto);
        auto.bremsen(15);
        System.out.println(auto);
        auto.anzeigen();
    }
}
