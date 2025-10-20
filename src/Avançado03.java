import java.util.ArrayList;
import java.util.Scanner;

public class Avançado03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            System.out.print("Digite o " + i + "º nome: ");
            nomes.add(scanner.nextLine());
        }

        System.out.print("Digite um nome para remover: ");
        String nomeRemover = scanner.nextLine();

        if (nomes.remove(nomeRemover)) {
            System.out.println("Nome removido com sucesso.");
        } else {
            System.out.println("Nome não encontrado.");
        }

        System.out.println("\nLista atual: ");
        for (String nome : nomes) {
            System.out.println(nome);

            scanner.close();
        }
    }
}

