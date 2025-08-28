package veiculos.modelos;

public class Carro extends Veiculo {
    public Carro(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public void acelerar() {
        setVelocidade(getVelocidade() + 10);
        System.out.println(getModelo() + " acelerou como um carro. Velocidade: " + getVelocidade() + " km/h");
    }
}
