import java.util.ArrayList;

public class Exercicio08 {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(7);
        numeros.add(13);
        numeros.add(42);
        numeros.add(99);

        numeros.add(88);
        numeros.add(11);

        numeros.remove(1);

        numeros.set(0, 1000);

        System.out.println("Total de elementos na lista: " + numeros.size());

        System.out.println("Conteúdo da lista:");
        for (Integer num : numeros) {
            System.out.println(num);
        }
    }
}

