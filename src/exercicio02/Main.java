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
        /*  System.out.println("Alunos no curso de Banco de Dados: ");
        BD.forEach(aluno -> {
            System.out.println(aluno);
        });

        System.out.println();

        System.out.println("Alunos no curso de Estrutura de Banco de Dados: ");
        EstruturaBD.forEach(aluno -> {
            System.out.println(aluno);
        });
        */

        //Lista de todos os alunos matriculados
        System.out.println("Alunos matriculados nas duas disciplinas");
        Set<Aluno> uniao = new HashSet<>(BD);
        uniao.addAll(EstruturaBD);
        uniao.forEach(aluno -> {
            System.out.println(aluno);
        });

        System.out.println();

        //Listas dos alunos matriculados nas duas disciplinas
        System.out.println("Alunos nos dois cursos: ");
        Set<Aluno> alunosEmComum = new HashSet<>(BD);
        alunosEmComum.retainAll(EstruturaBD);
        alunosEmComum.forEach(aluno -> {
            System.out.println(aluno);
        });

        System.out.println();

        //Lista de Alunos somente do Banco de Dados
        System.out.println("Alunos matriculados apenas em Banco de Dados: ");
        Set<Aluno> apenasBD = new HashSet<>(BD);
        apenasBD.removeAll(EstruturaBD);
        apenasBD.forEach(aluno -> {
            System.out.println(aluno);
        });
    }
}
