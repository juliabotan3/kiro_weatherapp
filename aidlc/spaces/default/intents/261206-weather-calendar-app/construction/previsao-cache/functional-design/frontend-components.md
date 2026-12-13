# Componentes de tela: previsao-cache

## Upstream References

- Especificação funcional: `aidlc/spaces/default/intents/261206-weather-calendar-app/construction/previsao-cache/functional-design/functional-spec.md`
- Mockups: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/refined-mockups/mockups.md`

| Componente | Tela | Dados | Observação |
|---|---|---|---|
| PrevisaoAtualCard | Início | PrevisaoAtual | Temperatura em destaque, condição e chuva |
| HorasScroll | Início | HoraPrevisao[] | Da hora atual até o fim do dia |
| DiasLista | Início | DiaPrevisao[16] | Uma linha por dia |
| EtiquetaAtualizado | Início | atualizadaEm | Canto superior direito, texto curto |
| EstadoVazio | Início | nenhum | Mensagem e botão "Buscar um lugar" |
| EstadoErro | Início | nenhum | "erro ao carregar os dados" e "tentar novamente" |
| Carregando | Início | nenhum | Indicador circular com rótulo para leitor de tela |

## Assumptions & Open Questions

- [assumption] Os nomes dos componentes seguem o Jetpack Compose e serão confirmados na construção.
