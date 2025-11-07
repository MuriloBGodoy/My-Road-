import java.io.Serializable;
import java.time.LocalDateTime;

public class Viagem implements Serializable {
    private int id;
    private double distanciaKm;
    private double precoGasolina;
    private double pedagio;
    private Veiculo veiculo;
    private LocalDateTime dataCriacao;

    public Viagem(int id, double distanciaKm, double precoGasolina, double pedagio, Veiculo veiculo) {
        this.id = id;
        this.distanciaKm = distanciaKm;
        this.precoGasolina = precoGasolina;
        this.pedagio = pedagio;
        this.veiculo = veiculo;
        this.dataCriacao = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public double calcularCustoCombustivel() {
        double litrosNecessarios = distanciaKm / veiculo.getConsumoKmPorLitro();
        return litrosNecessarios * precoGasolina;
    }

    public double calcularCustoTotal() {
        return calcularCustoCombustivel() + pedagio;
    }

    public double calcularDuracaoHoras() {
        return distanciaKm / veiculo.getVelocidadeMedia();
    }

    @Override
    public String toString() {
        return "Viagem ID: " + id +
                " | Distância: " + distanciaKm + " km" +
                " | Veículo: " + veiculo.getModelo() +
                " | Custo Total: R$ " + String.format("%.2f", calcularCustoTotal()) +
                " | Tempo Estimado: " + String.format("%.2f", calcularDuracaoHoras()) + " h";
    }

    // Métodos get corrigidos
    public Veiculo getVeiculo() {
        return veiculo;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }
}