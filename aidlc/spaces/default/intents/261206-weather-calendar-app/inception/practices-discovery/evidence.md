# Evidências do Practices Discovery

## O que foi consultado

- `aidlc/spaces/default/memory/org.md`, `team.md` e `project.md`: as seções de práticas estavam vazias ou com valores padrão. Os padrões do framework foram usados só como ponto de partida e foram substituídos pelas respostas da pessoa.
- `aidlc/spaces/default/memory/project.md`: seções Decided e Corrections. Confirmam que o app é nativo Android, em Kotlin com Jetpack Compose.
- Documentos da ideação (`scope-document.md`, `intent-backlog.md`, `feasibility-assessment.md`, `raid-log.md`, `constraint-register.md`): confirmam o escopo do MVP e que a Play Store está fora do escopo. Nenhum deles trata de testes, lint, branches ou entrega.

## Decisões da entrevista (confirmadas pela pessoa)

- **Q1, método de testes**: BDD. Os cenários que descrevem o comportamento esperado são escritos antes do código, e os testes unitários são escritos à medida que o código avança.
- **Q2, walking skeleton**: não. O trabalho avança funcionalidade por funcionalidade, sem primeira fatia fina de ponta a ponta.
- **Q3, Git**: um único branch principal, `main`, com commits pequenos e diretos. Branch de integração: `main`.
- **Q4, entrega**: uma APK por incremento concluído, para testes no celular.
- **Q5, estilo de código**: ktlint para formatação e detekt para qualidade de código.

## Incertezas em aberto

- **O repositório Git ainda não existe.** As regras de branch e commit valem quando o repositório for criado. Até lá, nenhuma verificação de commit pôde ser feita.
- **Meta de cobertura de testes não confirmada.** A entrevista não tratou de cobertura. O padrão do framework para o escopo `feature` cita 80% de linhas, mas a pessoa não confirmou esse número.
- **Ferramentas de teste não confirmadas.** A entrevista não definiu quais bibliotecas de teste usar além dos nomes de ferramentas de lint.
