public class Multa {
    public static final double VALOR_DIARIO = 2.00;

    private double valor;
    private boolean paga;

    public Multa(long diasAtraso) {
        this.valor = diasAtraso * VALOR_DIARIO;
        this.paga = false;
    }

    public void pagar() {
        this.paga = true;
    }

    public boolean isPaga() {
        return paga;
    }

    public double getValor() {
        return valor;
    }
}