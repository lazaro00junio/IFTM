public class Movimento {
    public static final int SACAR = 0;
    public static final int DEPOSITAR = 1;
    private String data;
    private Conta conta;
    private String historico;
    private float valor;
    private int operacao;
    private float saldoAnterior;

    public Movimento(String data, Conta conta, String historico, float valor, int operacao) {
        this.data = data;
        this.conta = conta;
        this.historico = historico;
        this.valor = valor;
        this.operacao = operacao;
    }

    public boolean movimentar() {
        saldoAnterior = conta.getSaldo();
        if (operacao == SACAR) {
            return conta.movimentar(valor, SACAR);
        } else if (operacao == DEPOSITAR) {
            return conta.movimentar(valor, DEPOSITAR);
        }
        return false;
    }

    public boolean movimentar(Especial esp) {
        saldoAnterior = conta.getSaldo();
        if (operacao == SACAR) {
            return conta.movimentar(valor, SACAR, esp);
        } else if (operacao == DEPOSITAR) {
            return conta.movimentar(valor, DEPOSITAR, esp);
        }
        return false;
    }
}