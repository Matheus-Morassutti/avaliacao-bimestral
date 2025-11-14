public class CalculoRiscoConservador implements PerfilRiscoStrategy {

    @Override
    public String calcularPerfil(ClienteInvestidor cliente) {
        System.out.println("[Modelo Conservador] Calculando perfil para: " + cliente.getNome());

        double score = 0.0;

       
        score += cliente.getPatrimonio() / 10000.0 * 1.5;

       
        score += (70 - cliente.getIdade()) * 0.5;

        
        score += cliente.getAnosExperiencia() * 0.5;

       
        if (cliente.isAceitaRiscoAlto()) {
            score += 2.0;
        }

        System.out.println("[Modelo Conservador] Score calculado: " + score);

        if (score > 40) {
            return "Perfil MODERADO";
        } else {
            return "Perfil CONSERVADOR";
        }
    }
}