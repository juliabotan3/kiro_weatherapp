# Confiabilidade: previsao-cache

## Upstream References

- Desenho funcional: `aidlc/spaces/default/intents/261206-weather-calendar-app/construction/previsao-cache/functional-design/functional-spec.md`

| Requisito | Descrição |
|---|---|
| Sem travamento | Falha de rede ou da API não derruba o app: vai para o cache ou para o estado de erro. |
| Cache íntegro | Cache corrompido é descartado, sem mostrar dados parciais. |
| Tentar novamente | O usuário repete a consulta pelo botão, sem reiniciar o app. |

## Assumptions & Open Questions

- [assumption] Não há tentativas automáticas em segundo plano nesta versão.

