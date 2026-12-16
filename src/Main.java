import model.House;

public class Main {

    public static void main(String[] args) {

        House casa = new House();

        casa.metragem = 60;
        casa.numberQuartos = 5;
        casa.numberBanheiro = 2;
        casa.cor = "AZUL";
        casa.material = "Alvenaria";

        casa.showHouse();

    }
}
