 Sistema de Cálculo de Perfil de Risco de Investimentos – Questão 2

Este projeto implementa um módulo de análise de perfil de risco de clientes investidores, permitindo trocar dinamicamente o modelo de cálculo utilizado (agressivo, moderado, conservador) em tempo de execução, sem alterar o fluxo principal da análise.

 Padrão de Projeto Utilizado

Foi utilizado o padrão Strategy.

- A interface `PerfilRiscoStrategy` define o contrato comum para qualquer algoritmo de cálculo de risco.
- As classes concretas:
  - `CalculoRiscoAgressivo`
  - `CalculoRiscoModerado`
  - `CalculoRiscoConservador`  
  implementam estratégias diferentes, com fórmulas e pesos distintos.
- A classe `AvaliadorRiscoInvestimento` funciona como Context, mantendo uma referência para uma `PerfilRiscoStrategy` e expondo o método `analisar(...)`, que representa o fluxo principal de análise.
- A estratégia pode ser trocada em tempo de execução através do método:
  - `definirEstrategia(PerfilRiscoStrategy novaEstrategia)`

Dessa forma:

- O fluxo principal (`AvaliadorRiscoInvestimento.analisar(...)`) não precisa ser alterado quando novos modelos de cálculo são criados.
- Para adicionar um novo modelo, basta criar uma nova classe que implemente `PerfilRiscoStrategy`.

---

Etrutura de Arquivos

Todos os arquivos `.java` da questão 2 estão na mesma pasta do projeto:

- `PerfilRiscoStrategy.java`  
  Interface (Strategy) que define o método:
  - `String calcularPerfil(ClienteInvestidor cliente);`

- `ClienteInvestidor.java`  
  Representa o cliente da plataforma de investimentos, com atributos como:
  - `nome`
  - `idade`
  - `rendaMensal`
  - `patrimonio`
  - `anosExperiencia`
  - `aceitaRiscoAlto` (booleano)

- `CalculoRiscoAgressivo.java`  
  Implementa `PerfilRiscoStrategy` com uma lógica mais agressiva, dando maior peso a:
  - renda,
  - patrimônio,
  - aceitação de risco,
  - experiência,
  - e favorecendo clientes mais jovens.

- `CalculoRiscoModerado.java`  
  Implementa `PerfilRiscoStrategy` com uma lógica intermediária, balanceando risco e segurança, com pesos equilibrados entre renda, patrimônio, idade e experiência.

- `CalculoRiscoConservador.java`  
  Implementa `PerfilRiscoStrategy` com foco em preservação de patrimônio e maior influência da idade, priorizando perfis mais conservadores.

- `AvaliadorRiscoInvestimento.java`  
  Classe Context, responsável pelo fluxo principal de análise:
  - mantém um atributo `PerfilRiscoStrategy estrategia`;
  - permite trocar a estratégia via `definirEstrategia(...)`;
  - método `analisar(ClienteInvestidor cliente)`:
    - imprime início da análise;
    - delega o cálculo para `estrategia.calcularPerfil(cliente)`;
    - exibe o resultado final do perfil de risco.

- `MainAnaliseRisco.java`  
  Classe com o método `public static void main(String[] args)` que demonstra:
  - criação de dois clientes (`ClienteInvestidor`);
  - análise de um cliente com modelo moderado;
  - troca dinâmica para modelo agressivo em tempo de execução;
  - uso do modelo conservador para outro cliente.

