public class Main {
    public static void main(String[] args) {
        // Cria o simulador
        SimuladorSensor simulador = new SimuladorSensor();

        // Gera dados uma única vez
        DadosSensor dados = simulador.gerarDados();

        // Exibe os dados de forma mais legível, cada um em uma linha
        System.out.println("=== Dados do Sensor ===");
        System.out.printf("Temperatura: %.1f °C%n", dados.getTemperatura());
        System.out.printf("Umidade: %.1f %% %n", dados.getUmidade());
        System.out.printf("Luminosidade: %d%n", dados.getLuminosidade());
        System.out.println("======================");

        // Cria objeto ProcessarDados para gerar alertas
        ProcessarDados processador = new ProcessarDados(dados);
        processador.gerarAlertas();
    }
}