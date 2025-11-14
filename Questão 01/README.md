Sistema de Relatórios Operacionais – Avaliação Bimestral

Este projeto implementa um sistema simples para geração de relatórios operacionais de uma empresa de logística, utilizando padrão de projeto para permitir a criação de novos tipos de relatórios de forma flexível e extensível.

Foram implementados dois tipos de relatórios:

- Relatório Diário
- Relatório Semanal

A arquitetura foi construída de forma que seja possível adicionar novos tipos de relatórios sem alterar o núcleo do sistema.

---
 Padrão de Projeto Utilizado

Foi utilizado o padrão Factory Method.

- A classe abstrata `Gerador` representa o núcleo do sistema, definindo o fluxo geral de geração de qualquer relatório:
  - preparar dados
  - gerar o formato
  - entregar o relatório

- O método abstrato `criarRelatorio()` é o Factory Method.  
  Cada subclasse de `Gerador` decide qual implementação concreta de `Relatorio` será criada.

- As classes concretas:
  - `Geradordiario` → cria e processa um `RelatorioDiario`
  - `Geradorsemanal` → cria e processa um `RelatorioSemanal`

Dessa forma, o fluxo principal (classe `Gerador`) não precisa ser alterad quando novos tipos de relatórios forem acrescentados. Basta criar novas classes de relatório e novos geradores.

---
 Estrutura de Arquivos

Todos os arquivos `.java` estão na mesma pasta:

- `Relatorio.java`  
  Interface que define o contrato comum de um relatório:
  - `prepararDados()`
  - `gerarFormato()`
  - `entregar()`

- `RelatorioDiario.java`  
  Implementação de `Relatorio` para o relatório diário.  
  Simula:
  - coleta de dados do dia
  - priorização de métricas de SLA diário
  - geração de um PDF simplificado
  - envio por e-mail para supervisores

- `RelatorioSemanal.java`  
  Implementação de `Relatorio` para o relatório semanal.  
  Simula:
  - consolidação de dados da semana
  - cálculos de produtividade e devoluções
  - geração de relatório detalhado com gráficos
  - disponibilização em painel da diretoria

- `Gerador.java`  
  Classe abstrata que representa o núcleo do sistema.  
  Contém:
  - o Factory Method: `protected abstract Relatorio criarRelatorio();`
  - o método `public void gerar()`, que executa o fluxo padrão:
    1. cria o relatório (via `criarRelatorio()`)
    2. chama `prepararDados()`
    3. chama `gerarFormato()`
    4. chama `entregar()`

- `Geradordiario.java`  
  Subclasse concreta de `Gerador`.  
  Implementa o Factory Method retornando `new RelatorioDiario()`.

- `Geradorsemanal.java`  
  Subclasse concreta de `Gerador`.  
  Implementa o Factory Method retornando `new RelatorioSemanal()`.

- `Main.java`  
  Classe com o método `public static void main(String[] args)` que demonstra o uso do sistema, instanciando:
  - `Geradordiario` para gerar o relatório diário;
  - `Geradorsemanal` para gerar o relatório semanal.

