import java.util.ArrayList;
import java.util.Scanner;

public class Avançado01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            System.out.print("Digite o " + i + "º nome: ");
            nomes.add(scanner.nextLine());
        }

        System.out.println("Nomes digitados:");
        for (String nome : nomes) {
            System.out.println(nome);
        }

        scanner.close();
    }
}


