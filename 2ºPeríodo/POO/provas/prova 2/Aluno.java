public class Aluno {
    private String matricula;
    private String nome;
    private String turma;

    public Aluno(String matricula, String nome, String turma) {
        this.matricula = matricula;
        this.nome = nome;
        this.turma = turma;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getTurma() {
        return turma;
    }

    @Override
    public String toString() {
        return nome + " (Mat: " + matricula + " - Turma: " + turma + ")";
    }
}