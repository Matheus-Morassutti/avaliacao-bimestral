
public class Geradorsemanal extends Gerador {

    @Override
    protected Relatorio criarRelatorio() {
        return new RelatorioSemanal();
    }
}
