package br.com.fiapride.model;

public class Veiculos {

    private String individuo;
    private String pl;
    private int gas;

    public Veiculos(String individuo, String pl){
        this.individuo = individuo;
        this.pl = pl;
        this.gas = 0;
    }


    public String getIndividuo() {
        return individuo;
    }
    private void setIndividuo(String individuo){
        this.individuo = individuo;
    }

    public String getPl() {
        return pl;
    }
    private void setPl(String pl) {
        this.pl = pl;
    }
    public int getGas() {
        return gas;
    }
    private void setGas(int gas) {
        this.gas = gas;
    }
    public void abastecer(int v) {
        if (v > 0) {
            this.gas += v;
            System.out.println("Sucesso veiculo abastecido com: " + v + "litros.");
        } else {
            System.out.println("Ërro: Valor invalido.");
        }

    }

    public void consumo(int v) {
        this.gas -= v;
    }
}
