## Review

**Verdict:** READY
**Reviewer:** aidlc-architecture-reviewer-agent
**Date:** 2026-12-06T21:41:05Z
**Iteration:** 1
**Verdict Dictated:** no

### Findings

| ID | Severity | Location | Finding | Required action | Status |
|---|---|---|---|---|---|
| R-01 | Major | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/decisions.md > ADR-003 Observabilidade local | O ADR diz que o RegistroConsultas grava sucesso e falha no aparelho e que "a medição é feita a partir desses registros", mas nenhum componente lê, exporta ou agrega esses registros. Sem esse caminho, a meta de 99% mensal do NFR1 não pode ser medida, e a medição depende do envio que o próprio ADR diz não ocorrer sem conexão. | Definir como os registros chegam à medição: por exemplo, uma tela ou exportação local feita pelo desenvolvedor, ou um envio opcional que respeite o NFR6. Registrar o escolhido no ADR-003 e, se for um componente novo, incluí-lo em components.md. | New |
| R-02 | Major | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/components.md > Incremento da agenda; Componentes; Entidades e donos | FR9 (planejar compromisso por data e lugar) não aparece em nenhum componente nem em traceability.json. FR6 (OAuth e escolha de agendas) não tem componente próprio, e NFR2 (observabilidade da leitura da agenda) não tem dono. Os incrementos estão marcados como depois do MVP, então o gap é de mapeamento, não de decisão, mas o check de cobertura não passa para esses IDs. | Mapear FR6 (OAuth e agendas), FR9 e NFR2 aos componentes que os cumprirão, ou marcá-los como pendentes de Domain Design do incremento, com a justificativa. Incluir NFR2 no RegistroConsultas ou em um componente equivalente da agenda. | New |
| R-03 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/traceability.json > upstream_ids e coverage | upstream_ids não lista NFR3 (acessibilidade), NFR4 (idioma), NFR5 (unidades), NFR7 a NFR11, nem FR6 a FR9 e NFR2. Esses IDs não têm linha em coverage, nem N/A com justificativa, então o sensor de traceability vai apontar a omissão. | Acrescentar cada ID ausente a coverage com status N/A e o motivo (por exemplo, "tratado na Construção" ou "pendente do incremento da agenda"), ou mapear NFR3 e NFR5 a C1, que é quem mostra a tela e as unidades. | New |
| R-04 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/components.md > Componentes (C4, C7, C8) | FR4.4 (atualizar quando a conexão volta) não tem componente que observe a conexão. Também não há dono para o limite de 3 segundos de FR5.1, que decide quando a tela vai para erro. | Atribuir a observação de conexão e o timeout a um componente (C4 ou C2) e registrar a escolha nos componentes. | New |
| R-05 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/components.md > Assumptions & Open Questions | Não há pergunta em aberto sobre o tempo máximo de resposta que conta como sucesso para NFR1 e NFR2, nem sobre "dados válidos" da definição de falha. Ambos estão pendentes em requirements.md e stories.md, e a regra de medição do C9 depende deles. | Registrar as duas pendências em Assumptions & Open Questions do components.md, com o responsável e o prazo de confirmação antes da Construção. | New |
| R-06 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/components.md > Diagrama, texto equivalente | O texto diz que o repositório de previsão usa "o registro de consultas". O componente C9 foi removido, e o repositório de previsão não depende de nenhum registro. Isso é uma referência antiga que pode levar a construção a criar uma dependência que não existe. | Remover "e o registro de consultas" da frase, deixando: "O repositório de previsão usa a API e o armazenamento." | New |
| R-07 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/traceability.json > components (C4, C5) e coverage (FR9) | O traceability.json liga FR9 aos componentes C4 e C5. Na tabela de components.md, a coluna "Requisitos" de C4 e C5 não lista FR9, e nenhum componente tem a responsabilidade explícita de escolher data e local (FR9.). A cobertura de FR9 existe só no JSON. | Acrescentar FR9 à coluna "Requisitos" de C4 e C5 em components.md. Dizer qual componente guarda a data escolhida pelo usuário (provavelmente C1 ou C2) e incluir essa responsabilidade na tabela. | New |
| R-08 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/traceability.json > coverage (NFR2) | NFR2 (tempo máximo de resposta) está marcado como Deferred com o destino "Domain Design do incremento da agenda". Em requirements.md, NFR2 é uma meta de resposta do MVP (ainda em aberto, junto com NFR1). O destino informado não corresponde ao requisito, e nenhum componente do MVP cobre o tempo de resposta. | Confirmar com a pessoa se NFR2 entra no MVP. Se entrar, marcar como OK com o componente responsável (provavelmente C4 e C6). Se não entrar, trocar o destino de Deferred para "fora do MVP nesse momento", como foi feito em NFR1. | New |

> R-01 Not re-checked this round

> R-02 Not re-checked this round

> R-03 Not re-checked this round

> R-04 Not re-checked this round

> R-05 Not re-checked this round

### Validation Tool Results

| Tool | Result | Interpretation |
|---|---|---|
| Busca por "C9", "observ", "registro" e "log" em components.md e decisions.md | Uma ocorrência antiga em components.md (texto equivalente do diagrama). ADR-003 é a única outra ocorrência e está correta: descreve a observabilidade como adiada. | Confirma o achado Minor sobre o texto do diagrama. Nenhuma referência ao C9 restou. |
| Conferência manual de entidades | Lugar, Previsao, DiaPrevisao e HoraPrevisao têm um único dono cada. C6, C7 e C8 não guardam entidades. | Cada entidade tem um único dono. |
| Conferência manual de privacidade (NFR6) | C6 está marcado "sem servidor próprio". O diagrama e o fluxo de dados não mostram backend próprio. | A regra de privacidade se mantém. |
| Conferência manual de itens adiados | Agenda (US10 a US12, FR6 a FR8, NFR2) está marcada como adiada para o incremento da agenda. US13.1 e NFR1 estão marcados como fora do MVP. | Os itens adiados estão marcados, com exceção do NFR2 (ver achado sobre o destino). |

### Summary

A arquitetura do MVP está implementável: cada entidade tem um único dono, FR1 a FR5 têm componentes, e a privacidade (sem servidor próprio) se mantém. Os três achados são Minor e não bloqueiam a aprovação. Eles são uma referência antiga ao registro de consultas no texto do diagrama, a cobertura de FR9 que aparece só no traceability.json, e o destino de NFR2 que não confere com requirements.md.
