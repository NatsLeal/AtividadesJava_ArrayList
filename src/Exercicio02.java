import java.util.ArrayList;

public class Exercicio02 {
    public static void main(String[] args) {

        ArrayList<Integer> idades = new ArrayList<>();
        idades.add(18);
        idades.add(25);
        idades.add(30);
        idades.add(40);

        idades.add(22);

        idades.remove(2);

        idades.set(1, 99);

        System.out.println("Tamanho da lista: " + idades.size());

        System.out.println("\nLista final:");
        for (int i = 0; i < idades.size(); i++) {
            System.out.println("Posição " + i + ": " + idades.get(i));
        }
    }
}