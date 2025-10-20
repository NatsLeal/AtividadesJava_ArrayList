import java.util.ArrayList;

public class Exercicio06 {
    public static void main(String[] args) {
        ArrayList<String> cidades = new ArrayList<>();
        cidades.add("Rio de Janeiro");
        cidades.add("Belo Horizonte");
        cidades.add("Salvador");

        cidades.add("São Paulo");
        cidades.add("Curitiba");

        cidades.remove(4);

        cidades.set(1, "Recife");

        boolean temSaoPaulo = cidades.contains("São Paulo");

        System.out.println("Lista de cidades:");
        for (String cidade : cidades) {
            System.out.println(cidade);
        }

        System.out.println("\n'São Paulo' está na lista? " + (temSaoPaulo ? "Sim" : "Não"));
    }
}
