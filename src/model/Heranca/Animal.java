package model.Heranca;

public class Animal {

    public void comer(String alimento){
        System.out.println("Comendo o alimento: " +  alimento);
    }

    public void dormir(){
        System.out.println("Animal está dormindo");
    }

    public void emitirSom(String som){
        System.out.println("O animal está: " + som);
    }
}
