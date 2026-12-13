# Regras de negócio: previsao-cache

## Upstream References

- Entidades: `aidlc/spaces/default/intents/261206-weather-calendar-app/construction/previsao-cache/functional-design/entities.md`
- Requisitos: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md`

| Regra | Descrição | Requisito |
|---|---|---|
| R1 | Ao abrir o app com conexão, a previsão é consultada e salva. | FR4.2 |
| R2 | Sem conexão, mostrar a última previsão salva, se ela tiver até 24 horas. Sem conexão, esconder as horas e mostrar só os dados por data (decisão da pessoa). | FR4.3, FR4.6 |
| R3 | Cache com mais de 24 horas não é mostrado. Sem conexão, mostrar o estado vazio. | FR4.6, FR4.5 |
| R12 | Pertence à unidade busca-permissao: permissão negada e sem cache válido mostra a tela de permissão com "Conceder permissão" (ou "Abrir configurações" se definitiva) e "Buscar um lugar". Não é implementada nesta unidade. | FR3.1, FR3.2, FR3.4 (unidade busca-permissao) |
| R4 | Sem conexão e sem cache, mostrar o estado vazio. Precedência: se a permissão foi negada, a tela de permissão (R12, unidade busca-permissao) tem prioridade sobre o estado vazio. | FR4.5 |
| R5 | Ao voltar a conexão, atualizar automaticamente. | FR4.4 |
| R6 | Consulta que passa de 3 segundos: sem cache válido, vai para o estado de erro. Com cache válido, mostra o cache com o aviso "Atualizado em" (decisão da pessoa). | FR5.1, FR4.3 |
| R7 | Erro (sem cache válido, após falha ou tempo de 3 segundos): mostra "erro ao carregar os dados" e o botão "tentar novamente". | FR5.2 |
| R8 | Esta unidade guarda o último lugar consultado. A tela que o mostra com permissão negada pertence à unidade busca-permissao. | FR3.3 |
| R9 | GPS desligado com permissão concedida segue as regras R2 a R4. | FR3.5 |
| R10 | Dados de temperatura em Celsius, vento em km/h, chuva em milímetros. | NFR5 |
| R11 | Texto em português brasileiro. | NFR4 |

## Assumptions & Open Questions

- [assumption] A regra R6 (cache com aviso após 3 segundos) foi decidida pela pessoa. Ela é uma exceção ao FR5.1, que manda ir para erro; a exceção precisa ser registrada nos requisitos.
