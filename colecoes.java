import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class colecoes {

    public static void main(String[] args) {
        List<String> masculino = new ArrayList<>();
        List<String> feminino = new ArrayList<>();


        Scanner s = new Scanner(System.in);
        System.out.println("Digite seu nome:");
        String nome = s.nextLine();
        System.out.println("Digite seu sexo:");
        String Sexo = s.nextLine();

        if (Sexo.equals("Masculino")) {
            masculino.add(nome);
            System.out.println("Homens Cadastrados:" + masculino);
        } else if (Sexo.equals("Feminino")) {
            feminino.add(nome);
        }
        System.out.println("Mulheres Cadastradas:" + feminino);

    }
}











