# Registro de Restrições — Aplicativo Android de Previsão do Tempo com Google Agenda

## Upstream References

- Declaração de Intenção: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/intent-capture/intent-statement.md`

## Restrições Técnicas

| ID | Restrição | Tipo | Impacto | Source |
|---|---|---|---|---|
| CT-01 | minSdkVersion: Android 12 (API 31) — dispositivos mais antigos não são suportados | Técnica | O app não instalará em dispositivos com Android < 12 | [Q1-feasibility] |
| CT-02 | Projeto no Google Cloud Console com Calendar API e OAuth 2.0 ainda não configurado — pré-requisito obrigatório antes de qualquer implementação de integração com agenda | Técnica / Dependência | Bloqueia o desenvolvimento da funcionalidade de agenda até que seja resolvido | [Q2-feasibility] |
| CT-03 | Permissões de localização em tempo de execução obrigatórias (ACCESS_FINE_LOCATION / ACCESS_COARSE_LOCATION) — o usuário pode negar | Técnica | Requer tratamento de fallback; sem localização, o app não pode inferir o local do evento automaticamente | [desc] |
| CT-04 | Google Calendar API requer que o campo `location` seja preenchido pelo usuário no evento; campo opcional e frequentemente vazio | Técnica | Para eventos sem endereço, o app deve recorrer à localização GPS do dispositivo | [desc] |
| CT-05 | Open-Meteo API aceita apenas coordenadas geográficas (lat/long) — endereços textuais dos eventos precisam ser convertidos via geocodificação | Técnica | Requer uso do Android Geocoder (ou API de geocodificação alternativa) com tratamento de erros de resolução | [assumption] |
| CT-06 | App distribuído apenas via APK ou Firebase App Distribution — não publicado na Play Store | Técnica / Distribuição | Requer instalação manual ou convite via Firebase; usuários externos não encontram o app organicamente | [Q5-feasibility] |

## Restrições Organizacionais

| ID | Restrição | Tipo | Impacto | Source |
|---|---|---|---|---|
| CO-01 | Desenvolvedor individual — sem equipe paralela | Organizacional | Entregas sequenciais; sem paralelismo de desenvolvimento | [Q4-feasibility] |
| CO-02 | Sem prazo fixo — ritmo autônomo | Organizacional | Flexibilidade total de cronograma; nenhuma restrição de entrega | [Q3-feasibility] |

## Restrições Regulatórias / Privacidade

| ID | Restrição | Tipo | Impacto | Source |
|---|---|---|---|---|
| CR-01 | LGPD (Lei 13.709/2018): dados de localização e dados de agenda são dados pessoais — requerem consentimento explícito do titular, finalidade declarada e não podem ser compartilhados sem autorização | Regulatória | Necessário implementar política de privacidade, tela de consentimento e garantir que nenhum dado pessoal seja enviado a servidores além das APIs oficiais | [Q6-feasibility] |
| CR-02 | Políticas de uso da Google Calendar API: dados acessados via OAuth devem ser usados apenas para a finalidade declarada na tela de consentimento; não podem ser armazenados em servidores de terceiros sem autorização explícita do usuário | Regulatória | O cache de dados de agenda deve ser local no dispositivo (Room Database) — nunca em backend próprio | [Q6-feasibility] |
| CR-03 | Tela de consentimento OAuth do Google: o app será classificado como "não verificado" em ambiente de desenvolvimento — apenas usuários de teste adicionados manualmente no Google Cloud Console poderão autenticar | Regulatória / Técnica | Para distribuição acadêmica limitada, isso é aceitável; para uso mais amplo, seria necessário passar pelo processo de verificação do Google | [Q2-feasibility][Q5-feasibility] |

## Assumptions & Open Questions

None.
