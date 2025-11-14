public class CalculoRiscoAgressivo implements PerfilRiscoStrategy {

    @Override
    public String calcularPerfil(ClienteInvestidor cliente) {
        System.out.println("[Modelo Agressivo] Calculando perfil para: " + cliente.getNome());

        double score = 0.0;

       
        score += cliente.getRendaMensal() / 1000.0 * 2.0;
        score += cliente.getPatrimonio() / 10000.0 * 2.5;

      
        score += (60 - cliente.getIdade()) * 0.3;

        
        score += cliente.getAnosExperiencia() * 1.5;

        if (cliente.isAceitaRiscoAlto()) {
            score += 10.0;
        }

        System.out.println("[Modelo Agressivo] Score calculado: " + score);

        if (score > 60) {
            return "Perfil AGRESSIVO";
        } else if (score > 35) {
            return "Perfil MODERADO";
        } else {
            return "Perfil CONSERVADOR";
        }
    }
}
