# Entidades: previsao-cache

## Upstream References

- Unidade: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/units-generation/unit-of-work.md`
- Contrato: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/contract-design/contract-summary.md`

## Entidades

| Entidade | Dono | Campos principais | Regra |
|---|---|---|---|
| Lugar | RepositorioLugar (persistido no ArmazenamentoLocal) | nome, latitude, longitude, ultimoConsultadoEm | Último lugar consultado é guardado para a tela inicial. Dono único: RepositorioLugar, conforme components.md |
| Previsao | RepositorioPrevisao | lugar, atualizadaEm, origem (rede ou cache) | Válida por 24 horas a partir de atualizadaEm (FR4.6) |
| PrevisaoAtual | Previsao | temperatura, condicao, chanceChuva, chuvaMm | Momento atual |
| HoraPrevisao | Previsao | hora, temperatura, condicao, chanceChuva | Da hora atual até o fim do dia |
| DiaPrevisao | Previsao | data, maxima, minima, condicao, chanceChuva, chuvaMm | 16 dias, começando hoje (Q2) |

## Formato da data de atualização (Q1)

- Mesmo dia: "Hoje às 14:30".
- Outro dia: "05/12 às 14:30".

## Assumptions & Open Questions

- [assumption] Os valores de condição serão convertidos de códigos numéricos para texto na construção.
