# Decisões de Arquitetura

## Upstream References

- Componentes: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/components.md`

## ADR-001: Padrão MVVM com repositório

- **Contexto:** o app tem telas com estados (carregando, dados, erro, vazio) e duas fontes de dados (rede e cache).
- **Decisão:** MVVM com repositório (Q1 de Domain Design).
- **Consequências:** cada tela tem um ViewModel; o repositório decide entre rede e cache.
- **Alternativas rejeitadas:**
  - Clean Architecture com camada de domínio própria: mais código sem ganho claro para um app deste tamanho.

## ADR-002: Cache em DataStore, sem banco de dados

- **Contexto:** o cache guarda a previsão de 16 dias e, depois, a lista de eventos.
- **Decisão:** DataStore para os dados salvos (Q2 de Domain Design).
- **Consequências:** configuração mais simples. A consulta por data e o volume maior ficam em memória, o que pode limitar o incremento da agenda.
- **Alternativas rejeitadas:**
  - Room (banco de dados local): consultas por data e suporte a listas mais fortes, mas mais configuração. Não foi escolhido agora; pode ser revisto se o incremento da agenda exigir.

## ADR-003: Observabilidade adiada para fora do MVP

- **Contexto:** a meta de 99% de sucesso nas consultas (NFR1) estava no MVP. A pessoa pediu para retirar a observabilidade e os logs de erro do MVP nesse momento.
- **Decisão:** nenhum componente de observabilidade entra no MVP. NFR1 fica adiado, com o registro de consultas para uma etapa posterior.
- **Consequências:** nenhuma gravação de registros de consulta no aparelho nesta versão. A meta de 99% e o caminho de medição ficam para quando o tema voltar ao escopo.
- **Alternativas rejeitadas:**
  - Arquivo local de registros no MVP: fica para depois, por pedido da pessoa.
  - Serviço de monitoramento externo: exige análise de privacidade e não foi escolhido.

## Assumptions & Open Questions

- [assumption] As decisões serão revistas quando o incremento da agenda for planejado.
