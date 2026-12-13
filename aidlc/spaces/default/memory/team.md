# Team-Level Rules

> This team's affirmed practices and corrections. Loaded after `org.md` as
> strict-additive guidance.
> Populated by the practices-discovery affirmation gate. Edit at the gate,
> not directly.

## Way of Working

- **Integration branch**: main
- **Forma de trabalho**: um único branch principal, `main`. As mudanças são commits pequenos feitos direto no `main`, sem branches por funcionalidade.

## Walking Skeleton

O time não executa walking skeleton. O trabalho avança funcionalidade por funcionalidade, sem uma primeira fatia fina de ponta a ponta.

## Testing Posture

- **Methodology**: bdd
- **Methodology evidence**: a pessoa escolheu BDD na entrevista de Practices Discovery
- **Ordering**: para cada comportamento, escrever primeiro os cenários em formato Gherkin (Dado, Quando, Então) que descrevem o comportamento esperado; depois implementar o código; e escrever os testes unitários à medida que o código é escrito.

## Guard Policy

<!-- Affirmed by the team. Mode: strict, relaxed, or off. Strict here holds for every intent, whatever one person asks in chat; relaxed or off here applies to every intent whose policy came from its scope, unless project.md or the person sets another; changing this line changes it. A section under the retired Change Control heading, written by an earlier release, is still read. -->

## Deployment

- **Entrega**: uma APK por incremento concluído, para testar no celular.

## Code Style

- **Formatação**: ktlint.
- **Qualidade de código**: detekt.
## Forbidden

<!-- Team-specific forbidden patterns -->

## Mandated

<!-- Team-specific mandates -->

## Corrections

<!-- Self-learning loop appends here. -->
