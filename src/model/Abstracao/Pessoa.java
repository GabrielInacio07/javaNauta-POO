package model.Abstracao;

public abstract class Pessoa {
    private String nome;
    private String documento;
    private Endereco endereco;   // composição: Pessoa TEM um endereço

    public Pessoa(String nome, String documento, Endereco endereco) {
        this.nome = nome;
        this.documento = documento;
        this.endereco = endereco;
    }

    // método concreto: todas as filhas herdam pronto
    public String exibirDados() {
        return nome + " | Doc: " + documento + " | " + endereco + " | " + getTipo();
    }

    // método abstrato: cada filha é OBRIGADA a implementar do seu jeito
    public abstract String getTipo();


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}