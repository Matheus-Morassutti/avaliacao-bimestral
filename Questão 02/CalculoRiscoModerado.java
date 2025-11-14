public class CalculoRiscoModerado implements PerfilRiscoStrategy {

    @Override
    public String calcularPerfil(ClienteInvestidor cliente) {
        System.out.println("[Modelo Moderado] Calculando perfil para: " + cliente.getNome());

        double score = 0.0;

       
        score += cliente.getRendaMensal() / 1000.0 * 1.2;
        score += cliente.getPatrimonio() / 10000.0 * 1.0;

       
        
        score += (50 - cliente.getIdade()) * 0.2;

        
        
        score += cliente.getAnosExperiencia() * 1.0;

        if (cliente.isAceitaRiscoAlto()) {
            score += 5.0;
        }

        System.out.println("[Modelo Moderado] Score calculado: " + score);

        if (score > 45) {
            return "Perfil AGRESSIVO";
        } else if (score > 25) {
            return "Perfil MODERADO";
        } else {
            return "Perfil CONSERVADOR";
        }
    }
}
