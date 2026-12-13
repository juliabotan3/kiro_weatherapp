## Review

**Verdict:** READY
**Reviewer:** aidlc-product-lead-agent
**Date:** 2026-12-06T19:38:37Z
**Iteration:** 1
**Verdict Dictated:** no

### Findings

| ID | Severity | Location | Finding | Required action | Status |
|---|---|---|---|---|---|
| R-01 | Major | aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/rough-mockups/wireframes.md > Assumptions & Open Questions (primeira linha); Telas 2 e 3 | A busca de outro lugar e a entrada manual de localização ampliam o MVP aprovado (só localização atual com cache). Isso aparece apenas como a primeira suposição, no fim do documento. As Diretrizes e o corpo das telas tratam as duas funções como definidas. O escopo e o backlog continuam sem elas. O Q1 foi respondido com texto livre ("Other") e o Q4 opção B, e nenhuma pergunta confirmou o impacto no escopo. O arquivo user-flow.md não menciona a ampliação. | Antes de aprovar, decida explicitamente se busca e entrada manual entram no MVP. Se entrarem, registre isso no topo das Diretrizes (e no user-flow) como "amplia o escopo aprovado" e peça a atualização do escopo e do backlog. Se não entrarem, marque as Telas 2 e 3 como incremento posterior. | Resolved (reviewer) |
| R-02 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/rough-mockups/user-flow.md > Fluxos Alternativos e de Erro, linha "Falha na consulta à previsão com conexão" | A linha cita "meta de observabilidade", mas o escopo coloca a observabilidade nos incrementos posteriores, não no MVP. A origem indicada ("Q2") também não trata de erro. | Retire a menção à observabilidade do fluxo do MVP e corrija a origem, ou registre a falha como suposição. | Resolved (reviewer) |
| R-03 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/rough-mockups/wireframes.md > Tela 4 (acessibilidade) | A etapa pede uma nota de acessibilidade por tela com nível de título, regiões principais e ponto de entrada do teclado. A Tela 4 só diz "mesma estrutura da Tela 1". As demais notas são parágrafos longos, não uma linha. | Escreva a nota completa da Tela 4 e reduza as demais a uma linha cada. | Resolved (reviewer) |
| R-04 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/rough-mockups/wireframes.md > Tela 4 e Q3 | A Tela 4 (offline) é idêntica à Tela 1 e só se distingue pela data. O Q3 escolheu apenas o texto discreto (opção A). Para quem lê, não há aviso claro de que os dados podem estar desatualizados, o que pesa para o requisito WCAG 2.1 AA. | Confirme que o texto discreto basta, ou acrescente um aviso de "sem conexão" na Tela 4. | Unresolved |
| R-05 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/rough-mockups/user-flow.md > Diagrama (permissão negada com cache) | Com a permissão negada e cache existente, o fluxo vai direto à Tela 1. Não diz qual lugar é exibido (o último consultado?). O usuário também não tem como conceder a permissão depois, nem na Tela 1. | Indique qual lugar aparece nesse caso e como o usuário concede a permissão mais tarde. | Resolved (reviewer) |
| R-06 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/rough-mockups/wireframes.md > Tela 1 e Tela 2 | Faltam os estados de carregamento e de erro na Tela 1. O seletor de lugar ("v") e o botão Buscar fazem quase a mesma coisa. Não há pergunta sobre dispositivos e formatos de tela, que a etapa prevê. | Defina o estado de carregamento e o de erro da Tela 1, simplifique o cabeçalho e confirme que o alvo é celular Android. | Unresolved |
| R-07 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/rough-mockups/wireframes.md > Diretrizes e notas de acessibilidade | Termos como "h1", "landmarks", "dp", "cache" e "foco" dificultam a leitura por quem não é técnico. A regra da fase de ideação pede leitura por não técnicos. | Troque por linguagem simples ou acrescente um glossário curto. | Unresolved |
| R-08 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/scope-definition/scope-document.md > frase de entrega do MVP (linha 11) e lista de incrementos (item 1, linha 48) | As duas frases ainda dizem que o MVP é só a previsão da localização atual com cache. Isso contradiz a linha 18 do mesmo documento e o item 2b do backlog. | Incluir a busca de lugar e a informação manual da localização nessas duas frases. | New |
| R-09 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/rough-mockups/wireframes.md > Tela 3 e user-flow.md > Diagrama | O botão "Conceder permissão" volta à verificação de permissão. Se o usuário já negou de forma definitiva, o Android não mostra mais o pedido. Não há estado nem texto para esse caso. | Definir o que a Tela 3 mostra após uma negação definitiva, por exemplo um texto que leve às configurações do sistema, ou registrar o caso como questão para Requisitos. | New |
| R-10 | Minor | aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/rough-mockups/wireframes.md > Tela 2 | Um erro de conexão é citado como estado da busca, mas não há texto nem ação de tentar novamente. Não há regra para um lugar escolhido que nunca foi consultado e está sem conexão. | Indicar a mensagem e a ação de repetir na busca, e o comportamento sem conexão para um lugar novo. | New |

> R-01 Reviewer note: Wireframes e fluxo agora declaram a ampliação na seção "Decisão que amplia o escopo aprovado". O item 2b do backlog e o escopo (linha 18) registram a inclusão. Restam duas frases do escopo sem a busca (ver novos achados).

> R-02 Reviewer note: A menção à observabilidade não aparece mais nos rascunhos. O escopo e o backlog a mantêm fora do MVP (incremento 5).

> R-03 Reviewer note: A Tela 4 tem nota de acessibilidade e as notas das demais telas estão mais curtas.

> R-04 Reviewer note: A Tela 4 continua igual à Tela 1, só com o texto de data. Foi uma escolha explícita (Q3, opção A), então pode ser aceita.

> R-05 Reviewer note: A suposição sobre o último lugar consultado com permissão negada e cache está nos rascunhos. O fluxo mostra o caminho pelo seletor de lugar.

> R-06 Reviewer note: A Tela 1 não mostra os estados de carregamento e de erro de consulta. Só o fluxo cita o erro, e o texto da falha não está desenhado. Os dispositivos-alvo continuam sem pergunta.

> R-07 Reviewer note: Os termos "h1", "regiões principais", "dp" e "cache" seguem nas notas de acessibilidade, sem glossário.

### Summary

A decisão de incluir busca e entrada manual no MVP agora está declarada nos rascunhos e registrada no backlog, e isso resolve o ponto principal (R-01). Restam só pontos menores: duas frases do escopo desatualizadas e estados de erro ainda sem desenho. Nenhum deles impede começar os requisitos.
