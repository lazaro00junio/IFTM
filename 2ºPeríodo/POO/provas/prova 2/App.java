import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class App {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Biblioteca biblioteca = new Biblioteca();

    public static void main(String[] args) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== SISTEMA DE BIBLIOTECA ESCOLAR ===");
            System.out.println("1. Modo Biblioteca (Funcionário)");
            System.out.println("2. Modo Aluno");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            switch (opcao) {
                case 1:
                    acessoBiblioteca();
                    break;
                case 2:
                    acessoAluno();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    public static void acessoBiblioteca() {
        System.out.print("\nMatrícula do Funcionário: ");
        String matricula = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        Funcionario funcionario = biblioteca.autenticarFuncionario(matricula, senha);
        if (funcionario == null) {
            System.out.println("Acesso negado. Credenciais inválidas.");
            return;
        }

        System.out.println("Bem-vindo(a), " + funcionario.getNome() + "!");
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- MODO BIBLIOTECA ---");
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Realizar Empréstimo");
            System.out.println("3. Registrar Devolução");
            System.out.println("4. Relatório de Livros");
            System.out.println("5. Relatório de Alunos Devedores");
            System.out.println("6. Relatório de Usuários no Mês");
            System.out.println("0. Voltar");
            System.out.print("Opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1:
                        cadastrarLivroUI();
                        break;
                    case 2:
                        realizarEmprestimoUI();
                        break;
                    case 3:
                        registrarDevolucaoUI();
                        break;
                    case 4:
                        exibirRelatorioLivros();
                        break;
                    case 5:
                        exibirRelatorioDevedores();
                        break;
                    case 6:
                        exibirRelatorioUsuariosMes();
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            } catch (BibliotecaException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    public static void acessoAluno() {
        System.out.print("\nMatrícula do Aluno: ");
        String matricula = scanner.nextLine();

        Aluno aluno = biblioteca.autenticarAluno(matricula);
        if (aluno == null) {
            System.out.println("Acesso negado. Aluno não encontrado.");
            return;
        }

        System.out.println("Bem-vindo(a), " + aluno.getNome() + "!");
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- MODO ALUNO ---");
            System.out.println("1. Consultar Acervo (Título ou Autor)");
            System.out.println("2. Meus Empréstimos e Multas");
            System.out.println("3. Pagar Multas Pendentes");
            System.out.println("0. Voltar");
            System.out.print("Opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1:
                        System.out.print("Digite título ou autor: ");
                        String termo = scanner.nextLine();
                        List<Livro> livros = biblioteca.buscarLivros(termo);
                        if (livros.isEmpty()) {
                            System.out.println("Nenhum livro encontrado.");
                        } else {
                            for (Livro l : livros) {
                                System.out.println(l);
                            }
                        }
                        break;
                    case 2:
                        exibirEmprestimosAluno(aluno);
                        break;
                    case 3:
                        if (!biblioteca.alunoPossuiPendencias(aluno)) {
                            System.out.println("Você não possui multas pendentes.");
                        } else {
                            biblioteca.pagarMultasAluno(aluno);
                            System.out.println("Multas quitadas com sucesso! Cadastro liberado (caso não haja atrasos em aberto).");
                        }
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    private static void cadastrarLivroUI() throws BibliotecaException {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        System.out.print("Ano de Publicação (0 se desconhecido): ");
        int ano = Integer.parseInt(scanner.nextLine());
        System.out.print("Quantidade Disponível: ");
        int qtd = Integer.parseInt(scanner.nextLine());

        Livro livro = (ano > 0)
                ? new Livro(isbn, titulo, autor, ano, qtd)
                : new Livro(isbn, titulo, autor, qtd);
        biblioteca.cadastrarLivro(livro);
        System.out.println("Livro cadastrado com sucesso!");
    }

    private static void realizarEmprestimoUI() throws BibliotecaException {
        System.out.print("Matrícula do Aluno: ");
        String mat = scanner.nextLine();
        System.out.print("ISBN do Livro: ");
        String isbn = scanner.nextLine();
        System.out.print("Tipo (1 - Uso Local | 2 - Domiciliar): ");
        int tipo = Integer.parseInt(scanner.nextLine());
        boolean usoLocal = (tipo == 1);

        Emprestimo emp = biblioteca.realizarEmprestimo(mat, isbn, usoLocal);
        System.out.println("Empréstimo #" + emp.getId() + " realizado! Devolução prevista: "
                + BibliotecaUtil.formatarData(emp.getDataPrevistaDevolucao()));
    }

    private static void registrarDevolucaoUI() throws BibliotecaException {
        List<Emprestimo> ativos = biblioteca.listarEmprestimosAtivos();
        if (ativos.isEmpty()) {
            System.out.println("Não há empréstimos ativos no momento.");
            return;
        }
        System.out.println("Empréstimos ativos:");
        for (Emprestimo e : ativos) {
            System.out.println("ID #" + e.getId() + " | " + e.getAluno().getNome()
                    + " | " + e.getLivro().getTitulo()
                    + " | Prev: " + BibliotecaUtil.formatarData(e.getDataPrevistaDevolucao()));
        }
        System.out.print("ID do Empréstimo para devolução: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Simular dias extras para teste de atraso (0 para data de hoje): ");
        int diasExtras = Integer.parseInt(scanner.nextLine());
        LocalDate dataDevolucao = LocalDate.now().plusDays(Math.max(0, diasExtras));

        Emprestimo devolvido = biblioteca.devolverLivro(id, dataDevolucao);
        System.out.println("Devolução registrada em " + BibliotecaUtil.formatarData(devolvido.getDataDevolucao()) + ".");
        if (devolvido.temMultaPendente()) {
            System.out.printf("Atenção: Multa gerada no valor de R$ %.2f%n", devolvido.getMulta().getValor());
        }
    }

    private static void exibirRelatorioLivros() {
        System.out.println("\nRELATÓRIO DE LIVROS (Total Empréstimos Históricos: " + Emprestimo.getTotalEmprestimos() + ")");
        for (Livro l : biblioteca.getAcervo()) {
            int emp = biblioteca.contarExemplaresEmprestados(l);
            System.out.println(l + " | Emp: " + emp);
        }
    }

    private static void exibirRelatorioDevedores() {
        System.out.println("\nALUNOS DEVEDORES / COM MULTA");
        List<Aluno> devedores = biblioteca.gerarRelatorioDevedores();
        if (devedores.isEmpty()) {
            System.out.println("Nenhum aluno devedor.");
        } else {
            for (Aluno a : devedores) {
                System.out.println(a);
            }
        }
    }

    private static void exibirRelatorioUsuariosMes() {
        System.out.println("\nUSUÁRIOS NO MÊS CORRENTE");
        List<Aluno> usuarios = biblioteca.gerarRelatorioUsuariosNoMes();
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário registrou empréstimos neste mês.");
        } else {
            for (Aluno a : usuarios) {
                System.out.println(a);
            }
        }
    }

    private static void exibirEmprestimosAluno(Aluno aluno) {
        List<Emprestimo> lista = biblioteca.listarEmprestimosPorAluno(aluno);
        if (lista.isEmpty()) {
            System.out.println("Você não possui histórico de empréstimos.");
            return;
        }
        for (Emprestimo e : lista) {
            String tipo = e.isUsoLocal() ? "Local" : "Domiciliar";
            String status = e.isAtivo() ? "Em posse" : "Devolvido em " + BibliotecaUtil.formatarData(e.getDataDevolucao());
            String infoMulta = "";
            if (e.getMulta() != null) {
                infoMulta = String.format(" | Multa: R$ %.2f (%s)",
                        e.getMulta().getValor(), e.getMulta().isPaga() ? "Paga" : "Pendente");
            }
            System.out.println("ID #" + e.getId() + " [" + tipo + "] " + e.getLivro().getTitulo()
                    + " | Prev: " + BibliotecaUtil.formatarData(e.getDataPrevistaDevolucao())
                    + " | " + status + infoMulta);
        }
    }
}