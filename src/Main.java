import model.House;

public class Main {

    public static void main(String[] args) {

            House house = new House();

            house.cor = "Preto";
            house.showHouse();

            house.pintar("Azul");
            house.showHouse();
    }
}
