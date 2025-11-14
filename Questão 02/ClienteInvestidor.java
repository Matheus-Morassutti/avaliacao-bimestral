public class ClienteInvestidor {

    private String nome;
    private int idade;
    private double rendaMensal;
    private double patrimonio;
    private int anosExperiencia;
    private boolean aceitaRiscoAlto;

    public ClienteInvestidor(String nome,
                             int idade,
                             double rendaMensal,
                             double patrimonio,
                             int anosExperiencia,
                             boolean aceitaRiscoAlto) {

        this.nome = nome;
        this.idade = idade;
        this.rendaMensal = rendaMensal;
        this.patrimonio = patrimonio;
        this.anosExperiencia = anosExperiencia;
        this.aceitaRiscoAlto = aceitaRiscoAlto;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getRendaMensal() {
        return rendaMensal;
    }

    public double getPatrimonio() {
        return patrimonio;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public boolean isAceitaRiscoAlto() {
        return aceitaRiscoAlto;
    }
}
