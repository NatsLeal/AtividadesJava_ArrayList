import java.util.ArrayList;
import java.util.Scanner;

public class Avançado05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            System.out.print("Digite o " + i + "º nome: ");
            nomes.add(scanner.nextLine());
        }

        System.out.println("Nomes em ordem inversa:");
        for (int i = nomes.size() - 1; i >= 0; i--) {
            System.out.println(nomes.get(i));
        }

        scanner.close();
    }
}

