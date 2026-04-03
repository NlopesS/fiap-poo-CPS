package br.com.fiapride.main;
import br.com.fiapride.model.Veiculos;

public class Principal {
    public static void main(String[] args) {

        Veiculos v1 = new Veiculos("Carlos", "ABC-1234");
        System.out.println("Abastecimento do veiculo");
        v1.abastecer(50);
        System.out.println("Dirigindo");
        v1.consumo(20);
        System.out.println(
                "Dono: " + v1.getIndividuo() +
                        "   Placa: " + v1.getPl() +
                        "   Gasolina: " + v1.getGas());
    }
}
