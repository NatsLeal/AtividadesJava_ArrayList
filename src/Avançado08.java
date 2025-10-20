import java.util.ArrayList;
import java.util.Scanner;

public class Avançado08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> frutas = new ArrayList<>();
        frutas.add("Maçã");
        frutas.add("Banana");
        frutas.add("Laranja");

        System.out.println("Lista atual: " + frutas);

        System.out.print("Digite uma fruta para inserir: ");
        String fruta = scanner.nextLine();

        System.out.print("Digite a posição para inserir (0 a " + frutas.size() + "): ");
        int pos = scanner.nextInt();
        scanner.nextLine();

        if (pos >= 0 && pos <= frutas.size()) {
            frutas.add(pos, fruta);
            System.out.println("Fruta adicionada.");
        } else {
            System.out.println("Posição inválida.");
        }

        System.out.println("Lista atualizada: " + frutas);

        scanner.close();
    }
}
