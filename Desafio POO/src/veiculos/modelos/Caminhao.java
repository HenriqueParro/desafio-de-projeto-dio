package veiculos.modelos;

public class Caminhao extends Veiculo {
    public Caminhao(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public void acelerar() {
        setVelocidade(getVelocidade() + 5);
        System.out.println(getModelo() + " acelerou como um caminhão pesado. Velocidade: " + getVelocidade() + " km/h");
    }
}
