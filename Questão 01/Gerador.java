
public abstract class Gerador {


    protected abstract Relatorio criarRelatorio();


    public void gerar() {
        Relatorio relatorio = criarRelatorio();

        relatorio.prepararDados();
        relatorio.gerarFormato();
        relatorio.entregar();
    }
}

