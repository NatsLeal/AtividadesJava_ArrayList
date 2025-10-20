import java.util.ArrayList;

public class Exercicio07 {
    public static void main(String[] args) {
        ArrayList<Double> temperaturas = new ArrayList<>();
        temperaturas.add(22.5);
        temperaturas.add(30.0);
        temperaturas.add(18.7);

        temperaturas.add(26.3);
        temperaturas.add(28.1);

        temperaturas.remove(3);

        temperaturas.set(2, 25.0);

        System.out.println("Lista de temperaturas:");
        for (Double temp : temperaturas) {
            System.out.println(temp);
        }
    }
}

