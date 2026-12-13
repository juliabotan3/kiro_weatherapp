## Review

**Verdict:** READY
**Reviewer:** aidlc-architecture-reviewer-agent
**Date:** 2026-12-06T22:27:08Z
**Iteration:** 1
**Verdict Dictated:** no

### Findings

| ID | Severity | Location | Finding | Required action | Status |
|---|---|---|---|---|---|
| R-01 | Major | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/contract-design/contract-summary.md > Contratos, C-1 (consumidores); aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/components.md > Fluxo de dados, passo 2, e Diagrama; aidlc/spaces/default/intents/261206-weather-calendar-app/inception/units-generation/unit-of-work.md > Unidade 1, Depende de | O limite entre as unidades não bate com o grafo. (a) C-1 diz que busca-permissao consome RepositorioPrevisao pelo BuscaViewModel e pelo RepositorioLugar, mas components.md mostra que o BuscaViewModel usa só o RepositorioLugar e que este não chama o RepositorioPrevisao. (b) components.md, passo 2, faz o PrevisaoViewModel da Unidade 1 pedir o último lugar ao RepositorioLugar (C5), que pertence à Unidade 2. Isso contradiz unit-of-work.md, que diz que a Unidade 1 não precisa de C5 e usa o armazenamento local (C7). Com (b), a Unidade 1 não é construível sozinha. | Escolher uma fonte para o último lugar: ler de C7 na Unidade 1, como diz unit-of-work.md, e ajustar o passo 2 e o diagrama de components.md. Definir qual componente da Unidade 2 chama o RepositorioPrevisao para mostrar a previsão do lugar buscado, e corrigir a lista de consumidores de C-1 para refletir esse componente. | New |
| R-02 | Major | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/contract-design/contract-summary.md > C-1 (errors e timeout_ms) e C-2 (errors_handled) | A regra de tempo esgotado não está definida quando existe cache. C-1 lista TempoEsgotado como erro e tem origem [rede, cache], mas C-2 só manda usar o cache quando a rede está indisponível. Não dá para saber se, com cache e com a consulta passando de 3 segundos, a resposta é o cache (origem cache) ou o erro TempoEsgotado. Essa escolha muda a tela de erro (FR5.2) e o estado vazio (FR4.5). Não li requirements.md nesta revisão, então não confirmei a regra contra FR4 e FR5. | Escrever a regra no C-1: com cache, tempo esgotado devolve o cache com origem cache; sem cache, devolve TempoEsgotado. Conferir a regra com FR4 e FR5 antes da construção. | New |
| R-03 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/contract-design/contract-summary.md > C-1 (atual.condicao, horas.hora, dias.data) e C-2 (weather_code, timezone) | O campo condicao é string, mas a Open-Meteo devolve weather_code numérico. Também não diz em que fuso as datas e horas são entregues, embora C-2 envie timezone. Quem implementa ClienteOpenMeteo precisa adivinhar o mapeamento. | Incluir a tabela de mapeamento de weather_code para as condições do app e o fuso usado para data e hora. | New |
| R-04 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/contract-design/contract-summary.md > Contratos | O resumo não tem contrato para a Google Agenda (OAuth, somente leitura), que aparece em components.md como incremento depois do MVP. Isso é aceitável agora, mas o contrato deve ser criado quando o incremento for planejado. | Registrar no resumo que o contrato da Google Agenda fica para o planejamento do incremento. | New |

### Summary

Os pontos que a revisão conferiu estão corretos: a dependência Unidade 2 depende da Unidade 1 bate com o grafo, os campos da Open-Meteo batem com a opção A, cada contrato tem dono único e o resumo não declara nenhuma API pública. Há duas lacunas que pesam antes da construção: o limite entre as unidades (a Unidade 1 referencia C5 da Unidade 2 em components.md) e a regra de tempo esgotado com cache. Com duas findings Major, o veredito segue READY, mas as duas devem ser corrigidas antes de a Unidade 1 ser construída.
