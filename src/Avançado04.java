import java.util.ArrayList;
import java.util.Scanner;

public class Avançado04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();

        String entrada;
        while (true) {
            System.out.print("Digite um nome (ou 'fim' para parar): ");
            entrada = scanner.nextLine();
            if (entrada.equalsIgnoreCase("fim")) {
                break;
            }
            nomes.add(entrada);
        }

        System.out.println("Total de nomes inseridos: " + nomes.size());

        scanner.close();
    }
}

