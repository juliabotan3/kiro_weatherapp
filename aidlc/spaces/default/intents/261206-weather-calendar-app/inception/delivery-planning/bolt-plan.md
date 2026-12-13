# Plano de Entregas (Bolts)

## Upstream References

- Unidades: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/units-generation/unit-of-work.md`
- Dependências: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/units-generation/unit-of-work-dependency.md`
- Contratos: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/contract-design/contract-summary.md`
- Requisitos: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md` (critérios de aceite e cache de 1 dia, FR4.6)
- Componentes: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/components.md`

Duas entregas no MVP, com um APK testado no celular a cada uma (Q1, opção B, e prática da equipe).

## Bolt 1: previsao-cache (MVP)

- **Entrega:** APK 1, com a previsão da localização atual, cache de 1 dia, indicador "Atualizado em", estado vazio e erro com "tentar novamente".
- **Unidade:** previsao-cache.
- **Pronto quando:** BDD passa (cenários das histórias US1.1, US2.1, US3.1, US4.1, US6.1, US7.1), ktlint e detekt sem violações, cobertura de 80% das linhas (NFR11), e o APK roda no celular com e sem conexão.
- **Por que primeiro:** é a fatia de maior valor e a base da busca de lugar (a busca reutiliza o repositório de previsão).

## Bolt 2: busca-permissao (MVP)

- **Entrega:** APK 2, com busca de lugar, permissão negada com alternativa, último lugar consultado e estado vazio da busca.
- **Unidade:** busca-permissao.
- **Pronto quando:** BDD passa (US5.1, US8.1, e a busca sem conexão de US4.1), e o APK 2 roda no celular com a permissão negada e concedida.
- **Depende de:** Bolt 1.

## Bolt 3: agenda (depois do MVP, ordem a confirmar)

- **Entrega:** incremento da agenda (login Google, leitura dos eventos, previsão por evento, consulta para planejar).
- **Ordem interna:** login Google e leitura da agenda primeiro (maior risco, R-01 do registro de riscos), depois previsão por evento, depois cache da agenda.
- **Depende de:** Bolt 2 e da configuração do projeto Google Cloud (pré-requisito, D-01).

## Fora do plano

- Observabilidade e logs de erro (NFR1, NFR2, US13.1, US15.1): adiados por pedido da pessoa.

## Assumptions & Open Questions

- [assumption] A ordem interna da Bolt 3 será refinada quando a agenda começar.
- [assumption] O cache de 1 dia (FR4.6) vale para as duas primeiras entregas.
