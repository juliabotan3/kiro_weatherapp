# Decisões de tecnologia: previsao-cache

## Upstream References

- Práticas da equipe: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/practices-discovery/team-practices.md`
- Decisões de desenho: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/decisions.md`

| Escolha | Decisão | Motivo |
|---|---|---|
| Linguagem e interface | Kotlin com Jetpack Compose | Stack escolhida na captura de intenção |
| Arquitetura | MVVM com repositório | Q1 do desenho de domínio |
| Armazenamento local | DataStore | Q2 do desenho de domínio |
| Testes | BDD, com cenários antes do código | Prática da equipe |
| Qualidade | ktlint e detekt | Prática da equipe |
| Cobertura | 80% das linhas | NFR11 |

## Assumptions & Open Questions

- [assumption] A biblioteca de rede (por exemplo, Retrofit ou Ktor) será escolhida no início da construção.

