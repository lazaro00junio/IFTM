public class Funcionario {
    private String matricula;
    private String nome;
    private String senha;

    public Funcionario(String matricula, String nome, String senha) {
        this.matricula = matricula;
        this.nome = nome;
        this.senha = senha;
    }

    public boolean autenticar(String senhaInformada) {
        return this.senha != null && this.senha.equals(senhaInformada);
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }
}