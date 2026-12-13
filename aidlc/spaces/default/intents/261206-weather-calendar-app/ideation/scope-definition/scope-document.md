# Documento de Escopo: Aplicativo Android de Previsão do Tempo com Google Agenda

## Upstream References

- Declaração de Intenção: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/intent-capture/intent-statement.md` (intent-statement)
- Avaliação de Viabilidade: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/feasibility/feasibility-assessment.md` (feasibility-assessment)
- Registro de Restrições: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/feasibility/constraint-register.md` (constraint-register)

## Escopo Mínimo Viável (MVP)

O MVP entrega a **previsão do tempo da localização atual do celular, com cache da previsão** (Q1), e a busca de lugar ou informação manual da localização para quem não concede a permissão (decidido nos rascunhos de telas). A capacidade obrigatória definida nesta etapa é a tela de previsão atual e dos próximos dias (Q2).

## Dentro do Escopo

### Primeira versão (MVP)

- Tela de previsão do tempo atual e dos próximos dias para a localização atual do celular.
- Busca de lugar e informação manual da localização, como alternativa para quem não aceita dar acesso à localização do celular (incluído nos rascunhos de telas).
- Cache local da previsão, para exibição quando não há conexão (Q1). Na viabilidade, o cache foi definido com indicador de data e hora da última atualização e atualização automática ao reconectar (Q7 da viabilidade).

### Incrementos posteriores dentro deste projeto (Q3)

Entregues depois do MVP, na ordem definida em "Sequenciamento":

- Login com Google (OAuth) e leitura de eventos da agenda.
- Previsão do tempo por evento, usando o endereço do evento.
- Uso da localização atual do celular quando o evento não tem endereço.
- Consulta de previsão para planejar novos compromissos.
- Observabilidade da agenda, com meta de taxa de sucesso acima de 99% na leitura de eventos.
- Cache offline da agenda.

### Regras já decididas para os incrementos de agenda

- Janela de eventos: até 16 dias, com aviso de que eventos além do limite da Open-Meteo ficam sem previsão (Q4).
- Agendas lidas: todas as agendas da conta, com o usuário escolhendo quais exibir (Q5).

## Fora do Escopo

Itens já confirmados na captura de intenção:

- Suporte a outras agendas além do Google.
- Notificações push ou alertas proativos automáticos de clima.
- Personalização avançada de UI e temas.
- Suporte a múltiplas contas Google simultâneas.

## Sequenciamento

1. MVP: previsão da localização atual com cache, mais busca de lugar e informação manual da localização. A observabilidade e os logs de erro saíram do MVP por pedido da pessoa, nesse momento.
2. Depois do MVP: risco primeiro (Q6). O primeiro incremento é a integração de login Google e leitura da agenda, que concentra o risco R-01 do registro de riscos, seguida dos incrementos que dependem dela.

## Restrições que Afetam o Escopo

- O projeto Google Cloud com Calendar API e OAuth ainda não está configurado. Isso bloqueia só os incrementos de agenda, não o MVP.
- A previsão da Open-Meteo cobre até 16 dias, o que limita a janela de eventos.
- O app será distribuído por APK ou Firebase App Distribution e o OAuth ficará em modo não verificado, com usuários de teste.

## Assumptions & Open Questions

- [assumption] O indicador de data da última atualização do cache vale para a previsão do MVP; o escopo do cache da agenda e da previsão por evento será detalhado em Requisitos.
- [assumption] A ordem dos incrementos após o primeiro (login e agenda) será refinada no planejamento de entrega.
