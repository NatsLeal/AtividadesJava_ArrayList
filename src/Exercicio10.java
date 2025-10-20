import java.util.ArrayList;

public class Exercicio10 {
    public static void main(String[] args) {
        ArrayList<Double> notas = new ArrayList<>();
        notas.add(7.5);
        notas.add(8.0);
        notas.add(9.5);

        notas.add(6.0);
        notas.add(10.0);

        notas.remove(2);

        notas.set(1, 10.0);

        double soma = 0.0;
        for (double nota : notas) {
            soma += nota;
        }
        double media = soma / notas.size();

        System.out.println("Notas na lista:");
        for (double nota : notas) {
            System.out.println(nota);
        }

        System.out.printf("\nMédia das notas: %.2f\n", media);
    }
}

