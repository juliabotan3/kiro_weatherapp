# Intent Capture & Framing — Perguntas

## Sources

- [desc] Initial description: "criar um aplicativo android para visualização da previsão do tempo, usando a API Open-Meteo, o aplicativo também deve permitir que o usuário conecte sua agenda do Google (autenticando via oauth do Google) e consiga listar a previsão do tempo para os eventos agendados considerndo o local do endereço do evento, se não houver endereço especificado no evento da agenda, considerar a localização atual do celular como referência"
- [scope] Workflow-selected scope: `feature`.

---

## Q1. [Produto] Qual é o problema de negócio ou necessidade do usuário que este aplicativo resolve?

Descreva o problema central que motiva a criação deste aplicativo Android de previsão do tempo com integração à Google Agenda.

A. O usuário não sabe se o clima vai favorecer atividades externas previstas na agenda, causando planejamento ruim
B. O usuário precisa consultar múltiplos aplicativos (clima + agenda) para planejar seus compromissos
C. O usuário quer tomar decisões de vestuário e transporte com base na previsão do tempo para cada compromisso específico
D. O usuário precisa de alertas antecipados de clima adverso para eventos já agendados, para poder reagendar ou se preparar
E. Mais de um dos itens acima (especifique na opção Outro)
X. Other (please specify)

[Answer]: X. Other — Combinação de A, B, C e D. O A para planejamento de novos compromissos; B, C e D para preparação para compromissos já agendados (consultar o clima integrado, decidir vestuário/transporte e receber alertas antecipados). Ambos os casos de uso são importantes para o projeto.

---

## Q2. [Produto] Quem é o usuário-alvo principal deste aplicativo?

A. Qualquer pessoa com smartphone Android que usa o Google Calendar regularmente
B. Profissionais que têm muitas reuniões e compromissos externos (vendedores, consultores, prestadores de serviço)
C. Pessoas que praticam atividades ao ar livre e precisam planejar conforme o clima (atletas, caminhantes, etc.)
D. Usuários empresariais que precisam coordenar eventos e atividades de equipe considerando o clima
E. Estudantes e trabalhadores em geral com rotina de deslocamentos
X. Other (please specify)

[Answer]: A. Qualquer pessoa com smartphone Android que usa o Google Calendar regularmente

---

## Q3. [Produto] Como o sucesso deste aplicativo será medido? Quais métricas importam?

A. Número de downloads e usuários ativos diários
B. Retenção de usuários: percentual que volta a usar o app após a primeira semana
C. Satisfação do usuário (avaliações na loja, feedback direto)
D. Engajamento com a funcionalidade de integração à agenda (percentual de usuários que conectam o Google Calendar)
E. Combinação de métricas de uso + satisfação (descreva na opção Outro)
X. Other (please specify)

[Answer]: E. Combinação de métricas de uso + satisfação

---

## Q4. [Produto] Qual é o gatilho para esta iniciativa agora?

A. Necessidade pessoal/acadêmica — projeto de curso, portfólio, aprendizado de desenvolvimento Android
B. Oportunidade de mercado identificada — lacuna entre aplicativos de clima e agenda existentes
C. Solicitação específica de um cliente ou organização
D. Prova de conceito para funcionalidades a serem incorporadas em um produto maior
E. Outro gatilho (especifique)
X. Other (please specify)

[Answer]: A. Necessidade pessoal/acadêmica — projeto de curso, portfólio, aprendizado de desenvolvimento Android

---

## Q5. [Produto] O que esta primeira versão do aplicativo NÃO deve fazer?

Considerando que o escopo já escolhido é `feature` (ciclo completo de uma nova funcionalidade), quais funcionalidades devem ficar de fora desta primeira versão?

A. Sem suporte a outras agendas além do Google (Outlook, Apple Calendar, etc.)
B. Sem notificações push ou alertas proativos de clima para eventos
C. Sem personalização avançada de UI/temas
D. Sem suporte a múltiplas contas Google ao mesmo tempo
E. Combinação de exclusões acima (descreva na opção Outro)
X. Other (please specify)

[Answer]: E. Combinação de A, B, C e D — sem suporte a outras agendas além do Google, sem notificações push, sem personalização avançada de UI/temas, sem múltiplas contas Google simultâneas

---

## Q6. [Produto] Quais são os principais stakeholders deste projeto e o que cada um prioriza?

A. Apenas o próprio desenvolvedor/estudante — sem outros stakeholders
B. Desenvolvedor + professor/avaliador (contexto acadêmico) — foco em boas práticas e completude técnica
C. Desenvolvedor + potenciais usuários finais (amigos, colegas testando o app) — foco em usabilidade
D. Desenvolvedor + cliente/empresa — foco em entrega e valor de negócio
E. Outro perfil de stakeholders (descreva)
X. Other (please specify)

[Answer]: B. Desenvolvedor + professor/avaliador (contexto acadêmico) — foco em boas práticas e completude técnica

---

## Q7. [Produto] Quem toma as decisões de escopo e prioridade neste projeto?

A. O próprio desenvolvedor/estudante, de forma autônoma
B. O desenvolvedor, com validação de um professor ou orientador
C. O desenvolvedor, com feedback de usuários piloto
D. Um cliente ou patrocinador do projeto
E. Decisão compartilhada entre múltiplas partes
X. Other (please specify)

[Answer]: A. O próprio desenvolvedor/estudante, de forma autônoma

---

## Q8. [Produto] Há algum requisito de comunicação ou cadência de reporte para este projeto?

A. Não há — projeto individual sem relatórios formais
B. Entregas pontuais para avaliação acadêmica em datas definidas
C. Atualizações periódicas para um cliente ou gestor
D. Demonstrações para usuários/testadores ao longo do desenvolvimento
E. Outro formato de comunicação (descreva)
X. Other (please specify)

[Answer]: A. Não há — projeto individual sem relatórios formais

## Assumption Confirmation

- O aplicativo é voltado principalmente para o mercado consumidor (B2C), não corporativo.
- A API Open-Meteo será usada sem autenticação (plano gratuito), conforme descrito na solicitação inicial.
- O idioma principal da interface do aplicativo será português brasileiro, dado o contexto da solicitação.
- A abordagem de plataforma foi definida: Android Nativo com Kotlin e Jetpack Compose.
- "Localização atual do celular" implica uso do GPS/provedor de localização do Android com permissão do usuário.

A. Accept assumptions
B. Convert to follow-up questions

[Answer]: A. Accept assumptions

## Assumptions & Open Questions

- [assumption] O aplicativo é voltado principalmente para o mercado consumidor (B2C), não corporativo.
- [assumption] A API Open-Meteo será usada sem autenticação (plano gratuito), conforme descrito na solicitação inicial.
- [assumption] O idioma principal da interface do aplicativo será português brasileiro, dado o contexto da solicitação.
- [assumption] A abordagem de plataforma foi definida: Android Nativo com Kotlin e Jetpack Compose.
- [assumption] "Localização atual do celular" implica uso do GPS/provedor de localização do Android com permissão do usuário.

---

## Q9. [Arquitetura] Qual abordagem de stack técnica prefere para este projeto?

A. Android Nativo com Kotlin (Jetpack Compose para UI)
B. Flutter com Dart
C. React Native com TypeScript
D. Android Nativo com Java
E. Outra abordagem
X. Other (please specify)

[Answer]: A. Android Nativo com Kotlin e Jetpack Compose

---

## Consolidated Summary Confirmation

Does this all look correct before I generate the artifact?

- Looks correct
- Request changes

[Answer]: Looks correct
