# Backlog da Intenção: Aplicativo Android de Previsão do Tempo com Google Agenda

## Upstream References

- Declaração de Intenção: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/intent-capture/intent-statement.md` (intent-statement)
- Avaliação de Viabilidade: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/feasibility/feasibility-assessment.md` (feasibility-assessment)
- Registro de Restrições: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/feasibility/constraint-register.md` (constraint-register)
- Escopo: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/scope-definition/scope-document.md`

## Backlog Priorizado (MoSCoW)

Prioridade MoSCoW relativa ao projeto. O MVP é a primeira entrega; os demais itens são incrementos posteriores (Q3), na ordem de sequenciamento risco primeiro (Q6).

| Ordem | Item (proto-unidade) | MoSCoW | Entrega | Dependências | Origem |
|---|---|---|---|---|---|
| 1 | Previsão do tempo da localização atual (atual e próximos dias) | Must | MVP | Permissão de localização | Q1, Q2 |
| 2 | Cache local da previsão | Must | MVP | Item 1 | Q1 |
| 2b | Busca de lugar e informação manual da localização (alternativa à permissão de localização negada) | Must | MVP | Item 1 | Rascunhos de telas |
| 3 | Login Google (OAuth) e leitura de eventos, com escolha das agendas exibidas | Should | Incremento 1 | Projeto Google Cloud configurado (D-01) | Q3, Q5, Q6 |
| 4 | Previsão por evento (endereço do evento) e fallback para a localização atual | Should | Incremento 2 | Itens 1 e 3; geocodificação (R-03) | Q3, Q4 |
| 5 | Cache offline da agenda | Should | Incremento 3 | Itens 3 e 4 | Q3 |
| 6 | Consulta de previsão para planejar novos compromissos | Should | Incremento 4 | Item 1 | Q3 |
| 1b | Observabilidade da consulta à Open-Meteo (meta de 99%): adiada, fora do MVP nesse momento | Adiado | Depois do MVP | Item 1 | Pedido da pessoa |
| 7 | Observabilidade da leitura de eventos da agenda (taxa de sucesso acima de 99%) | Should | Incremento 5 | Item 3 | Q3 |

## Mapa do Fluxo de Valor

1. O usuário abre o app e vê a previsão da localização atual (MVP). Sem conexão, vê a última previsão em cache.
2. O usuário conecta a Google Agenda e escolhe as agendas a exibir (incremento 1).
3. O app mostra, para cada evento dos próximos 16 dias, a previsão do local do evento ou, sem endereço, da localização atual (incremento 2).
4. O usuário consulta a previsão de uma data e local para planejar um novo compromisso (incremento 4).

## Assumptions & Open Questions

- [assumption] A classificação Should dos incrementos reflete a decisão de entregá-los depois do MVP, e não que sejam opcionais para o projeto.
