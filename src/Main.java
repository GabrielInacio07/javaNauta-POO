import model.herança.Cachorro;

public class Main {

    public static void main(String[] args) {

        Cachorro dog = new Cachorro();

        dog.emitirSom("latindo");
        dog.comer("Ração");
        dog.dormir();
    }
}
