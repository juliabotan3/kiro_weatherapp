# Mapa de Dependências Externas

## Upstream References

- Contratos: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/contract-design/contract-summary.md`

| Dependência | Usada por | Situação | Dono | Bloqueia |
|---|---|---|---|---|
| Open-Meteo (API pública, sem chave) | Bolt 1, Bolt 2 | Disponível | Open-Meteo | Nada (com cache) |
| Permissão de localização do Android | Bolt 1, Bolt 2 | Disponível | Android | Nada (há alternativa) |
| Google Play Services (localização) | Bolt 1 | Disponível | Google | Nada |
| Projeto Google Cloud com Calendar API e OAuth | Bolt 3 | Pendente (D-01) | Desenvolvedor | Bolt 3 |
| Firebase App Distribution (opcional) | Entrega dos APKs | Pendente de escolha | Desenvolvedor | Nada |

## Assumptions & Open Questions

- [assumption] O projeto Google Cloud será configurado antes do início da Bolt 3.
