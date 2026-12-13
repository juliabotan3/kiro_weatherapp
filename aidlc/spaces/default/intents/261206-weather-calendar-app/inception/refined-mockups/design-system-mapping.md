# Mapeamento para o Sistema de Design: Material Design 3

## Upstream References

- Mockups: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/refined-mockups/mockups.md`

## Componentes

| Elemento da tela | Componente Material 3 | Observação |
|---|---|---|
| Seletor de lugar | Barra superior (Top app bar) com menu | Tocável, área mínima de 48 dp |
| Buscar | Botão de ícone na barra superior | Rótulo "Buscar" para leitor de tela |
| Previsão atual | Cartão (Card) | Destaque com a temperatura em tamanho grande |
| Previsão por hora | Linha de rolagem horizontal | Itens com hora, ícone e temperatura |
| Lista de dias | Lista (LazyColumn) com itens em uma linha | Ícone padrão Material, máxima e mínima, chuva |
| Etiqueta "Atualizado" | Etiqueta pequena (Assist chip ou texto de rótulo) | Canto superior direito |
| Estado vazio e erro | Tela de estado com ícone, texto e botão | Botão principal para "tentar novamente" ou "conceder permissão" |
| Indicador de carregamento | Indicador circular (Circular progress) | Com rótulo para leitor de tela |

## Tema

- Material Design 3 padrão, com cores do sistema (tema claro e escuro seguindo o celular).
- Tipografia padrão do Material Design 3.

## Assumptions & Open Questions

- [assumption] Os nomes dos componentes seguem a biblioteca Jetpack Compose Material 3 e serão confirmados na construção.
