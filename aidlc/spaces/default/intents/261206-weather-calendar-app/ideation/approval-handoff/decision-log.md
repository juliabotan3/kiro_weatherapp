# Registro de Decisões: Ideação

## Captura de Intenção

- Problema: combinação de planejar novos compromissos e preparar compromissos já agendados.
- Cliente: qualquer pessoa com Android que usa o Google Calendar.
- Métricas: observabilidade com taxa de sucesso acima de 99% (projeto interno).
- Gatilho: projeto acadêmico e de portfólio.
- Fora do escopo: outras agendas, notificações push, personalização de UI e múltiplas contas Google.
- Stakeholders: desenvolvedor e professor/avaliador. Decisões de escopo: desenvolvedor, de forma autônoma.
- Suposição B2C aceita. Stack: Android nativo com Kotlin e Jetpack Compose.

## Viabilidade e Restrições

- Android 12 (API 31) como mínimo.
- Google Cloud ainda não configurado (pré-requisito).
- Sem prazo fixo. Desenvolvedor com experiência sólida em Android, Kotlin e Compose.
- Distribuição por APK ou Firebase App Distribution.
- LGPD e políticas do Google para Calendar API e OAuth.
- Cache completo de agenda e previsão, com indicador de última atualização e sincronização ao reconectar.

## Escopo

- MVP: previsão da localização atual com cache, mais busca de lugar e informação manual da localização.
- Incrementos depois do MVP, na ordem risco primeiro.
- Janela de eventos: até 16 dias. Agendas: todas, com escolha do usuário.

## Equipe

- Etapa de formação de equipe pulada: projeto de desenvolvedor único.

## Rascunhos de Telas

- Tela inicial: previsão atual e por hora em destaque, com busca de outro lugar.
- Dados por dia: máxima e mínima, condição do tempo e chuva.
- Atualização do cache: texto discreto no topo.
- Sem permissão ou sem cache: mensagem com concessão da permissão e entrada manual.
- Visual: Material Design 3 com tema claro e escuro. Acessibilidade: WCAG 2.1 AA.
- Os rascunhos cobrem só o MVP.

## Pesquisa de Mercado

- Etapa pulada: projeto interno, sem posicionamento externo de mercado.

## Aprovação e Entrega

- Recomendação: seguir (go) para a fase de Inception.
- Riscos críticos aceitos, incluindo a configuração pendente do Google Cloud.
- Rascunhos refletem a visão do app.
