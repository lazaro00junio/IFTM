
import java.util.ArrayList;

public class Transacao {
    private ArrayList<Movimento> movimentos;

    public Transacao() {
        movimentos = new ArrayList<>();
    }

    public boolean realizarTransacao(String data, Conta conta, String historico, float valor, int operacao) {
        boolean sucesso;
        Movimento mv = new Movimento(data, conta, historico, valor, operacao);
        sucesso = mv.movimentar();
        movimentos.add(mv);
        return sucesso;
    }

    public boolean realizarTransacao(String data, Conta conta,Especial esp, String historico, float valor, int operacao) {
        boolean sucesso;
        Movimento mv = new Movimento(data, conta, historico, valor, operacao);
        sucesso = mv.movimentar(esp);
        movimentos.add(mv);
        return sucesso;
    }

    public void estornarTransacao(){
        movimentos=null;
    }

    public ArrayList<Movimento> getMovimentos() {
        return movimentos;
    }

}
