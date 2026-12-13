# Avaliação de Viabilidade — Aplicativo Android de Previsão do Tempo com Google Agenda

## Upstream References

- Declaração de Intenção: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/intent-capture/intent-statement.md`

## Sumário Executivo

O projeto é **tecnicamente viável**. As integrações propostas (Open-Meteo API, Google Calendar API via OAuth 2.0, localização Android) são bem documentadas e estão disponíveis gratuitamente ou com custo mínimo. O desenvolvedor possui experiência sólida com Android/Kotlin/Jetpack Compose, o que reduz o risco de execução. Os principais riscos residem na configuração inicial do Google Cloud (pré-requisito técnico) e nos requisitos de conformidade com LGPD e políticas do Google.

## Avaliação Técnica por Integração

### 1. API Open-Meteo (Previsão do Tempo)

- **Viabilidade:** Alta
- **Modelo de uso:** REST API gratuita, sem autenticação, sem limite de requisições para uso não comercial [Q1-feasibility]
- **Dados disponíveis:** Temperatura, precipitação, vento, umidade, condição do tempo — para até 16 dias de previsão
- **Risco:** Baixo — API pública estável, documentação completa, sem dependência de chaves secretas

### 2. Google Calendar API + OAuth 2.0

- **Viabilidade:** Alta, com pré-requisito técnico a ser cumprido
- **Pré-requisito crítico:** Configuração de projeto no Google Cloud Console com Calendar API habilitada e OAuth 2.0 configurado (ainda não realizado — Q2-feasibility)
- **Passos necessários:** Criar projeto no Google Cloud Console → Habilitar Google Calendar API → Configurar tela de consentimento OAuth → Criar credenciais OAuth (Client ID para Android) → Registrar SHA-1 do app de debug e release
- **Risco:** Médio — a configuração inicial tem complexidade moderada; após configurada, a integração é estável

### 3. Localização do Dispositivo Android

- **Viabilidade:** Alta
- **Abordagem:** FusedLocationProviderClient (Google Play Services) para obter coordenadas GPS/rede com permissão do usuário
- **Permissões Android necessárias:** `ACCESS_FINE_LOCATION` e/ou `ACCESS_COARSE_LOCATION` (runtime permission, obrigatório desde Android 6.0)
- **minSdkVersion escolhida:** Android 12 (API 31) — o `FusedLocationProviderClient` está disponível desde API 11; sem restrições específicas para API 31 [Q1-feasibility]
- **Risco:** Baixo — API madura, bem documentada

### 4. Cache Local (Offline)

- **Viabilidade:** Alta
- **Abordagem:** Room Database (Jetpack) para persistência local de eventos da agenda e previsões do tempo consultadas
- **Comportamento:** Dados consultados (agenda + previsão para até 2 semanas) ficam armazenados com timestamp de última atualização; exibidos quando offline; sincronizados automaticamente ao reconectar [Q7-feasibility]
- **Risco:** Baixo — Room é biblioteca padrão do ecossistema Android/Jetpack

## Viabilidade Organizacional

- **Equipe:** Desenvolvedor individual com experiência sólida na stack escolhida [Q4-feasibility]
- **Prazo:** Sem restrição — projeto pessoal/acadêmico com ritmo autônomo [Q3-feasibility]
- **Distribuição:** APK ou Firebase App Distribution — sem complexidade de publicação na Play Store [Q5-feasibility]
- **Custo:** Sem custo operacional significativo — todas as APIs são gratuitas para o volume de uso esperado

## Riscos Identificados

| ID | Risco | Probabilidade | Impacto | Mitigação |
|---|---|---|---|---|
| R1 | Configuração do Google Cloud Console mal-feita (OAuth, SHA-1 errado) bloqueia integração com Calendar | Alta (pré-requisito não iniciado) | Alto | Seguir guia oficial do Google; testar OAuth isoladamente antes de integrar ao app |
| R2 | Usuário nega permissão de localização | Média | Médio | Fallback para entrada manual de localização no evento; UX que explica por que a permissão é necessária |
| R3 | Eventos do Google Calendar sem endereço definido e localização GPS indisponível | Média | Baixo | Exibir mensagem de aviso ao usuário; permitir editar o local do evento diretamente no app |
| R4 | Limite de rate da Open-Meteo API atingido em uso intenso | Baixa | Baixo | Cache local reduz requisições; exibir dados em cache com aviso de desatualização |
| R5 | Requisitos LGPD não atendidos (dados de localização e agenda) | Média | Alto | Implementar política de privacidade, consentimento explícito do usuário, e não persistir dados em servidores externos |

## Assumptions & Open Questions

- [assumption] A API Open-Meteo suporta coordenadas geográficas (latitude/longitude) como entrada para buscar previsão do tempo no local do evento.
- [assumption] O Google Calendar API retorna o campo `location` dos eventos — campo opcional preenchido pelo usuário na criação do evento.
- [assumption] O app usará geocodificação reversa (Android Geocoder API) para converter o endereço textual do evento em coordenadas geográficas para consulta à Open-Meteo.
- [assumption] Dados de agenda e previsão do tempo **não serão enviados a servidores externos além das APIs oficiais** (Google Calendar API e Open-Meteo), atendendo aos requisitos básicos de privacidade.
