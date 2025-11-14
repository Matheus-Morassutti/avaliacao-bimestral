public class Main {

    public static void main(String[] args) {

        System.out.println("=== Iniciando geração do Relatório Diário ===");
        Gerador geradorDiario = new Geradordiario();
        geradorDiario.gerar();

        System.out.println("=== Iniciando geração do Relatório Semanal ===");
        Gerador geradorSemanal = new Geradorsemanal();
        geradorSemanal.gerar();
    }
}
