# Mockups Refinados: MVP

## Upstream References

- Histórias: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/user-stories/stories.md`
- Requisitos: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md`
- Rascunhos de telas: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/rough-mockups/wireframes.md`
- Práticas da equipe: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/practices-discovery/team-practices.md`

Decisões aplicadas (perguntas desta etapa e anteriores): lista simples dos 16 dias, uma linha por dia (Q1); ícones padrão do Material Design (Q2); Material Design 3 com tema claro e escuro (rascunhos); WCAG 2.1 AA (rascunhos).

## Tela 1: Início

```
+------------------------------------------+
| Lugar: São Paulo, SP  v        [Buscar]  |
|          Atualizado em 06/12, 14:30 [etiqueta]|
+------------------------------------------+
|                                          |
|        [ícone]  27°                      |
|        Parcialmente nublado              |
|        Máx 30°  Mín 21°  Chuva 40%       |
|                                          |
+------------------------------------------+
| Por hora (até o fim do dia)              |
| 15h  16h  17h  18h  19h  20h   ->        |
| 28°  29°  27°  25°  24°  23°             |
+------------------------------------------+
| Próximos 16 dias                         |
| Dom 07  [ícone] Chuva  30° / 21°  60%    |
| Seg 08  [ícone] Nublado 28° / 20° 20%    |
| Ter 09  [ícone] Sol    31° / 19°  0%     |
| ...                                      |
+------------------------------------------+
```

- O seletor de lugar e o botão Buscar ficam no topo (FR2).
- A etiqueta "Atualizado" fica no canto superior direito, pequena (FR4.3).
- Cada linha de dia tem ícone, máxima e mínima e chuva em lista simples (FR1.2, Q1).

## Tela 2: Buscar lugar

```
+------------------------------------------+
| [<]  Buscar lugar                        |
+------------------------------------------+
| [ Digite cidade ou endereço...     (x) ] |
+------------------------------------------+
| [pin] Usar minha localização atual       |
+------------------------------------------+
| Resultado 1: cidade, temp, condição, chuva|
| Resultado 2: ...                         |
+------------------------------------------+
```

- Estados: carregando, resultados, "Nenhum lugar encontrado" (FR2.2), estado vazio sem conexão (FR2.4).

## Tela 3a: Permissão de localização não concedida

```
+------------------------------------------+
|                 [pin]                    |
|   Precisamos da sua localização para     |
|   mostrar a previsão do lugar onde você  |
|   está.                                  |
|   [ Conceder permissão ]                 |
|   [ Buscar um lugar ]                    |
+------------------------------------------+
```

- O botão de permissão usa a mensagem padrão do Android (FR3.1).
- Com permissão negada de forma definitiva, o botão leva às configurações do Android (FR3.4).
- Com permissão negada e cache existente, a Tela 1 mostra o último lugar consultado, e o botão "Conceder permissão" fica no topo (FR3.3).

## Tela 3b: Estado vazio (sem conexão e sem cache, ou GPS desligado sem cache)

```
+------------------------------------------+
|                 [nuvem]                  |
|   Sem previsão para mostrar.             |
|   Verifique sua conexão e a localização  |
|   e tente de novo.                       |
|   [ Tentar novamente ]                   |
|   [ Buscar um lugar ]                    |
+------------------------------------------+
```

- Texto do estado vazio: "Sem previsão para mostrar. Verifique sua conexão e a localização e tente de novo." [assumption] Texto a confirmar.
- Usado em FR2.4, FR3.5 e FR4.5. Não mostra o botão de permissão, porque ela já foi concedida ou não é o problema.

## Tela 4: Erro ao carregar

```
+------------------------------------------+
| Lugar: São Paulo, SP                     |
|                                          |
|   erro ao carregar os dados              |
|   [ tentar novamente ]                   |
+------------------------------------------+
```

- Aparece quando a consulta passa de 3 segundos sem resposta (FR5.1, FR5.2).

## Tela 5: Carregando

Mesma estrutura da Tela 1, com indicador de carregamento no lugar dos dados (FR5.1).

## Assumptions & Open Questions

- [assumption] Os valores numéricos são ilustrativos.
- [assumption] O texto do estado vazio segue a decisão de tela de estado vazio (FR4.5), sem texto próprio definido ainda.
