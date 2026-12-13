# Riscos e Justificativa da Sequência

## Upstream References

- Plano de entregas: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/delivery-planning/bolt-plan.md`
- Registro de riscos: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/feasibility/raid-log.md`

## Por que esta sequência

1. **Valor primeiro, no MVP.** A previsão com cache é o uso central e a base dos outros itens. Entregar cedo permite testar no celular.
2. **Risco na agenda.** O maior risco (configuração do Google Cloud e OAuth) fica na Bolt 3, onde não bloqueia o MVP.
3. **Um APK por Bolt.** Cada entrega é testável sozinha, sem esperar o fim do MVP.

## Riscos principais

| Risco | Bolt | Resposta |
|---|---|---|
| Configuração do Google Cloud e OAuth (R-01) | 3 | Fazer a configuração antes de iniciar a Bolt 3; isolar o teste de login |
| Permissão de localização negada (R-02) | 2 | Já coberto pela busca de lugar e pela tela de permissão |
| Geocodificação de endereços (R-03) | 3 | Fallback para a localização atual (FR7.3) |
| Cache sem atualização (R-05) | 1 | Cache de 1 dia e estado vazio (FR4.6) |

## Assumptions & Open Questions

- [assumption] Os riscos serão revistos ao fim de cada Bolt.
