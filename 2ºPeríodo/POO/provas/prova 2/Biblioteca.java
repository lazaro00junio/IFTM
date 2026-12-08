import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private static final int PRAZO_DOMICILIAR_PADRAO = 7;

    private List<Funcionario> funcionarios;
    private List<Aluno> alunos;
    private List<Livro> acervo;
    private List<Emprestimo> emprestimos;

    public Biblioteca() {
        this.funcionarios = new ArrayList<>();
        this.alunos = new ArrayList<>();
        this.acervo = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
        inicializarDados();
    }

    private void inicializarDados() {
        funcionarios.add(new Funcionario("F01", "Bibliotecária Maria", "1234"));

        alunos.add(new Aluno("A01", "Lucas Silva", "3º Ano A"));
        alunos.add(new Aluno("A02", "Mariana Costa", "2º Ano B"));
        alunos.add(new Aluno("A03", "Pedro Souza", "1º Ano C"));

        acervo.add(new Livro("101", "Dom Casmurro", "Machado de Assis", 1899, 2));
        acervo.add(new Livro("102", "O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943, 2));
        acervo.add(new Livro("103", "Clean Code", "Robert C. Martin", 2008, 1));
        acervo.add(new Livro("104", "1984", "George Orwell", 4));
        acervo.add(new Livro("105", "A Revolução dos Bichos", "George Orwell", 2));
    }

    public Funcionario autenticarFuncionario(String matricula, String senha) {
        for (Funcionario f : funcionarios) {
            if (f.getMatricula().equalsIgnoreCase(matricula) && f.autenticar(senha)) {
                return f;
            }
        }
        return null;
    }

    public Aluno autenticarAluno(String matricula) {
        for (Aluno a : alunos) {
            if (a.getMatricula().equalsIgnoreCase(matricula)) {
                return a;
            }
        }
        return null;
    }

    public void cadastrarLivro(Livro livro) throws BibliotecaException {
        if (livro == null || !BibliotecaUtil.validarTexto(livro.getIsbn())
                || !BibliotecaUtil.validarTexto(livro.getTitulo())
                || !BibliotecaUtil.validarTexto(livro.getAutor())) {
            throw new BibliotecaException("Dados inválidos para cadastro de livro.");
        }
        if (buscarLivroPorISBN(livro.getIsbn()) != null) {
            throw new BibliotecaException("Já existe um livro cadastrado com o ISBN: " + livro.getIsbn());
        }
        if (livro.getQuantidadeDisponivel() < 0) {
            throw new BibliotecaException("A quantidade disponível não pode ser negativa.");
        }
        acervo.add(livro);
    }

    public Livro buscarLivroPorISBN(String isbn) {
        for (Livro livro : acervo) {
            if (livro.getIsbn().equalsIgnoreCase(isbn)) {
                return livro;
            }
        }
        return null;
    }

    public List<Livro> buscarLivros(String termo) {
        List<Livro> encontrados = new ArrayList<>();
        String busca = termo.toLowerCase();
        for (Livro livro : acervo) {
            if (livro.getTitulo().toLowerCase().contains(busca)
                    || livro.getAutor().toLowerCase().contains(busca)) {
                encontrados.add(livro);
            }
        }
        return encontrados;
    }

    public boolean alunoPossuiPendencias(Aluno aluno) {
        for (Emprestimo e : emprestimos) {
            if (e.getAluno().equals(aluno) && (e.isAtrasado() || e.temMultaPendente())) {
                return true;
            }
        }
        return false;
    }

    public Emprestimo realizarEmprestimo(String matriculaAluno, String isbn, boolean usoLocal)
            throws BibliotecaException {
        int prazo = usoLocal ? 0 : PRAZO_DOMICILIAR_PADRAO;
        return realizarEmprestimo(matriculaAluno, isbn, usoLocal, prazo);
    }

    public Emprestimo realizarEmprestimo(String matriculaAluno, String isbn, boolean usoLocal, int diasPrazo)
            throws BibliotecaException {
        Aluno aluno = autenticarAluno(matriculaAluno);
        if (aluno == null) {
            throw new BibliotecaException("Aluno não encontrado com a matrícula: " + matriculaAluno);
        }
        if (alunoPossuiPendencias(aluno)) {
            throw new BibliotecaException("Empréstimo bloqueado: o aluno possui livros atrasados ou multas pendentes.");
        }
        Livro livro = buscarLivroPorISBN(isbn);
        if (livro == null) {
            throw new BibliotecaException("Livro não encontrado com o ISBN: " + isbn);
        }

        livro.emprestarExemplar();
        Emprestimo emprestimo = new Emprestimo(aluno, livro, usoLocal, diasPrazo);
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    public Emprestimo devolverLivro(int idEmprestimo) throws BibliotecaException {
        return devolverLivro(idEmprestimo, LocalDate.now());
    }

    public Emprestimo devolverLivro(int idEmprestimo, LocalDate dataDevolucao) throws BibliotecaException {
        for (Emprestimo e : emprestimos) {
            if (e.getId() == idEmprestimo) {
                e.registrarDevolucao(dataDevolucao);
                return e;
            }
        }
        throw new BibliotecaException("Empréstimo não encontrado com ID: " + idEmprestimo);
    }

    public void pagarMultasAluno(Aluno aluno) {
        for (Emprestimo e : emprestimos) {
            if (e.getAluno().equals(aluno) && e.temMultaPendente()) {
                e.getMulta().pagar();
            }
        }
    }

    public List<Aluno> gerarRelatorioDevedores() {
        List<Aluno> devedores = new ArrayList<>();
        for (Aluno aluno : alunos) {
            if (alunoPossuiPendencias(aluno)) {
                devedores.add(aluno);
            }
        }
        return devedores;
    }

    public List<Aluno> gerarRelatorioUsuariosNoMes() {
        List<Aluno> usuarios = new ArrayList<>();
        LocalDate hoje = LocalDate.now();
        for (Emprestimo e : emprestimos) {
            boolean mesmoMesEAno = e.getDataRetirada().getMonth() == hoje.getMonth()
                    && e.getDataRetirada().getYear() == hoje.getYear();
            if (mesmoMesEAno && !usuarios.contains(e.getAluno())) {
                usuarios.add(e.getAluno());
            }
        }
        return usuarios;
    }

    public List<Livro> getAcervo() {
        return acervo;
    }

    public int contarExemplaresEmprestados(Livro livro) {
        int count = 0;
        for (Emprestimo e : emprestimos) {
            if (e.isAtivo() && e.getLivro().equals(livro)) {
                count++;
            }
        }
        return count;
    }

    public List<Emprestimo> listarEmprestimosPorAluno(Aluno aluno) {
        List<Emprestimo> lista = new ArrayList<>();
        for (Emprestimo e : emprestimos) {
            if (e.getAluno().equals(aluno)) {
                lista.add(e);
            }
        }
        return lista;
    }

    public List<Emprestimo> listarEmprestimosAtivos() {
        List<Emprestimo> ativos = new ArrayList<>();
        for (Emprestimo e : emprestimos) {
            if (e.isAtivo()) {
                ativos.add(e);
            }
        }
        return ativos;
    }
}