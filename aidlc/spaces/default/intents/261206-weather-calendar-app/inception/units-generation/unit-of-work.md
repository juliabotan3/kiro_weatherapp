# Unidades de Trabalho: Aplicativo Android de Previsão do Tempo

## Upstream References

- Desenho de componentes: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/components.md`
- Decisões: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/decisions.md`
- Requisitos: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md`
- Histórias: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/user-stories/stories.md`

Divisão por fatia funcional do MVP (Q1). Cada unidade pode ser construída e testada sozinha.

## Unidade 1: Previsão e cache (MVP)

- **Objetivo:** mostrar a previsão do lugar atual, com cache e indicador de atualização.
- **Componentes:** C1 (telas da previsão), C2 (PrevisaoViewModel), C4 (RepositorioPrevisao), C6 (ClienteOpenMeteo), C7 (ArmazenamentoLocal, DataStore), C8 (ProvedorLocalizacao).
- **Histórias:** US1.1, US2.1, US3.1, US4.1 (parte de estado vazio), US6.1, US7.1.
- **Requisitos:** FR1, FR4, FR5, FR3.5.
- **Depende de:** nada. O último lugar consultado fica guardado no armazenamento local (C7), então esta unidade não precisa do repositório de lugar (C5).
- **Pronta quando:** a previsão aparece para a localização atual, funciona sem conexão com cache, e mostra o estado vazio quando não há dados.

## Unidade 2: Busca de lugar e permissão (MVP)

- **Objetivo:** permitir a busca de outro lugar e o caminho para quem não concede a permissão.
- **Componentes:** C1 (telas de busca e permissão), C3 (BuscaViewModel), C5 (RepositorioLugar).
- **Histórias:** US5.1, US8.1, US9.1 (planejamento, depois do MVP), e a parte de busca da US4.1.
- **Requisitos:** FR2, FR3.1 a FR3.4, FR9 (quando entrar).
- **Depende de:** Unidade 1. Esta unidade usa o repositório de previsão (C4) para mostrar a previsão do lugar escolhido.
- **Pronta quando:** a busca encontra lugares, a permissão negada mostra a alternativa, o último lugar consultado aparece quando há cache, e a busca sem conexão mostra o estado vazio (US4.1).

## Incrementos da agenda (depois do MVP, ordem a confirmar)

Não são unidades desta versão e não entram no bloco de unidades. Quando o incremento for planejado, ele vira unidade própria, com seus componentes (ClienteGoogleAgenda, RepositorioAgenda, ResolvedorEndereco), histórias US10.1 a US12.1 e US15.1, e requisitos FR6 a FR8. A consulta para planejar (FR9, US9.1) é uma extensão da Unidade 2, depois do MVP.

## Adiado

- Observabilidade e logs de erro (NFR1 e NFR2, US13.1 e US15.1): fora do MVP nesse momento, por pedido da pessoa.

## Assumptions & Open Questions

- [assumption] A Unidade 2 depende da Unidade 1 e não pode ser construída antes dela.
- [assumption] A ordem dos incrementos da agenda fica para o planejamento de entrega.
