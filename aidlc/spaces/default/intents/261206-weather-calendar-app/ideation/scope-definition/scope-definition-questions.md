# Definição de Escopo — Perguntas

## Q1. [Produto] Qual é o escopo mínimo viável (MVP) que já entrega valor?

Define o que precisa funcionar de ponta a ponta na primeira entrega.

A. Previsão do tempo da localização atual (sem agenda)
B. Previsão da localização atual + login Google + lista de eventos com a previsão de cada um
C. Item B + planejamento de novos compromissos (consultar previsão de uma data/local qualquer)
D. Item C + cache offline completo
X. Other (please specify)

[Answer]: X. Other: previsão do tempo da localização atual + cache da previsão

---

## Q2. [Produto] Quais capacidades são obrigatórias (must-have) nesta versão?

(select all that apply)

A. Tela de previsão do tempo atual e dos próximos dias (localização atual)
B. Login com Google (OAuth) e leitura de eventos da agenda
C. Previsão por evento usando o endereço do evento (com geocodificação)
D. Fallback para a localização atual do celular quando o evento não tem endereço
E. Consulta de previsão para planejamento de novos compromissos (data/local escolhidos pelo usuário)
F. Cache offline de agenda e previsão com indicador de última atualização
G. Observabilidade (taxa de sucesso acima de 99% nas consultas à Open-Meteo e à agenda)
X. Other (please specify)

[Answer]: A. Tela de previsão do tempo atual e dos próximos dias (localização atual)

---

## Q3. [Produto] Como tratar as demais capacidades (login Google e leitura da agenda, previsão por evento, fallback de localização, planejamento de novos compromissos, observabilidade), que não ficaram como obrigatórias na primeira versão (Q1 e Q2)?

O pedido original inclui a integração com a Google Agenda. Esta pergunta define se ela é um incremento posterior ou sai do projeto.

A. Incrementos posteriores dentro deste projeto, entregues depois do MVP
B. Fora do escopo deste projeto
C. Parte delas entra já nesta versão (indique quais)
X. Other (please specify)

[Answer]: A. Incrementos posteriores dentro deste projeto, entregues depois do MVP

[Answer]:

---

## Q4. [Produto] Qual janela de eventos o app deve listar com previsão?

A previsão da Open-Meteo cobre até 16 dias; eventos além disso ficam sem previsão.

A. Próximos 7 dias
B. Próximos 14 dias
C. Até 16 dias (limite da Open-Meteo), avisando que eventos além disso não têm previsão
D. O usuário escolhe o intervalo
X. Other (please specify)

[Answer]: C. Até 16 dias (limite da Open-Meteo), avisando que eventos além disso não têm previsão

[Answer]:

---

## Q5. [Produto] Quais agendas do Google o app deve ler?

A. Apenas a agenda principal do usuário
B. Todas as agendas da conta, com o usuário podendo escolher quais exibir
C. Todas as agendas da conta, sem escolha
X. Other (please specify)

[Answer]: B. Todas as agendas da conta, com o usuário podendo escolher quais exibir

[Answer]:

---

## Q6. [Produto] Qual é a preferência de sequenciamento do desenvolvimento?

A. Risco primeiro — começar pela integração OAuth/Google Calendar, que é a de maior risco (R-01)
B. Valor primeiro — começar pela previsão do tempo e depois a agenda
C. Dependência primeiro — base de dados/cache, depois integrações, depois telas
X. Other (please specify)

[Answer]: A. Risco primeiro — começar pela integração OAuth/Google Calendar, que é a de maior risco (R-01), nos incrementos após o MVP

---

## Consolidated Summary Confirmation

Does this all look correct before I generate the artifact?

- Looks correct
- Request changes

[Answer]: Looks correct
