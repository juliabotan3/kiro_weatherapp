# Especificação de Interação: MVP

## Upstream References

- Mockups: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/refined-mockups/mockups.md`
- Histórias: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/user-stories/stories.md`

## Estados da tela inicial

| Estado | Quando acontece | O que o usuário vê | Histórias |
|---|---|---|---|
| Carregando | Consulta em andamento | Indicador de carregamento | US7.1 |
| Com dados | Consulta concluída | Previsão do lugar, etiqueta "Atualizado" | US1.1 |
| Erro | Consulta passa de 3 segundos ou falha com conexão | "erro ao carregar os dados" e "tentar novamente" | US7.1 |
| Sem conexão com cache | Sem conexão e há dados salvos | Último lugar consultado, com "Atualizado em" com data e hora | US3.1 |
| Permissão negada com cache | Permissão negada e há dados salvos | Último lugar consultado, com botão "Conceder permissão" no topo | US5.1 |
| Estado vazio | Sem conexão e sem cache, ou GPS desligado sem cache | Tela de estado vazio | US4.1, US6.1 |
| Permissão negada | Permissão negada | Tela da permissão com as duas opções | US5.1 |

## Ações e resultados

- **Tocar em "Buscar":** abre a tela de busca. Volta à tela inicial ao escolher um lugar (US8.1).
- **Tocar em "tentar novamente":** refaz a consulta e mostra o estado de carregamento (US7.1).
- **Tocar em "Conceder permissão":** abre a mensagem padrão do Android. Se negada de forma definitiva, abre as configurações (US5.1).
- **Tocar em "usar localização atual":** na busca, volta à previsão do lugar atual (US8.1).

## Regras de tempo

- Carregamento: após 3 segundos sem resposta, o estado vai para Erro (FR5.1).
- Atualização: ao abrir com conexão (FR4.2). Ao voltar a conexão, atualiza sozinho (FR4.4).

## Assumptions & Open Questions

- [assumption] O tempo máximo de resposta para contar como sucesso (NFR1) continua pendente, e não muda este comportamento.
