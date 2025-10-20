import java.util.ArrayList;
import java.util.Scanner;

public class Avançado06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();

        nomes.add("Pedro");
        nomes.add("Trevor");
        nomes.add("Deisynho");

        System.out.println("Lista atual: " + nomes);

        System.out.print("Digite o nome que deseja substituir: ");
        String antigo = scanner.nextLine();

        if (nomes.contains(antigo)) {
            System.out.print("Digite o novo nome: ");
            String novo = scanner.nextLine();
            int pos = nomes.indexOf(antigo);
            nomes.set(pos, novo);
            System.out.println("Nome substituído.");
        } else {
            System.out.println("Nome não encontrado.");
        }

        System.out.println("Lista atualizada: " + nomes);

        scanner.close();
    }
}
