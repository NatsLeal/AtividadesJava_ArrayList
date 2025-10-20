import java.util.ArrayList;

public class Exercicio05 {
    public static void main(String[] args) {
        ArrayList<Character> letras = new ArrayList<>();
        letras.add('A');
        letras.add('B');
        letras.add('C');

        letras.add('D');
        letras.add('E');

        letras.remove(2);

        letras.set(0, 'Z');
        
        System.out.println("Elemento na posição 3: " + letras.get(3));
    }
}
