# Wireframes de Baixa Fidelidade: MVP

## Upstream References

- Declaração de Intenção: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/intent-capture/intent-statement.md` (intent-statement)
- Escopo: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/scope-definition/scope-document.md` (scope-document)
- Backlog: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/scope-definition/intent-backlog.md` (intent-backlog)

## Decisão que amplia o escopo aprovado

A busca de lugar (Tela 2) e a informação manual da localização (Tela 3) entram no MVP. Elas são a alternativa para quem não aceita dar acesso à localização do celular. A etapa de Definição de Escopo previa só a localização atual com cache, então o escopo e o backlog precisam registrar essa inclusão. A escolha de outro lugar para consulta, a qualquer momento, segue valendo (Q1).

## Diretrizes (decisões desta etapa)

- Visual: Material Design 3 padrão, tema claro e escuro seguindo o sistema (Q5).
- Acessibilidade: WCAG 2.1 AA completo (Q6). Cada tela traz uma nota de acessibilidade.
- Os rascunhos cobrem só o MVP (Q7).
- Cada dia mostra temperatura máxima e mínima, condição do tempo (ícone e texto) e probabilidade e volume de chuva (Q2).

## Tela 1: Início (previsão do lugar escolhido)

Tela inicial (Q1, opção C com escolha de outro lugar). Mostra o momento atual e a previsão por hora em destaque, com os próximos dias em seguida. A data da última atualização aparece como texto discreto no topo (Q3).

```
+------------------------------------------+
| [Lugar: São Paulo, SP  v]        [Buscar]|
| Atualizado em 06/12 às 14:30             |
+------------------------------------------+
|                                          |
|        (ícone)  27°C                     |
|        Parcialmente nublado              |
|        Máx 30°  Mín 21°  Chuva 40%       |
|                                          |
+------------------------------------------+
| Por hora                                 |
| [15h][16h][17h][18h][19h][20h] ->        |
| (i) (i)  (i)  (i)  (i)  (i)              |
| 28°  29°  27°  25°  24°  23°             |
+------------------------------------------+
| Próximos dias                            |
| Dom 07  (ícone) Chuva   30°/21° 60% 4mm  |
| Seg 08  (ícone) Nublado 28°/20° 20% 0mm  |
| Ter 09  (ícone) Sol     31°/19°  0% 0mm  |
| ...                                      |
+------------------------------------------+
```

Elementos:

- Seletor de lugar e botão Buscar no topo, para consultar outro lugar (Q1).
- Linha "Atualizado em" com a data e hora da última atualização dos dados (Q3).
- Lista de dias com máxima e mínima, ícone e texto da condição, probabilidade e volume de chuva (Q2).

Acessibilidade: título h1 com o nome do lugar; regiões principais: cabeçalho (seletor e busca) e conteúdo principal (atual, por hora, dias); ponto de entrada do teclado no seletor de lugar. Ícones de condição têm descrição em texto, e a condição nunca depende só de cor ou ícone.

## Tela 2: Buscar outro lugar

```
+------------------------------------------+
| [<]  Buscar lugar                        |
+------------------------------------------+
| [ Digite cidade ou endereço...      (x) ]|
+------------------------------------------+
| (pin) Usar minha localização atual       |
+------------------------------------------+
| Resultados                               |
| São Paulo, SP, Brasil                    |
| São Paulo, Paraguai                      |
| ...                                      |
+------------------------------------------+
| Sem resultados: "Nenhum lugar encontrado"|
+------------------------------------------+
```

Elementos:

- Campo de busca por cidade ou endereço.
- Atalho para voltar à localização atual.
- Estados: carregando, resultados, sem resultados e erro de conexão.

Acessibilidade: título h1 "Buscar lugar"; regiões: cabeçalho e lista de resultados (principal); ponto de entrada do teclado no campo de busca. Resultados são itens focáveis com rótulo completo.

## Tela 3: Sem permissão de localização ou sem cache

Aparece quando a permissão é negada ou quando não há dados em cache (Q4, opção B).

```
+------------------------------------------+
|                                          |
|              (pin)                       |
|   Precisamos da sua localização para     |
|   mostrar a previsão do tempo do local   |
|   onde você está.                        |
|                                          |
|   [ Conceder permissão ]                 |
|                                          |
|   ou                                     |
|   [ Informar localização manualmente ]   |
|                                          |
+------------------------------------------+
```

Elementos:

- Mensagem que explica o motivo da permissão.
- Botão para conceder a permissão.
- Botão que leva à Tela 2 para informar a localização manualmente.

Acessibilidade: título h1 com a mensagem principal; região principal única; ponto de entrada do teclado no botão "Conceder permissão". Botões com área de toque mínima de 48 dp.

## Tela 4: Início offline (dados do cache)

Igual à Tela 1, com o texto de atualização mostrando a data dos dados em cache (Q3, opção A).

```
+------------------------------------------+
| [Lugar: São Paulo, SP  v]        [Buscar]|
| Atualizado em 06/12 às 14:30             |
+------------------------------------------+
| (mesmo conteúdo da Tela 1, com os dados  |
|  da última consulta)                     |
+------------------------------------------+
```

Quando a conexão volta, os dados são atualizados e a data de atualização muda (feasibility Q7). Se o lugar escolhido nunca foi consultado, aparece a mensagem "Sem conexão e sem dados salvos para este lugar".

Acessibilidade: mesma estrutura da Tela 1. A mudança de data de atualização é anunciada a leitores de tela de forma educada, sem tirar o foco do usuário.

## Assumptions & Open Questions

- [assumption] Com a permissão de localização negada e dados em cache, a Tela 1 mostra o último lugar consultado, e o usuário pode conceder a permissão depois pelo seletor de lugar.
- [assumption] A previsão por hora cobre as próximas horas do dia atual; o intervalo exato será definido em Requisitos.
- [assumption] Os valores numéricos dos wireframes são exemplos ilustrativos, não dados reais.
