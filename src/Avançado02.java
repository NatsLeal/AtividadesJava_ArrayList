import java.util.ArrayList;
import java.util.Scanner;

public class Avançado02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            System.out.print("Digite o " + i + "º nome: ");
            nomes.add(scanner.nextLine());
        }

        System.out.print("Digite um nome para verificar: ");
        String nome = scanner.nextLine();

        if (nomes.contains(nome)) {
            System.out.println("O nome está na lista.");
        } else {
            System.out.println("O nome NÃO está na lista.");
        }

        scanner.close();
    }
}

