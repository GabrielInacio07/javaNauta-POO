package model;

public class House implements Construcao {

    public String cor;

    @Override
    public void showDetails() {
        System.out.println("Cor: " + cor);
    }

}
