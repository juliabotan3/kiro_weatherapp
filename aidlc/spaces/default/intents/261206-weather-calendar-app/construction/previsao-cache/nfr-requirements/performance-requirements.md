# Desempenho: previsao-cache

## Upstream References

- Requisitos: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md`
- Desenho funcional: `aidlc/spaces/default/intents/261206-weather-calendar-app/construction/previsao-cache/functional-design/functional-spec.md`

| Requisito | Meta | Verificação |
|---|---|---|
| Tempo de espera da consulta | 3 segundos (FR5.1) | Teste com a API simulada em atraso |
| Exibição com cache válido | Imediata, sem esperar a rede | Teste sem conexão com cache |
| Tamanho do cache | até 5 MB (Q1, opção A) | Teste com 16 dias de vários lugares |

## Assumptions & Open Questions

- [assumption] O tempo máximo de resposta que conta como sucesso (NFR1) segue pendente; a meta de 3 segundos cobre a tela, não a medição.

