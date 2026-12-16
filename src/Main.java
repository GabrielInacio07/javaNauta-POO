import model.House;
import model.Utils;

public class Main {

    public static void main(String[] args) {

        Integer cpf = 1111111;

        String cpfString = Utils.convertString(cpf);

        System.out.println(cpfString);
    }
}
