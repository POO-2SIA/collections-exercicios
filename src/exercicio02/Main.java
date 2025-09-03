package exercicio02;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Aluno> BD = new HashSet<>();
        Set<Aluno> EstruturaBD = new HashSet<>();

        //Alunos matriculados em Banco de Dados
        Aluno a1 = new Aluno(1, "Lucas", "Banco de Dados");
        BD.add(a1);
        Aluno a2 = new Aluno(1, "Lucas", "Banco de Dados");
        BD.add(a2);
        Aluno a3 = new Aluno(2, "Selmini", "Banco de Dados");
        BD.add(a3);

        //Alunos matriculados em Estrutura de Banco de Dados
        Aluno a4 = new Aluno(3, "Matheus", "Estrutura de Banco de Dados");
        EstruturaBD.add(a4);
        Aluno a5 = new Aluno(1, "Lucas", "Estrutura de Banco de Dados");
        EstruturaBD.add(a5);

        //Impressões dos dados
        System.out.println("Alunos no curso de Banco de Dados: ");
        BD.forEach(aluno -> {
            System.out.println(aluno);
        });
        System.out.println();
        System.out.println("Alunos no curso de Estrutura de Banco de Dados: ");
        EstruturaBD.forEach(aluno -> {
            System.out.println(aluno);
        });
        System.out.println();
        System.out.println("Alunos nos dois cursos: ");

    }
}
