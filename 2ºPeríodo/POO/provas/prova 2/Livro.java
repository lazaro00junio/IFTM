public class Livro {
    private String isbn;
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private int quantidadeDisponivel;

    public Livro(String isbn, String titulo, String autor, int anoPublicacao, int quantidadeDisponivel) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public Livro(String isbn, String titulo, String autor, int quantidadeDisponivel) {
        this(isbn, titulo, autor, 0, quantidadeDisponivel);
    }

    public void emprestarExemplar() throws BibliotecaException {
        if (quantidadeDisponivel <= 0) {
            throw new BibliotecaException("Não há exemplares disponíveis para o livro: " + titulo);
        }
        quantidadeDisponivel--;
    }

    public void devolverExemplar() {
        quantidadeDisponivel++;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    @Override
    public String toString() {
        String ano = (anoPublicacao > 0) ? String.valueOf(anoPublicacao) : "S/D";
        return "[" + isbn + "] " + titulo + " - " + autor + " (" + ano + ") | Disp: " + quantidadeDisponivel;
    }
}