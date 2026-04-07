import java.util.Random;

public class SimuladorSensor {

    private Random random;

    // Construtor
    public SimuladorSensor() {
        random = new Random();
    }

    // Metodo que gera novos dados do sensor
    public DadosSensor gerarDados() {
        // Simulando temperatura entre -20°C e 50°C
        double temperatura = -20 + random.nextDouble() * 70;

        // Simulando umidade entre 10% e 90%
        double umidade = 10 + random.nextDouble() * 90;

        // Simulando luminosidade entre 0 e 1023
        int luminosidade = random.nextInt(1024);

        // Retorna um novo objeto DadosDoSensor
        return new DadosSensor(temperatura, umidade, luminosidade);
    }
}