# Padrão Memento — Versões de uma petição jurídica

Exemplo do padrão comportamental **Memento**: a petição pode salvar versões do próprio estado e voltar a elas (desfazer ou restaurar uma versão específica) sem expor seus atributos. O histórico guarda os mementos sem conseguir ler ou alterar o conteúdo.

## Diagrama UML

![Diagrama UML](docs/diagrama-uml.png)

## Participantes do padrão

| Papel | Classe |
|---|---|
| Originator | `Peticao` |
| Memento | `PeticaoMemento` (imutável, dados visíveis só no pacote) |
| Caretaker | `HistoricoVersoes` |
| Apoio | `StatusPeticao` |

## Casos de teste (JUnit 5)

`PeticaoTest` (11 testes): restaurar versão, título e status, qualquer versão do histórico, desfazer em sequência, sem versões, índice inválido, isolamento do memento, rótulos e regras de petição protocolada.

## Como executar

- **IntelliJ**: `File > Open` e selecione a pasta do projeto (o `pom.xml` é importado automaticamente; JDK 11).
  - Testes: botão direito em `src/test/java` > *Run 'All Tests'*.
  - Demonstração: execute a classe `padroescomportamentais.memento.Main`.
- **Maven**: `mvn test`

O diagrama pode ser regerado com `python docs/gerar_uml.py` (requer matplotlib).
