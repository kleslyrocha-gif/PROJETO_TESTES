# ProjetoTestes

Aplicação Java simples para calcular e classificar o desempenho de um aluno e
verificar se ele foi aprovado. O projeto usa Maven e contém testes automatizados
com JUnit 5.

## Funcionalidades

- **Cálculo da média:** calcula a média aritmética de duas notas.
- **Classificação do desempenho:**
  - Média menor que 5: **Insuficiente**
  - Média de 5 até menos de 7: **Regular**
  - Média de 7 até menos de 9: **Bom**
  - Média igual ou maior que 9: **Excelente**
- **Verificação de aprovação:** considera o aluno aprovado quando a média é
  pelo menos 7, a frequência é pelo menos 75% e as atividades foram entregues.

## Requisitos

- Java 25
- Maven

## Executar os testes

Na raiz do projeto, execute:

```bash
mvn test
```

Para executar os testes e gerar o relatório de cobertura JaCoCo:

```bash
mvn verify
```

Depois, abra `target/site/jacoco/index.html` no navegador para consultar o
relatório.

## Estrutura do projeto

```text
src/
├── main/java/ResultadoAluno.java
└── test/java/ResultadoAlunoTest.java
pom.xml
```
