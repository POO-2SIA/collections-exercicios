package exercicio01;

public class Candidato {
    private String nome;
    private int anosExperiencia;
    private double notaTecnica;

    public Candidato(String nome, int anosExperiencia, double notaTecnica) {
        this.nome = nome;
        this.anosExperiencia = anosExperiencia;
        this.notaTecnica = notaTecnica;
    }

    public String getNome() {
        return nome;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public double getNotaTecnica() {
        return notaTecnica;
    }

    public String toString() {
        return String.format("Nome: %s | Nota técnica: %.1f | Anos de Experiência: %d",
                nome, notaTecnica, anosExperiencia);
    }
}
