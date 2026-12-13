# Fluxo do Usuário: MVP

## Upstream References

- Declaração de Intenção: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/intent-capture/intent-statement.md` (intent-statement)
- Escopo: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/scope-definition/scope-document.md` (scope-document)
- Backlog: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/scope-definition/intent-backlog.md` (intent-backlog)
- Telas: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/rough-mockups/wireframes.md`

## Decisão que amplia o escopo aprovado

A busca de lugar e a informação manual da localização entram no MVP como alternativa para quem não aceita dar acesso à localização. O escopo aprovado previa só a localização atual, então o escopo e o backlog precisam registrar essa inclusão.

## Fluxo Principal (caminho feliz)

1. O usuário abre o app.
2. O app pede a permissão de localização, se ainda não foi concedida.
3. Com a permissão, o app mostra a Tela 1 (Início) com a previsão do lugar atual.
4. O usuário vê o momento atual, a previsão por hora e os próximos dias.
5. Opcionalmente, o usuário toca em Buscar, escolhe outro lugar na Tela 2 e volta à Tela 1 com a previsão do novo lugar.

## Diagrama

```mermaid
flowchart TD
    A[Abrir app] --> B{Permissão de localização?}
    B -- Concedida --> C[Tela 1: Início com lugar atual]
    B -- Negada --> D{Há cache?}
    D -- Sim --> C
    D -- Não --> E[Tela 3: Sem permissão ou sem cache]
    E -- Conceder permissão --> B
    E -- Informar manualmente --> F[Tela 2: Buscar lugar]
    C -- Buscar --> F
    F -- Escolher lugar --> C
    F -- Usar localização atual --> B
    C -- Sem conexão --> G[Tela 4: Início offline com cache]
    G -- Conexão volta --> C
```

Fallback em texto: abrir app, verificar permissão. Concedida leva à Tela 1. Negada com cache leva à Tela 1; negada sem cache leva à Tela 3, de onde o usuário concede a permissão (volta à verificação) ou informa o lugar manualmente (Tela 2). Da Tela 1, Buscar leva à Tela 2, e escolher um lugar volta à Tela 1. Sem conexão, a Tela 1 vira a Tela 4 com os dados em cache, e volta ao normal quando a conexão retorna.

## Fluxos Alternativos e de Erro

| Situação | Comportamento | Origem |
|---|---|---|
| Permissão negada, sem cache | Tela 3 com concessão e entrada manual | Q4 |
| Sem conexão, com cache | Tela 4 com dados do cache e data da última atualização | Q3 |
| Sem conexão, sem cache do lugar | Mensagem "Sem conexão e sem dados salvos para este lugar" | Q3, Q4 |
| Busca sem resultado | Mensagem "Nenhum lugar encontrado" | Q1 |
| Falha na consulta à previsão com conexão | Mensagem de erro com ação de tentar novamente | [assumption] |

## Hierarquia de Informação

1. Lugar e data da última atualização (cabeçalho).
2. Momento atual: temperatura, condição e chuva.
3. Previsão por hora.
4. Próximos dias.

## Assumptions & Open Questions

- [assumption] O botão de tentar novamente aparece apenas em falhas de consulta com conexão disponível.
