public class RelatorioDiario implements Relatorio {

    @Override
    public void prepararDados() {
        System.out.println("[Relatório Diário] Preparando dados do dia atual...");
        System.out.println("[Relatório Diário] Buscando pedidos processados hoje...");
        System.out.println("[Relatório Diário] Calculando tempo médio de entrega e atrasos diários...");
    }

    @Override
    public void gerarFormato() {
        System.out.println("[Relatório Diário] Priorizando métricas de SLA diário e filas em aberto...");
        System.out.println("[Relatório Diário] Gerando relatório em formato PDF simplificado...");
    }

    @Override
    public void entregar() {
        System.out.println("[Relatório Diário] Enviando relatório diário por e-mail aos supervisores.\n");
    }
}
