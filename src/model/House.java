package model;

public class House implements Construcao {

    public String cor;

    @Override
    public void showHouse(){
        System.out.println("Cor: " + cor);
    }

    @Override
    public void pintar(String newCor) {
        cor = newCor;
    }
}
