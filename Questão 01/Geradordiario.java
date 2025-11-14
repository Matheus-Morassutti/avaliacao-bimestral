
public class Geradordiario extends Gerador {

    @Override
    protected Relatorio criarRelatorio() {
        return new RelatorioDiario();
    }
}
