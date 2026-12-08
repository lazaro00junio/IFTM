import java.time.LocalDate;

public class Emprestimo {
    private static int totalEmprestimos = 0;

    private int id;
    private Aluno aluno;
    private Livro livro;
    private LocalDate dataRetirada;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;
    private boolean usoLocal;
    private Multa multa;

    public Emprestimo(Aluno aluno, Livro livro, boolean usoLocal, int diasPrazo) {
        this.id = ++totalEmprestimos;
        this.aluno = aluno;
        this.livro = livro;
        this.usoLocal = usoLocal;
        this.dataRetirada = LocalDate.now();
        this.dataPrevistaDevolucao = usoLocal ? this.dataRetirada : this.dataRetirada.plusDays(diasPrazo);
        this.dataDevolucao = null;
        this.multa = null;
    }

    public void registrarDevolucao(LocalDate dataDevolucao) throws BibliotecaException {
        if (!isAtivo()) {
            throw new BibliotecaException("Este empréstimo já foi devolvido.");
        }
        this.dataDevolucao = (dataDevolucao != null) ? dataDevolucao : LocalDate.now();
        this.livro.devolverExemplar();

        if (!usoLocal) {
            long diasAtraso = BibliotecaUtil.calcularDiasAtraso(dataPrevistaDevolucao, this.dataDevolucao);
            if (diasAtraso > 0) {
                this.multa = new Multa(diasAtraso);
            }
        }
    }

    public boolean isAtivo() {
        return dataDevolucao == null;
    }

    public boolean isAtrasado() {
        if (!isAtivo() || usoLocal) {
            return false;
        }
        return LocalDate.now().isAfter(dataPrevistaDevolucao);
    }

    public boolean temMultaPendente() {
        return multa != null && !multa.isPaga();
    }

    public int getId() {
        return id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Livro getLivro() {
        return livro;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public boolean isUsoLocal() {
        return usoLocal;
    }

    public Multa getMulta() {
        return multa;
    }

    public static int getTotalEmprestimos() {
        return totalEmprestimos;
    }
}