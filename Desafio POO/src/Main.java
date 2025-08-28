import veiculos.frota.Frota;
import veiculos.modelos.*;
import veiculos.interfaces.Eletrico;

public class Main {
    public static void main(String[] args) {
        Frota frota = new Frota();

        Veiculo carro = new Carro("Civic", 2020);
        Veiculo moto = new Moto("Hornet", 2019);
        Veiculo caminhao = new Caminhao("Scania", 2015);
        Veiculo onibus = new Onibus("Mercedes", 2018);
        CarroEletrico tesla = new CarroEletrico("Tesla Model 3", 2023, 50);

        frota.adicionarVeiculo(carro);
        frota.adicionarVeiculo(moto);
        frota.adicionarVeiculo(caminhao);
        frota.adicionarVeiculo(onibus);
        frota.adicionarVeiculo(tesla);

        frota.listarVeiculos();
        frota.testarFrota();

        System.out.println("\n--- Testando funcionalidade especial ---");
        tesla.carregarBateria();
        tesla.acelerar();
    }
}
