# Mapa de Histórias por Unidade

## Upstream References

- Unidades: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/units-generation/unit-of-work.md`
- Histórias: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/user-stories/stories.md`

| História | Unidade | Situação |
|---|---|---|
| US1.1 Ver a previsão do lugar atual | previsao-cache | MVP |
| US2.1 Saber quando a previsão foi atualizada | previsao-cache | MVP |
| US3.1 Ver a previsão sem conexão | previsao-cache | MVP |
| US4.1 Estado vazio sem conexão e sem dados | previsao-cache (estado da tela inicial) e busca-permissao (busca sem conexão) | MVP |
| US5.1 Usar o app sem permissão de localização | busca-permissao | MVP |
| US6.1 Usar o app com o GPS desligado | previsao-cache | MVP |
| US7.1 Ver a mensagem quando a consulta falha | previsao-cache | MVP |
| US8.1 Buscar outro lugar | busca-permissao | MVP |
| US9.1 Consultar a previsão para planejar | busca-permissao | Depois do MVP |
| US10.1 Conectar a conta Google | Incremento da agenda | Depois do MVP |
| US11.1 Ver a previsão dos compromissos | Incremento da agenda | Depois do MVP |
| US12.1 Ver os compromissos sem conexão | Incremento da agenda | Depois do MVP |
| US13.1 Observabilidade da consulta | Adiada | Fora do MVP nesse momento |
| US14.1 Acessibilidade | previsao-cache e busca-permissao (telas) | MVP |
| US15.1 Observabilidade da agenda | Adiada | Fora do MVP nesse momento |

## Assumptions & Open Questions

- [assumption] US14.1 (acessibilidade) vale para as telas das duas unidades.

## Mapa de requisitos por unidade

| Unidade | Requisitos e histórias mapeados |
|---|---|
| previsao-cache | FR1, FR1.1, FR1.2, FR1.3, FR3.5, FR4, FR4.1 a FR4.5, FR5, FR5.1, FR5.2, NFR3, NFR4, NFR5, NFR6, US1.1, US2.1, US3.1, US4.1, US6.1, US7.1, US14.1 |
| busca-permissao | FR2, FR2.1 a FR2.4, FR3, FR3.1 a FR3.4, NFR3, NFR4, NFR6, US5.1, US8.1, US4.1, US14.1 |
| busca-permissao (depois do MVP) | FR9, US9.1 |
