import model.ContaBancaria;

public class Main {

    public static void main(String[] args) {

        ContaBancaria bancaria = new ContaBancaria(500.00, "Joao");

        bancaria.showDetails();
        bancaria.setSaldo(bancaria.getSaldo() + 500);
        bancaria.showDetails();
    }
}
