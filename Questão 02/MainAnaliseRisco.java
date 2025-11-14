public class MainAnaliseRisco {

    public static void main(String[] args) {


        ClienteInvestidor cliente1 = new ClienteInvestidor(
                "João", 30, 7000.0, 50000.0, 3, true);

        ClienteInvestidor cliente2 = new ClienteInvestidor(
                "Maria", 55, 8000.0, 200000.0, 10, false);


        AvaliadorRiscoInvestimento avaliador =
                new AvaliadorRiscoInvestimento(new CalculoRiscoModerado());

      avaliador.analisar(cliente1);


        avaliador.definirEstrategia(new CalculoRiscoAgressivo());
        avaliador.analisar(cliente1);

        avaliador.definirEstrategia(new CalculoRiscoConservador());
        avaliador.analisar(cliente2);
    }
}
