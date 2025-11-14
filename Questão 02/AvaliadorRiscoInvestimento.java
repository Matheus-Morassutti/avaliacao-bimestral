public class AvaliadorRiscoInvestimento {

    private PerfilRiscoStrategy estrategia;

    public AvaliadorRiscoInvestimento(PerfilRiscoStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public void definirEstrategia(PerfilRiscoStrategy novaEstrategia) {
        this.estrategia = novaEstrategia;
    }

    public void analisar(ClienteInvestidor cliente) {
        System.out.println("=== Iniciando análise de risco para " + cliente.getNome() + " ===");
        String perfil = estrategia.calcularPerfil(cliente);
        System.out.println("Resultado final do perfil de risco: " + perfil);
        System.out.println();
    }
}
