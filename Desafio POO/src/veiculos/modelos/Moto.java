package veiculos.modelos;

public class Moto extends Veiculo {
    public Moto(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public void acelerar() {
        setVelocidade(getVelocidade() + 15);
        System.out.println(getModelo() + " acelerou como uma moto. Velocidade: " + getVelocidade() + " km/h");
    }
}
