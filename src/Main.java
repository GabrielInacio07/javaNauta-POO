import model.Polimorfismo.Calculadora;
import model.Polimorfismo.Carro;
import model.Polimorfismo.Transporte;

public class Main {

    public static void main(String[] args) {

        int numberInt = 10;
        int numberInt2 = 20;

        double numberDouble = 10.5;
        double numberDouble2 = 30.5;

        Transporte transporte = new Transporte();
        Carro carrro = new Carro();

        System.out.println(Calculadora.somar(numberInt, numberInt2));
        System.out.println(Calculadora.somar(numberDouble, numberDouble2));

        transporte.mover();
        carrro.mover();
    }
}
