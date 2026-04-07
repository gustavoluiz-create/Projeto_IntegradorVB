public class DadosSensor {
    private double temperatura;
    private double umidade;
    private int luminosidade;

    // Construtor
    public DadosSensor(double temperatura, double umidade, int luminosidade) {
        this.temperatura = temperatura;
        this.umidade = umidade;
        this.luminosidade = luminosidade;
    }

    // Getters
    public double getTemperatura() {
        return temperatura;
    }

    public double getUmidade() {
        return umidade;
    }

    public int getLuminosidade() {
        return luminosidade;
    }
}