import java.util.ArrayList;
import java.util.Scanner;

public class Avançado10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        System.out.println("Digite números inteiros para somar (digite 0 para parar):");
        while (true) {
            int num = scanner.nextInt();
            if (num == 0) break;
            numeros.add(num);
        }

        int soma = 0;
        for (int n : numeros) {
            soma += n;
        }

        System.out.println("A soma dos números é: " + soma);

        scanner.close();
    }
}
