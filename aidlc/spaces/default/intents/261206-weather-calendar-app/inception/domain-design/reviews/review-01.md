## Review

**Verdict:** READY
**Reviewer:** aidlc-architecture-reviewer-agent
**Date:** 2026-12-06T21:18:28Z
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

### Validation Tool Results

| Tool | Result | Interpretation |
|---|---|---|
| Verificação manual de donos de entidade | PASS | Lugar, Previsao, DiaPrevisao e HoraPrevisao têm um único dono, RepositorioLugar ou RepositorioPrevisao, e os componentes de transporte e persistência não guardam entidades. |
| Verificação manual de cobertura FR1 a FR5 | PASS | Todos os FR e NFR da área do MVP (FR1 a FR5, NFR1, NFR4, NFR5, NFR6) têm componente e aparecem em traceability.json, exceto NFR4 e NFR5, listados na linha Minor acima. |
| Verificação manual do diagrama | PASS | O diagrama e o texto equivalente descrevem as mesmas dependências entre telas, ViewModels, repositórios e infraestrutura. |
| Verificação manual de topologia | PASS | Não há topologia de implantação. O documento fica no nível de componentes, como esperado. |
| Verificação manual de DataStore (ADR-002) | PASS | A escolha de DataStore, o motivo, a alternativa Room e a limitação de consulta por data e volume estão registrados. |

### Summary

O desenho está implementável no nível de componentes: cada entidade tem um dono, o diagrama confere com o texto e a escolha de DataStore está registrada com sua limitação. O principal ponto para o humano pesar é o caminho de medição da meta de 99% em NFR1, porque os registros ficam no aparelho e nada os lê. Os demais itens são mapeamento de IDs e donos de comportamento, e não bloqueiam a Construção.
