package veiculos.frota;

import java.util.ArrayList;
import java.util.List;
import veiculos.modelos.Veiculo;

public class Frota {
    private List<Veiculo> veiculos = new ArrayList<>();

    public void adicionarVeiculo(Veiculo v) {
        veiculos.add(v);
    }

    public void listarVeiculos() {
        System.out.println("\n--- Frota Atual ---");
        for (Veiculo v : veiculos) {
            System.out.println(v);
        }
    }

    public void testarFrota() {
        System.out.println("\n--- Testando Frota ---");
        for (Veiculo v : veiculos) {
            v.acelerar();
            v.acelerar();
            v.frear();
        }
    }
}
