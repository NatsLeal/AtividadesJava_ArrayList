import java.util.ArrayList;

public class Avançado07 {
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<>();

        lista.add("Maçã");
        lista.add("Banana");
        lista.add("Laranja");

        System.out.println("Lista antes de limpar: " + lista);

        lista.clear();

        System.out.println("Lista depois de limpar: " + lista);
        System.out.println("Está vazia? " + lista.isEmpty());
    }
}

