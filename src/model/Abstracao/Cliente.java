package model.Abstracao;

public class Cliente extends Pessoa {

    public Cliente(String nome, String documento, Endereco endereco) {
        super(nome, documento, endereco);
    }

    @Override
    public String getTipo() {
        return "Cliente";
    }
}
