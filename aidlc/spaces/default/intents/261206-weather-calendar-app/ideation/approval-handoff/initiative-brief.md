# Resumo da Iniciativa: Aplicativo Android de Previsão do Tempo com Google Agenda

## Upstream References

- Declaração de Intenção: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/intent-capture/intent-statement.md`
- Escopo: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/scope-definition/scope-document.md`
- Backlog: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/scope-definition/intent-backlog.md`
- Viabilidade: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/feasibility/feasibility-assessment.md`
- Restrições: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/feasibility/constraint-register.md`
- Riscos: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/feasibility/raid-log.md`
- Rascunhos de telas: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/rough-mockups/wireframes.md`

## Problema e Cliente

Usuários Android que usam o Google Calendar precisam consultar um app de clima e outro de agenda para planejar compromissos. O app reúne as duas coisas: mostra a previsão do lugar atual e, nos incrementos seguintes, a previsão do local de cada evento.

Cliente-alvo: qualquer pessoa com Android que usa o Google Calendar regularmente. O projeto é acadêmico e de portfólio, com desenvolvedor único.

## Métricas de Sucesso

- Taxa de sucesso acima de 99% nas consultas à Open-Meteo.
- Taxa de sucesso acima de 99% na recuperação de eventos da agenda (incremento da agenda).

## Escopo

- **MVP:** previsão da localização atual (atual, por hora e próximos dias), cache com data da última atualização, busca de lugar e informação manual da localização como alternativa à permissão negada.
- **Incrementos depois do MVP:** login Google e leitura da agenda, previsão por evento, uso da localização atual quando o evento não tem endereço, planejamento de novos compromissos, observabilidade e cache offline da agenda.
- **Fora do escopo:** outras agendas além do Google, notificações push, personalização de tema e múltiplas contas Google.

## Viabilidade e Riscos

- Viável. Stack: Android nativo em Kotlin com Jetpack Compose, Android 12 (API 31) como mínimo.
- Pendência bloqueante: projeto no Google Cloud com Calendar API e OAuth ainda não configurado. Bloqueia só os incrementos de agenda.
- Riscos aceitos: configuração do OAuth, negação da permissão de localização, falha na geocodificação de endereços, conformidade com LGPD e políticas do Google.
- Restrição: OAuth em modo não verificado, com usuários de teste para a distribuição por APK ou Firebase App Distribution.

## Sequenciamento

1. MVP.
2. Login Google e leitura da agenda (maior risco, primeiro entre os incrementos).
3. Previsão por evento, com fallback para a localização atual.
4. Cache offline da agenda.
5. Planejamento de novos compromissos.
6. Observabilidade.

## Recomendação

**Seguir (go) para a fase de Inception.** Os rascunhos de telas refletem a visão do app e os riscos foram aceitos.

## Assumptions & Open Questions

- [assumption] O Google Cloud será configurado antes do início dos incrementos de agenda.
- [assumption] A configuração de Google Cloud é tratada como pré-requisito da fase de Inception, não como item do MVP.
