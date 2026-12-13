# Segurança: previsao-cache

## Upstream References

- Contratos: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/contract-design/contract-summary.md`

| Requisito | Descrição |
|---|---|
| Transporte seguro | Toda chamada à Open-Meteo usa HTTPS. |
| Sem chave | A Open-Meteo não exige chave, então nenhuma chave é guardada no app. |
| Dados locais | Previsão e último lugar ficam só no aparelho, em armazenamento privado do app. |
| Localização | Só latitude e longitude são enviadas à Open-Meteo. |

## Assumptions & Open Questions

- [assumption] A criptografia do armazenamento local segue o padrão do Android, sem chave própria.

