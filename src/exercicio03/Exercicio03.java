package exercicio03;

import java.util.*;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Map<Character, Integer> contador = new HashMap<>();

        System.out.print("Insira uma frase: ");
        String frase = sc.nextLine();

        for (char c : frase.toLowerCase().toCharArray()) {
            if (Character.isLetter(c)) {
                contador.put(c, contador.getOrDefault(c, 0) + 1);
            }
        }

        //Constrói uma árvore rubro-negra com as chaves
        Set<Character> chaves = contador.keySet();
        TreeSet<Character> tree = new TreeSet<>(chaves);

        tree.forEach(c -> {
            System.out.println("Chave: " + c + " Valor: " + contador.get(c));
        });
    }
}
