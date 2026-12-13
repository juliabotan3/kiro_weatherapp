# Viabilidade e Restrições — Perguntas

## Sources

- [desc] Initial description: "criar um aplicativo android para visualização da previsão do tempo, usando a API Open-Meteo, o aplicativo também deve permitir que o usuário conecte sua agenda do Google (autenticando via oauth do Google) e consiga listar a previsão do tempo para os eventos agendados considerndo o local do endereço do evento, se não houver endereço especificado no evento da agenda, considerar a localização atual do celular como referência"
- [scope] Workflow-selected scope: `feature`.

---

## Q1. [Arquitetura] Qual é a versão mínima do Android (minSdkVersion) a ser suportada?

A versão mínima afeta quais APIs do Android estão disponíveis (localização, permissões em tempo de execução, etc.) e o tamanho do público alcançável.

A. Android 8.0 (API 26) — cobre cerca de 95%+ dos dispositivos Android ativos em 2024
B. Android 10 (API 29) — permite uso de APIs de localização mais recentes e seguras; cobre cerca de 85%+ dos dispositivos
C. Android 12 (API 31) — mais recursos modernos, mas cobre menos dispositivos
D. Android 13 (API 33) — máximo de modernidade, mas menor compatibilidade
E. Sem preferência definida — usar o padrão recomendado pelo Android Studio
X. Other (please specify)

[Answer]: C. Android 12 (API 31) — mais recursos modernos, mas cobre menos dispositivos

---

## Q2. [Arquitetura] O desenvolvedor já tem ou tem acesso a uma conta Google Cloud com um projeto configurado para usar a Google Calendar API e OAuth 2.0?

A integração com Google Calendar exige um projeto no Google Cloud Console com OAuth 2.0 habilitado, chaves de API e consentimento OAuth configurados.

A. Sim, já tenho um projeto Google Cloud configurado com Calendar API habilitada
B. Não, ainda preciso criar e configurar o projeto no Google Cloud Console
C. Tenho conta Google Cloud mas ainda não configurei a Calendar API
D. Não sei — precisarei verificar
X. Other (please specify)

[Answer]: B. Não, ainda preciso criar e configurar o projeto no Google Cloud Console

---

## Q3. [Arquitetura] Existem restrições de prazo ou cronograma para a entrega deste projeto?

A. Não — projeto pessoal sem prazo definido
B. Sim — prazo acadêmico fixo (ex.: semestre, TCC, disciplina)
C. Sim — prazo profissional/laboral definido
D. Meta informal — quero concluir em N semanas mas sem compromisso formal
X. Other (please specify)

[Answer]: A. Não — projeto pessoal sem prazo definido

---

## Q4. [Arquitetura] O desenvolvedor tem experiência prévia com desenvolvimento Android em Kotlin?

Já confirmamos que a stack será Android Nativo + Kotlin + Jetpack Compose. Esta pergunta ajuda a calibrar os riscos técnicos da entrega.

A. Sim, experiência sólida com Android/Kotlin e Jetpack Compose
B. Sim, experiência com Android/Kotlin mas sem Jetpack Compose (usando Views/XML)
C. Experiência básica/limitada com Android — ainda aprendendo
D. Sem experiência em Android — desenvolvedor com experiência em outras plataformas
E. Sem experiência em desenvolvimento móvel
X. Other (please specify)

[Answer]: A. Sim, experiência sólida com Android/Kotlin e Jetpack Compose

---

## Q5. [Arquitetura] Como o aplicativo será distribuído/instalado?

A. Apenas para uso pessoal — instalação via APK diretamente no dispositivo (sideload)
B. Distribuição limitada — para colegas/professores avaliarem (APK ou Firebase App Distribution)
C. Publicação na Google Play Store (requer conta de desenvolvedor Google Play — taxa única de $25)
D. Publicação futura na Play Store, mas no momento apenas uso pessoal/acadêmico
X. Other (please specify)

[Answer]: B. Distribuição limitada — para colegas/professores avaliarem (APK ou Firebase App Distribution)

---

## Q6. [Arquitetura] Existem requisitos de privacidade ou proteção de dados a considerar?

O app acessará dados de agenda (eventos, locais, horários) e localização GPS do usuário — dados sensíveis que requerem cuidados com privacidade.

A. Sem requisitos formais além das boas práticas padrão — projeto acadêmico/pessoal
B. Deve seguir a LGPD (Lei Geral de Proteção de Dados — Brasil) por ser um produto potencialmente público
C. Apenas as políticas do Google para uso da Calendar API e OAuth precisam ser respeitadas
D. Combinação de B e C — tanto LGPD quanto políticas do Google
X. Other (please specify)

[Answer]: D. Combinação de B e C — tanto LGPD quanto políticas do Google

---

## Q7. [Arquitetura] O aplicativo precisa funcionar offline (sem conexão à internet)?

A. Não — o app requer conexão para buscar previsão do tempo e dados da agenda; exibir erro quando offline é suficiente
B. Sim — deve cachear a última previsão conhecida e exibi-la quando offline
C. Parcialmente — a agenda pode ficar em cache local, mas a previsão do tempo requer conexão
D. Sem definição ainda
X. Other (please specify)

[Answer]: B. Sim — cache completo de agenda e previsão do tempo: dados previamente consultados (ex.: próximas 2 semanas) ficam armazenados localmente com indicador de data/hora da última atualização; exibidos quando offline e atualizados automaticamente quando a conexão for restaurada

## Assumptions & Open Questions

- [assumption] A API Open-Meteo será usada sem autenticação (plano gratuito), conforme descrito na solicitação inicial.
- [assumption] A autenticação Google OAuth será implementada usando a biblioteca oficial do Google (Google Sign-In for Android / Google Identity Services).
- [assumption] O acesso à localização do dispositivo usará as APIs de localização do Android (FusedLocationProviderClient via Google Play Services).
- [assumption] Não há requisitos de conformidade regulatória além das políticas de uso das APIs do Google e boas práticas de privacidade.

---

## Consolidated Summary Confirmation

Does this all look correct before I generate the artifact?

- Looks correct
- Request changes

[Answer]: Looks correct
