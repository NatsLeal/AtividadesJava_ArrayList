import java.util.ArrayList;

public class Exercicio09 {
    public static void main(String[] args) {
        ArrayList<Boolean> statusTarefas = new ArrayList<>();
        statusTarefas.add(true);
        statusTarefas.add(false);
        statusTarefas.add(true);

        statusTarefas.add(false);

        statusTarefas.remove(0);

        statusTarefas.set(1, true);

        boolean temFalse = statusTarefas.contains(false);

        System.out.println("Status das tarefas:");
        for (Boolean status : statusTarefas) {
            System.out.println(status);
        }

        System.out.println("\nHá algum 'false' na lista? " + (temFalse ? "Sim" : "Não"));
    }
}
