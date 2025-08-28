package veiculos.modelos;

public abstract class Veiculo {
    private String modelo;
    private int ano;
    private int velocidade;

    public Veiculo(String modelo, int ano) {
        this.modelo = modelo;
        this.ano = ano;
        this.velocidade = 0;
    }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    public int getVelocidade() { return velocidade; }
    protected void setVelocidade(int velocidade) { this.velocidade = velocidade; }

    public void frear() {
        if (velocidade > 0) {
            velocidade -= 5;
        }
        System.out.println(modelo + " freou. Velocidade atual: " + velocidade + " km/h");
    }

    public abstract void acelerar();

    @Override
    public String toString() {
        return modelo + " (" + ano + ")";
    }
}
