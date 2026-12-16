package model.Abstracao;

public class Funcionario extends Pessoa implements Remuneravel {
    private String cargo;
    private double salarioBase;

    public Funcionario(String nome, String documento, Endereco endereco,
                       String cargo, double salarioBase) {
        super(nome, documento, endereco);
        this.cargo = cargo;
        this.salarioBase = salarioBase;
    }

    @Override
    public String getTipo() {
        return "Funcionário - " + cargo;
    }

    @Override
    public double calcularSalario() {
        return salarioBase;
    }
}