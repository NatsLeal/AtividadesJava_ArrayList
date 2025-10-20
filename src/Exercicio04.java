import java.util.ArrayList;

public class Exercicio04 {
    public static void main(String[] args) {
        ArrayList<Boolean> respostas = new ArrayList<>();
        respostas.add(true);
        respostas.add(false);
        respostas.add(true);

        respostas.add(true);
        respostas.add(true);

        respostas.remove(1);

        respostas.set(0, false);

        System.out.println("Valores da lista:");
        for (Boolean valor : respostas) {
            System.out.println(valor);
        }
    }
}