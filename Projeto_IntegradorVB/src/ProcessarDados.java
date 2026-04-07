public class ProcessarDados {

    private DadosSensor dados;

    public ProcessarDados(DadosSensor dados) {
        this.dados = dados;
    }

    public void gerarAlertas() {
        final String RESET = "\u001B[0m";
        final String VERMELHO = "\u001B[31m";
        final String AZUL = "\u001B[34m";

        if (dados.getTemperatura() < 0) {
            System.out.println(AZUL + "Alerta: Temperatura muito baixa!" + RESET);
        } else if (dados.getTemperatura() > 35) {
            System.out.println(VERMELHO + "Alerta: Temperatura muito alta!" + RESET);
        }

        if (dados.getUmidade() < 20) {
            System.out.println(AZUL + "Alerta: Umidade muito baixa!" + RESET);
        } else if (dados.getUmidade() > 70) {
            System.out.println(VERMELHO + "Alerta: Umidade muito alta!" + RESET);
        }

        if (dados.getLuminosidade() < 200) {
            System.out.println(AZUL + "Alerta: Luminosidade muito baixa!" + RESET);
        } else if (dados.getLuminosidade() > 800) {
            System.out.println(VERMELHO + "Alerta: Luminosidade muito alta!" + RESET);
        }
    }
}