# Práticas da Equipe: Aplicativo Android de Previsão do Tempo

> Práticas confirmadas pela pessoa na entrevista de Practices Discovery.

## Way of Working

- **Integration branch**: main
- **Forma de trabalho**: um único branch principal, `main`. As mudanças são commits pequenos feitos direto no `main`, sem branches por funcionalidade.

## Walking Skeleton

O time não executa walking skeleton. O trabalho avança funcionalidade por funcionalidade, sem uma primeira fatia fina de ponta a ponta.

## Testing Posture

- **Methodology**: bdd
- **Methodology evidence**: a pessoa escolheu BDD na entrevista de Practices Discovery
- **Ordering**: para cada comportamento, escrever primeiro os cenários em formato Gherkin (Dado, Quando, Então) que descrevem o comportamento esperado; depois implementar o código; e escrever os testes unitários à medida que o código é escrito.

## Deployment

- **Entrega**: uma APK por incremento concluído, para testar no celular.

## Code Style

- **Formatação**: ktlint.
- **Qualidade de código**: detekt.
