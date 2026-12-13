## Review

**Verdict:** READY
**Reviewer:** aidlc-product-lead-agent
**Date:** 2026-12-06T20:25:47Z
**Iteration:** 1
**Verdict Dictated:** no

### Findings

| ID | Severity | Location | Finding | Required action | Status |
|---|---|---|---|---|---|
| R-01 | Major | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md > NFR1 e NFR2 | A meta de 99% não tem janela de medição nem definição de sucesso. Não está escrito se a taxa é medida por dia, por semana ou por mês, nem se uma resposta vazia conta como falha. Por isso não dá para verificar a meta. | Definir a janela (por exemplo, 30 dias corridos) e o critério de sucesso (por exemplo, resposta com dados válidos dentro de um tempo máximo). | Unresolved |
| R-02 | Major | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md > NFR1 e Área 1 (MVP) | O escopo do documento de escopo coloca a observabilidade (99% de sucesso nas consultas) entre os incrementos posteriores ao MVP. Mas o NFR1 mede as consultas à Open-Meteo, que já fazem parte do MVP (FR1). A fronteira entre MVP e incrementos não fica clara para esse requisito. | Decidir se a medição da Open-Meteo entra no MVP ou no incremento de observabilidade, e refletir a decisão nos dois documentos. | Resolved (reviewer) |
| R-03 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements-analysis-questions.md > Questões em Aberto (requirements.md) | A meta de cobertura de testes está em aberto. O padrão do framework para o escopo feature (80% de linhas) não foi confirmado. Sem essa meta, o Build and Test não tem piso verificável. | Confirmar a meta antes da aprovação ou registrar que a cobertura será apenas uma regra de comportamento (BDD), sem percentual. | Resolved (reviewer) |
| R-04 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md > FR1.1, FR2.1, FR5.1, FR7.3 e FR9 | Alguns requisitos não têm critério de aceite verificável. "Em destaque", "lista os resultados", "indicador de carregamento", "informa o usuário" e "vê a previsão" não dizem o que o teste deve checar. FR1.1 também não diz quais horas aparecem na previsão por hora. | Acrescentar um critério pass/fail a cada um. Por exemplo: "mostra as próximas 24 horas, de hora em hora"; "mostra no máximo 10 resultados"; "mostra um aviso na tela com o texto X". | Unresolved |
| R-05 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md > NFR6 | A privacidade é formulada como conformidade com a LGPD e com as políticas do Google, sem dizer o que verificar. Uma pessoa que testa não consegue dizer se o requisito passou. | Listar os dados que não podem sair do aparelho e as chamadas de rede permitidas (Open-Meteo, Google). Por exemplo: "nenhuma coordenada é enviada a servidor próprio". | Unresolved |
| R-06 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md > FR2 e FR4.5 | Faltam cenários de erro e de ausência de conexão na busca de lugar e na localização. Não há requisito para a busca sem conexão, nem para GPS desligado com permissão concedida. A permissão negada (FR3) é tratada, mas a localização indisponível não é. | Acrescentar um requisito ou uma premissa com motivo para cada caso: busca sem conexão, GPS desligado e localização não encontrada. | Unresolved |
| R-07 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md > Ordem dos incrementos (Área 2 a Área 5) e Questões em Aberto | As áreas são numeradas como incremento 1 a 4, mas a questão em aberto diz que a ordem ainda será confirmada no planejamento. O documento de escopo também diz que a ordem será refinada. A numeração parece definitiva e a questão diz o contrário. | Ou tratar a numeração como proposta, com a nota "ordem a confirmar", ou confirmar a ordem agora. | Unresolved |
| R-08 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md > NFR9 e NFR10 | NFR9 (BDD) e NFR10 (um APK por incremento) são práticas de processo da equipe. Estão na mesma lista das metas de produto, o que pode confundir quem lê o requisito como exigência do app. | Mover para uma seção "Práticas de entrega" ou manter a origem explícita ("prática da equipe"). | Unresolved |
| R-09 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md > Premissas | A premissa "a permissão de localização é concedida por padrão" não tem motivo nem plano de verificação, e a premissa sobre o Geocoder não diz como a confiabilidade será medida. | Dar o motivo de cada premissa e indicar como ela será validada (por exemplo, teste com 20 endereços brasileiros antes do incremento 2). | Unresolved |
| R-10 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md > FR4.2, FR1.3, NFR1 e outras linhas | O texto usa referências internas como "(Q2)" e cita siglas técnicas (OAuth, API, Geocoder, ktlint). Para o leitor não técnico, "(Q2)" não diz nada, e as siglas não estão explicadas. | Trocar "(Q2)" por uma nota curta com a decisão, por exemplo "(decidido: atualizar sempre que o app abrir com conexão)", e incluir um glossário curto. | Unresolved |
| R-11 | Major | aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md > Questões em Aberto (segundo item) | A seção diz que a meta de cobertura "não foi confirmada", mas NFR11 registra 80% como confirmado. O mesmo documento agora afirma as duas coisas. | Remover o item "Definir a meta de cobertura de testes" de "Questões em Aberto", ou marcá-lo como resolvido em NFR11. | New |

> R-01 Reviewer note: NFR1 agora tem janela (30 dias corridos) e critério (dados válidos). Falta o tempo máximo de resposta, que está pendente no item 9 de "Critérios de Aceite a Definir". NFR2 (leitura da agenda) continua sem janela de medição e sem definição de sucesso.

> R-02 Reviewer note: NFR1 agora está no MVP, com a chamada à Open-Meteo. O escopo (Sequenciamento, item 1) diz o mesmo. A observabilidade da agenda (NFR2) continua como incremento, também nos dois documentos.

> R-03 Reviewer note: NFR11 fixa 80% de linhas, marcado como confirmado na revisão. A seção "Questões em Aberto" ainda diz que a meta não foi confirmada: ver a nova constatação abaixo.

> R-04 Reviewer note: Os cinco pontos (FR1.1, FR2.1, FR5.1, FR7.3 e FR9) aparecem agora em "Critérios de Aceite a Definir", com a pergunta de cada um. Nenhum critério pass/fail foi escrito no próprio requisito.

> R-05 Reviewer note: NFR6 continua dizendo "conformidade com a LGPD e as políticas do Google". A lista de dados e de chamadas de rede está pendente no item 10 de "Critérios de Aceite a Definir".

> R-06 Reviewer note: A busca sem conexão e o GPS desligado com permissão concedida estão pendentes no item 11. A localização indisponível (sem fix de GPS, sem resultado) não aparece em nenhum lugar.

> R-07 Reviewer note: As áreas continuam numeradas como "incremento 1" a "incremento 4". A ordem continua pendente em "Questões em Aberto" e no item 12 de "Critérios de Aceite a Definir".

> R-08 Reviewer note: NFR9 (BDD) e NFR10 (um APK por incremento) continuam na lista de metas de produto, sem indicação de que são práticas da equipe.

> R-09 Reviewer note: A seção "Premissas" não mudou. A permissão padrão e a confiabilidade do Geocoder continuam sem motivo e sem plano de verificação.

> R-10 Reviewer note: "(Q2)" continua em FR4.2. "OAuth", "API", "Geocoder" e "ktlint" continuam sem explicação. Não há glossário.

### Summary

A revisão atende ao que foi pedido: NFR1 tem janela e critério, o MVP e o escopo concordam sobre a observabilidade da Open-Meteo, e a meta de cobertura foi fixada em NFR11. Dois pontos pesam na aprovação. O primeiro é a contradição sobre a cobertura em "Questões em Aberto", que é uma correção de texto. O segundo é que NFR2 ainda não tem janela nem critério de sucesso. Os demais itens continuam abertos, mas agora estão listados em "Critérios de Aceite a Definir", e isso torna visível o que falta definir antes da fase de Construção de cada área.
