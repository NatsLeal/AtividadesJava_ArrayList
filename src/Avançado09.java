import java.util.ArrayList;
import java.util.Scanner;

public class Avançado09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        System.out.println("Digite 5 números inteiros (podem repetir):");
        for (int i = 0; i < 5; i++) {
            numeros.add(scanner.nextInt());
        }

        System.out.print("Digite um número para contar: ");
        int num = scanner.nextInt();

        int count = 0;
        for (int n : numeros) {
            if (n == num) {
                count++;
            }
        }

        System.out.println("O número " + num + " aparece " + count + " vez(es).");

        scanner.close();
    }
}

