# Escalabilidade: previsao-cache

## Upstream References

- Requisitos: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md`

| Requisito | Meta |
|---|---|
| Lugares guardados | Os lugares consultados dentro do limite de 5 MB (Q1). |
| Dias por consulta | 16 dias (FR1.2). |

Não há escala de usuários: o app roda no aparelho de uma pessoa.

## Assumptions & Open Questions

- [assumption] Se o limite de 5 MB for atingido, os lugares mais antigos saem do cache. Regra a confirmar na construção.

