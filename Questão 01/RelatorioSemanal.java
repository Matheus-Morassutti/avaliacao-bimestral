public class RelatorioSemanal implements Relatorio {

    @Override
    public void prepararDados() {
        System.out.println("[Relatório Semanal] Preparando dados da semana corrente...");
        System.out.println("[Relatório Semanal] Consolidando pedidos entregues por dia...");
        System.out.println("[Relatório Semanal] Calculando taxa de devoluções e ocorrências semanais...");
    }

    @Override
    public void gerarFormato() {
        System.out.println("[Relatório Semanal] Priorizando métricas de produtividade e custo por rota...");
        System.out.println("[Relatório Semanal] Gerando relatório em formato PDF detalhado com gráficos...");
    }

    @Override
    public void entregar() {
        System.out.println("[Relatório Semanal] Disponibilizando relatório semanal no painel da diretoria.\n");
    }
}
