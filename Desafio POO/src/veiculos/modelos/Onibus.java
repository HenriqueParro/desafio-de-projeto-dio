package veiculos.modelos;

public class Onibus extends Veiculo {
    public Onibus(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public void acelerar() {
        setVelocidade(getVelocidade() + 7);
        System.out.println(getModelo() + " acelerou como um ônibus. Velocidade: " + getVelocidade() + " km/h");
    }
}
