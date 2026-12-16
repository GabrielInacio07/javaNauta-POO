import model.Abstracao.Cliente;
import model.Abstracao.Endereco;
import model.Abstracao.Funcionario;
import model.Abstracao.Pessoa;
//teeste
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Endereco end = new Endereco("Rua A", "100", "Maringá", "PR");

        Funcionario f = new Funcionario("Gabriel", "123", end, "Dev", 5000);
        Cliente c = new Cliente("Maria", "456", end);

        System.out.println(f.exibirDados());
        System.out.println(c.exibirDados());
        System.out.println("Salário: " + f.calcularSalario());

        List<Pessoa> pessoas = List.of(f, c);
        for (Pessoa p : pessoas) {
            System.out.println(p.getTipo());

        }
    }
}
