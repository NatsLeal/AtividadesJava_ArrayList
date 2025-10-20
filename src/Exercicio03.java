import java.util.ArrayList;

public class Exercicio03 {
    public static void main(String[] args) {

        ArrayList<Double> valor = new ArrayList<>();
        valor.add(19.99);
        valor.add(35.50);
        valor.add(12.00);

        valor.add(49.90);
        valor.add(27.80);

        valor.remove(0);

        valor.set(2, 100.00);

        System.out.println("Preço na última posição: " + valor.get(3));

        System.out.println("\nLista final:");
        for (int i = 0; i < valor.size(); i++) {
            System.out.println("Posição " + i + ": " + valor.get(i));
        }
    }
}