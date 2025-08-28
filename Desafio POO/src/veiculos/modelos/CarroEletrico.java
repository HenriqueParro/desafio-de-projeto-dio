package veiculos.modelos;

import veiculos.interfaces.Eletrico;

public class CarroEletrico extends Carro implements Eletrico {
    private int nivelBateria;

    public CarroEletrico(String modelo, int ano, int nivelBateria) {
        super(modelo, ano);
        this.nivelBateria = nivelBateria;
    }

    @Override
    public void carregarBateria() {
        nivelBateria = 100;
        System.out.println(getModelo() + " carregou a bateria para 100%.");
    }

    @Override
    public void acelerar() {
        if (nivelBateria > 0) {
            setVelocidade(getVelocidade() + 12);
            nivelBateria -= 5;
            System.out.println(getModelo() + " acelerou eletricamente. Velocidade: " + getVelocidade() + " km/h. Bateria: " + nivelBateria + "%");
        } else {
            System.out.println(getModelo() + " não pode acelerar: bateria esgotada!");
        }
    }
}
