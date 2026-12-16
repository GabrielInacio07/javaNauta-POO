package model;

public class House {

    public int metragem;
    public int numberQuartos;
    public int numberBanheiro;
    public String cor;
    public String material;


    public  void showHouse(){
        System.out.println("Metragem: " + metragem);
        System.out.println("Quartos: " + numberQuartos);
        System.out.println("Banheiro: " + numberBanheiro);
        System.out.println("Cor: " + cor);
        System.out.println("Material: " + material);
    }

}
