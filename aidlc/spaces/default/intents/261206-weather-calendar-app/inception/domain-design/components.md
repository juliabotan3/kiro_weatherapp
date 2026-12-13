# Componentes: Aplicativo Android de Previsão do Tempo

## Upstream References

- Requisitos: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md`
- Histórias: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/user-stories/stories.md`
- Práticas da equipe: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/practices-discovery/team-practices.md`

Padrão: MVVM com repositório (Q1). Dados salvos: DataStore, sem banco de dados (Q2).

## Componentes

| ID | Componente | Responsabilidade | Dono das entidades | Requisitos |
|---|---|---|---|---|
| C1 | Telas (Compose) | Mostrar a previsão, a busca, a permissão, o estado vazio e o erro | Nenhuma entidade | FR1, FR2, FR3, FR4, FR5 |
| C2 | PrevisaoViewModel | Estado da tela inicial: carregando, com dados, erro, vazio, sem conexão | Estado da tela | FR1, FR4, FR5 |
| C3 | BuscaViewModel | Estado da busca de lugar: digitação, resultados, vazio, sem conexão | Estado da busca | FR2 |
| C4 | RepositorioPrevisao | Decide entre consultar a Open-Meteo ou usar o cache; atualiza ao abrir com conexão | Previsao, DiaPrevisao, HoraPrevisao | FR1.1, FR1.2, FR4.1 a FR4.5 |
| C5 | RepositorioLugar | Guarda o último lugar consultado e faz a busca de lugar | Lugar | FR2.1, FR2.3, FR3.3 |
| C6 | ClienteOpenMeteo | Fala com a API da Open-Meteo e converte a resposta | Nenhuma (só transporte) | FR1.3 |
| C7 | ArmazenamentoLocal (DataStore) | Guarda a última previsão e o último lugar, com data da atualização | Nenhuma (só persistência) | FR4.1, FR4.3, FR3.3 |
| C8 | ProvedorLocalizacao | Obtém a localização do celular quando a permissão existe e o GPS está ligado | Nenhuma | FR3.1, FR3.5 |

## Entidades e donos

| Entidade | Dono | Campos principais |
|---|---|---|
| Lugar | RepositorioLugar | nome, latitude, longitude |
| Previsao | RepositorioPrevisao | lugar, data e hora da atualização |
| DiaPrevisao | RepositorioPrevisao | data, máxima, mínima, condição, chuva em porcentagem e em milímetros |
| HoraPrevisao | RepositorioPrevisao | hora, temperatura, condição, chuva |

Cada entidade tem um único dono. Os componentes de transporte e persistência (C6, C7, C8) não guardam entidades de negócio.

## Fluxo de dados

1. A tela (C1) pede a previsão ao PrevisaoViewModel (C2).
2. O PrevisaoViewModel pede o lugar atual ao ProvedorLocalizacao (C8), ou o último lugar ao RepositorioLugar (C5).
3. O RepositorioPrevisao (C4) lê o cache no ArmazenamentoLocal (C7). Com conexão, consulta o ClienteOpenMeteo (C6) e salva o resultado.
4. Sem conexão, C4 devolve o cache com a data da atualização. Sem cache, devolve vazio.

## Incremento da agenda (depois do MVP, ordem a confirmar)

Os componentes abaixo não entram no MVP e serão detalhados quando o incremento for planejado:

- ClienteGoogleAgenda (OAuth 2.0, leitura somente leitura).
- RepositorioAgenda (eventos, com cache e data da atualização).
- ResolvedorEndereco (converte o endereço do evento em coordenadas).

## Diagrama

```mermaid
flowchart LR
    Tela[C1 Telas] --> VM[C2 PrevisaoViewModel]
    Tela --> VMB[C3 BuscaViewModel]
    VM --> RP[C4 RepositorioPrevisao]
    VM --> RL[C5 RepositorioLugar]
    VM --> PL[C8 ProvedorLocalizacao]
    VMB --> RL
    RP --> API[C6 ClienteOpenMeteo]
    RP --> ARM[C7 ArmazenamentoLocal]
    RL --> ARM
```

Texto equivalente: a tela fala com os dois ViewModels. O ViewModel da previsão usa o repositório de previsão, o de lugar e o provedor de localização. O de busca usa o repositório de lugar. O repositório de previsão usa a API e o armazenamento. O repositório de lugar usa o armazenamento.

## Assumptions & Open Questions

- [assumption] A escolha da biblioteca de rede (por exemplo, Retrofit ou Ktor) será feita na construção, sem mudar os componentes.
- [assumption] O DataStore guarda a previsão em formato de texto (JSON). A consulta por data é feita em memória. Se o volume crescer, a decisão será revista.
