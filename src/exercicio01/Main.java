package exercicio01;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Candidato> listaCandidatos = new ArrayList<>();
        Candidato candidato1 = new Candidato("Alan", 4, 7);
        listaCandidatos.add(candidato1);
        Candidato candidato2 = new Candidato("Jhonatham", 51, 9);
        listaCandidatos.add(candidato2);
        Candidato candidato3 = new Candidato("Matheus", 5, 9);
        listaCandidatos.add(candidato3);
        Candidato candidato4 = new Candidato("Selmini", 4, 7);
        listaCandidatos.add(candidato4);

        /*listaCandidatos.sort(Comparator.comparing(Candidato :: getNotaTecnica).thenComparing
                (Candidato :: getAnosExperiencia).thenComparing(Candidato :: getNome).reversed());
        */

        //Critério de ordenação
        //Ao invés de colocar os critérios de ordenação diretamente no listaCandidatos.sort, eu posso criar uma variável e armazenar
        Comparator<Candidato> criterio = Comparator.comparing(Candidato :: getNotaTecnica)
                .thenComparing(Candidato :: getAnosExperiencia).reversed().thenComparing(Candidato::getNome);

        //Ordenando a lista
        listaCandidatos.sort(criterio);

        //Impressão dos dados
        listaCandidatos.forEach(candidato -> {
            System.out.println(candidato);
        });

    }
}
