# RAID Log — Aplicativo Android de Previsão do Tempo com Google Agenda

## Upstream References

- Declaração de Intenção: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/intent-capture/intent-statement.md`

## Riscos

| ID | Risco | Probabilidade | Impacto | Resposta | Status |
|---|---|---|---|---|---|
| R-01 | Configuração do Google Cloud (OAuth, SHA-1) incorreta bloqueia integração com Calendar API | Alta | Alto | Mitigar: seguir guia oficial do Google; criar checklist de setup; testar OAuth isoladamente antes de integrar ao app | Aberto |
| R-02 | Usuário nega permissão de localização no Android | Média | Médio | Mitigar: implementar UX que explica a necessidade; fallback para localização digitada manualmente no evento | Aberto |
| R-03 | Falha na geocodificação do endereço textual do evento (endereço ambíguo, fora do Brasil, não reconhecido) | Média | Médio | Mitigar: tratamento de erro com mensagem clara; fallback para localização GPS do dispositivo quando geocodificação falha | Aberto |
| R-04 | Dados de agenda/localização armazenados inadequadamente ferem LGPD | Média | Alto | Mitigar: dados persistidos apenas no Room Database local do dispositivo; nenhum backend próprio; implementar política de privacidade | Aberto |
| R-05 | Open-Meteo API fora do ar ou com latência alta | Baixa | Médio | Aceitar: exibir dados em cache com aviso de desatualização; mensagem de erro clara quando offline e cache vazio | Aberto |

## Suposições

| ID | Suposição | Consequência se falsa | Status |
|---|---|---|---|
| A-01 | A API Open-Meteo suporta consultas por coordenadas geográficas (lat/long) com previsão para até 2 semanas | Se falsa: seria necessário avaliar alternativas de API gratuita (OpenWeatherMap, WeatherAPI) | Confirmada — suportado pela documentação pública da Open-Meteo |
| A-02 | O campo `location` dos eventos do Google Calendar retorna o endereço textual do evento | Se falsa: não seria possível obter o local do evento via API; seria necessário fallback para GPS em todos os casos | A confirmar — depende de teste com Calendar API |
| A-03 | O Android Geocoder consegue converter endereços textuais brasileiros em coordenadas geográficas de forma confiável | Se falsa: seria necessário integrar uma API de geocodificação externa (ex.: Google Maps Geocoding API — com custo) | A confirmar — testar com endereços reais |
| A-04 | O app não precisará de backend próprio — toda persistência é local via Room Database | Se falsa (ex.: requisito de sincronização entre dispositivos surgir): seria necessário repensar a arquitetura | Confirmada pela intenção declarada |
| A-05 | OAuth em modo "não verificado" no Google Cloud é suficiente para distribuição acadêmica limitada | Se falsa (ex.: avaliadores forem adicionados como usuários de teste): requereria verificação do app — processo de semanas | Aceitável para o escopo atual |

## Problemas Identificados

| ID | Problema | Impacto | Ação | Status |
|---|---|---|---|---|
| I-01 | Projeto Google Cloud ainda não configurado — pré-requisito técnico bloqueante para a funcionalidade de agenda | Bloqueia desenvolvimento da integração Calendar | Ação: configurar Google Cloud Console antes de iniciar a fase de construção da funcionalidade de agenda | Aberto |

## Dependências

| ID | Dependência | Tipo | Dono | Status |
|---|---|---|---|---|
| D-01 | Google Cloud Console — projeto criado com Calendar API habilitada e OAuth configurado | Externa / Técnica | Desenvolvedor | Pendente |
| D-02 | Google Play Services instalado no dispositivo de teste (necessário para FusedLocationProviderClient e Google Sign-In) | Externa / Runtime | Dispositivo/emulador | Verificar no ambiente de desenvolvimento |
| D-03 | Open-Meteo API disponível publicamente sem autenticação | Externa / Serviço | Open-Meteo | Estável — sem ação necessária |
| D-04 | Android Studio configurado com minSdkVersion 31 e targetSdkVersion atualizado | Interna / Ferramental | Desenvolvedor | A configurar no início do projeto |

## Assumptions & Open Questions

None.
