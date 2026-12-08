public class BibliotecaException extends Exception {
    private String mensagem;

    public BibliotecaException(String mensagem) {
        this.mensagem = mensagem;
    }

    @Override
    public String getMessage() {
        return this.mensagem;
    }
}