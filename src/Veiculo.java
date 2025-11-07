import java.io.Serializable;

public class Veiculo implements Serializable {
    private int id;
    private String modelo;
    private double consumoKmPorLitro;
    private double velocidadeMedia;

    public Veiculo(int id, String modelo, double consumoKmPorLitro, double velocidadeMedia) {
        this.id = id;
        this.modelo = modelo;
        this.consumoKmPorLitro = consumoKmPorLitro;
        this.velocidadeMedia = velocidadeMedia;
    }

    public int getId() {
        return id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getConsumoKmPorLitro() {
        return consumoKmPorLitro;
    }

    public void setConsumoKmPorLitro(double consumoKmPorLitro) {
        this.consumoKmPorLitro = consumoKmPorLitro;
    }

    public double getVelocidadeMedia() {
        return velocidadeMedia;
    }

    public void setVelocidadeMedia(double velocidadeMedia) {
        this.velocidadeMedia = velocidadeMedia;
    }

    @Override
    public String toString() {
        return "Veículo: " + modelo +
               " | Consumo: " + consumoKmPorLitro + " km/L" +
               " | Velocidade Média: " + velocidadeMedia + " km/h";
    }
}
