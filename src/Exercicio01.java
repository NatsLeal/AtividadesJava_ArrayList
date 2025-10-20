import java.util.ArrayList;

public class Exercicio01 {
    public static void main(String[] args) {

        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("João");
        nomes.add("Ana");
        nomes.add("Pedro");

        nomes.add("Lucas");
        nomes.add("Maria");

        nomes.remove(1);

        nomes.set(3, "Carlos");

        System.out.println("Nome na posição 0: " + nomes.get(0));

        System.out.println("\nLista final:");
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println("Posição " + i + ": " + nomes.get(i));
        }
    }
}