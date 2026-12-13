# Especificação funcional: previsao-cache

## Upstream References

- Regras: `aidlc/spaces/default/intents/261206-weather-calendar-app/construction/previsao-cache/functional-design/rules.md`
- Componentes: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/components.md` (C4, C6, C7, C8)
- Entidades: `aidlc/spaces/default/intents/261206-weather-calendar-app/construction/previsao-cache/functional-design/entities.md`

## Fluxo principal

1. O app abre e verifica a permissão e a conexão.
2. Com permissão e conexão: consulta a previsão do lugar atual, salva no cache e mostra a tela inicial.
3. Sem conexão com cache válido: mostra o cache com "Hoje às 14:30" ou a data.
4. Sem cache válido e sem conexão: mostra o estado vazio.
5. Consulta que demora mais de 3 segundos: vai para o erro (sem cache), ou mostra o cache (com cache válido).

## Requisitos e regras desta unidade

| Requisito | Regra |
|---|---|
| FR1, FR1.1, FR1.2, FR1.3 | R1 (previsão atual, horas do dia, lista de 16 dias, fonte Open-Meteo) |
| FR3.3 | R8 (permissão negada com cache: último lugar consultado) |
| FR3.5 | R9 (GPS desligado segue R2 a R4) |
| FR4, FR4.1 a FR4.6 | R1 a R5 (cache, validade de 24 horas, estado vazio) |
| FR5.1 | R6 (tempo de 3 segundos e cache) |
| FR5.2 | R7 (mensagem de erro e tentar novamente) |
| FR3.1, FR3.2, FR3.4 | R12 (permissão negada sem cache) |
| NFR4 | R11 (texto em português brasileiro) |
| NFR5 | R10 (unidades: Celsius, km/h, milímetros) |

Modo offline (decisão da pessoa): quando não há conexão, a tela esconde a previsão por hora e mostra somente os dados por data (dias com máxima, mínima, condição e chuva). Sem conexão, a previsão atual por hora não aparece.

Rótulo "Atualizado em": é texto discreto sempre visível no canto superior direito, como escolhido nos rascunhos de telas (Q3, opção A). Sem conexão, o mesmo rótulo mostra a data da última atualização. O aviso de dados antigos não existe em forma separada.

## Estados da tela inicial

| Estado | Entrada | Mostra |
|---|---|---|
| Carregando | Consulta em andamento | Indicador de carregamento |
| Com dados | Previsão atual ou do cache válido | Previsão e "Atualizado em" no canto superior direito |
| Erro | Falha ou tempo esgotado, sem cache válido | "erro ao carregar os dados" e "tentar novamente" |
| Permissão negada | Permissão negada e sem cache válido (R12) | Tela de permissão com "Conceder permissão" (ou "Abrir configurações" se definitiva) e "Buscar um lugar" |
| Estado vazio | Sem conexão sem cache válido | Mensagem de estado vazio |

## Histórias cobertas

US1.1, US2.1, US3.1, US4.1 (estado da tela inicial), US6.1, US7.1, US14.1 (telas).

## Assumptions & Open Questions

- [assumption] O texto do estado vazio segue a proposta dos mockups até a confirmação.
