public class Conta {
    private int numero;
    private Cliente correntista;
    private float saldo;

    public Conta() {
        numero = 0;
        correntista = new Cliente();
    }

    public Conta(int numero, Cliente correntista, float saldo) {
        this.numero = numero;
        this.correntista = correntista;
        this.saldo = saldo;
    }

    public void depositar(float quantia) {
        saldo += quantia;
    }

    public void depositar(float quantia, Especial esp) {
        if (saldo >= 0) {
            saldo += quantia - (quantia * 0.0005f);
        } else {
            saldo += quantia;
        }
    }

    public boolean sacar(float quantia) throws Exception {
        if (saldo < quantia + (quantia * 0.005f)) {
            throw new Restricao(quantia, saldo);
        }
        saldo -= quantia + (quantia * 0.005f);
        return true;
    }

    public boolean sacar(float quantia, Especial esp) throws Exception {
        if ((esp.getLimite() + saldo) < quantia + (quantia * esp.defineTaxacao(saldo))) {
            throw new Restricao(quantia, saldo);
        }
        saldo -= quantia + (quantia * esp.defineTaxacao(saldo));
        return true;
    }

    public boolean movimentar(float quantia, int op) {
        switch (op) {
            case Movimento.SACAR:
                try {
                    sacar(quantia);
                } catch (Exception e) {
                    System.err.println(e.toString());
                    return false;
                }
                break;
            case Movimento.DEPOSITAR:
                depositar(quantia);
                break;

        }
        return true;
    }

    public boolean movimentar(float quantia, int op, Especial esp) {
        switch (op) {
            case Movimento.SACAR:
                try {
                    sacar(quantia, esp);
                } catch (Exception e) {
                    System.err.println(e.toString());
                    return false;
                }
                break;
            case Movimento.DEPOSITAR:
                depositar(quantia, esp);
                break;
        }
        return true;
    }

    public float getSaldo() {
        return saldo;
    }
}
