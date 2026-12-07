public class Especial {
    private float limite;
    private int tempo;    

    public Especial(){
        limite=0;
        tempo=0;
    }

    public Especial(float limite, int tempo) {
        this.limite = limite;
        this.tempo = tempo;
    }

    public float defineTaxacao(float saldo){
        if(tempo<12 || (tempo>=12 && tempo <=23 && saldo <=0)){
            return 0.002f;
        } else if((tempo>=12 && tempo <=23 && saldo >0) || (tempo>23 && saldo<=0)){
            return 0.015f;
        } else if(tempo>23 && saldo>0){
            return 0.001f;
        }
        return 0;
    }

    public float getLimite() {
        return limite;
    }

    
}