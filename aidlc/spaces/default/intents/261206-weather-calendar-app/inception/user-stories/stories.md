# Histórias de Usuário

## Upstream References

- Requisitos: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md`
- Personas: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/user-stories/personas.md`
- Práticas da equipe: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/practices-discovery/team-practices.md`

Organização por fase do produto (Q2). Tamanho médio, um fluxo completo por história (Q3). Critérios em formato Dado, Quando, Então (BDD, prática da equipe).

## Fase 1: MVP

### US1.1. Ver a previsão do lugar atual (Ana, Must)

Como Ana, quero ver a previsão do lugar onde estou, para decidir o que vestir e se levo guarda-chuva.

- Dado que concedi a permissão de localização, quando abro o app, então vejo o momento atual e a previsão por hora até o fim do dia (FR1.1).
- Dado que abri o app, quando a tela carrega, então vejo a lista dos próximos 16 dias, com máxima, mínima, condição e chuva de cada dia (FR1.2).
- Dado que a previsão é mostrada, quando a leio, então a temperatura está em graus Celsius, o vento em km/h e a chuva em milímetros, e o texto está em português brasileiro (NFR4, NFR5).
- Dado que o app carrega a previsão, quando a consulta é feita, então os dados vêm da Open-Meteo, sem chave de acesso (FR1.3).

### US2.1. Saber quando a previsão foi atualizada (Ana, Must)

Como Ana, quero saber quando a previsão foi atualizada, para confiar nos dados que vejo.

- Dado que abri o app com conexão, quando a previsão é atualizada, então a data e a hora da atualização aparecem como uma etiqueta pequena no canto superior direito (FR4.2, FR4.3).

### US3.1. Ver a previsão sem conexão (Ana, Must)

Como Ana, quero ver a última previsão quando estou sem conexão, para não ficar sem informação.

- Dado que já consultei o tempo com conexão, quando abro o app sem conexão, então vejo a última previsão salva com o aviso "Atualizado em" e a data e hora (FR4.1, FR4.3).
- Dado que a conexão volta, quando o app percebe a conexão, então a previsão é atualizada automaticamente (FR4.4).

### US4.1. Ver um estado vazio sem conexão e sem dados salvos (Ana, Must)

Como Ana, quero uma tela clara quando não há dados para mostrar, para entender o que está acontecendo.

- Dado que estou sem conexão e nunca consultei o lugar, quando abro o app, então vejo a tela de estado vazio (FR4.5).
- Dado que estou sem conexão, quando tento buscar outro lugar, então vejo a tela de estado vazio da busca (FR2.4).

### US5.1. Usar o app sem permissão de localização (Ana, Must)

Como Ana, quero continuar usando o app mesmo sem dar acesso à localização, para não ser bloqueada.

- Dado que nego a permissão de localização, quando abro o app, então vejo a tela com o botão para conceder a permissão, que usa a mensagem padrão do Android (FR3.1).
- Dado que nego a permissão de localização, quando escolho informar o lugar manualmente, então posso buscar outro lugar e ver a previsão dele (FR3.2, FR2.1).
- Dado que neguei a permissão de forma definitiva, quando toco no botão, então o app me leva às configurações do Android (FR3.4).
- Dado que neguei a permissão e já há um lugar salvo, quando abro o app, então vejo a previsão do último lugar consultado (FR3.3).

### US6.1. Usar o app com o GPS desligado (Ana, Must)

Como Ana, quero que o app funcione com o GPS desligado, para não ver erros inesperados.

- Dado que a permissão está concedida e o GPS está desligado, quando abro o app com cache, então vejo o último lugar consultado (FR3.5).
- Dado que a permissão está concedida, o GPS está desligado e não há cache, quando abro o app, então vejo a tela de estado vazio (FR3.5, FR4.5).

### US7.1. Ver a mensagem quando a consulta falha (Ana, Must)

Como Ana, quero uma mensagem clara e uma ação quando a consulta não carrega, para tentar de novo.

- Dado que a consulta passa de 3 segundos sem resposta, quando espero, então vejo a mensagem "erro ao carregar os dados" e o botão "tentar novamente" (FR5.1, FR5.2).
- Dado que toquei em "tentar novamente", quando a consulta dá certo, então vejo a previsão atualizada (FR5.2).
- Dado que a consulta carrega, quando espero, então vejo o indicador de carregamento antes do resultado (FR5.1).

### US8.1. Buscar outro lugar (Bruno, Must)

Como Bruno, quero buscar outra cidade ou endereço, para ver o tempo onde vou estar.

- Dado que estou na busca, quando digito uma cidade ou endereço, então vejo os resultados encontrados, com temperatura, condição e chuva de cada um (FR2.1). A quantidade de resultados é pendência.
- Dado que a busca não encontra nada, quando termino de buscar, então vejo "Nenhum lugar encontrado" (FR2.2).
- Dado que escolhi um lugar, quando volto à tela inicial, então vejo a previsão desse lugar (FR2.1).
- Dado que quero voltar ao meu lugar, quando toco em "usar localização atual", então vejo a previsão do lugar atual (FR2.3).

### US14.1. História técnica: acessibilidade (desenvolvedor responsável, Must)

Como desenvolvedor responsável pelo app, quero que as telas atendam ao WCAG 2.1 AA, para que pessoas com deficiência consigam usar o app.

- Dado que uso o app com leitor de tela, quando navego pelas telas, então cada elemento tem descrição e a ordem de leitura é lógica (NFR3).
- Dado que os textos e ícones são mostrados, quando verifico o contraste, então ele atende ao mínimo do WCAG 2.1 AA (NFR3).
- Dado que toco em um botão ou item da tela, quando o toque é feito, então a área tocável tem pelo menos 48 dp (NFR3).
- Dado que navego pelo teclado externo, quando passo pelos elementos, então o foco segue a ordem visual da tela e cada elemento mostra onde está o foco (NFR3).

### US13.1. História técnica: observabilidade da consulta (desenvolvedor responsável, adiada)

Adiada: fora do MVP nesse momento, por pedido da pessoa. Não há critério de aceite nesta versão.

Como desenvolvedor responsável pelo app, quero medir o sucesso das consultas à Open-Meteo, para verificar a meta de 99%.

- Dado que uma consulta à Open-Meteo termina, quando registro o resultado, então o sucesso ou a falha entra na medição mensal (NFR1).
- Esta história é construída junto com a chamada à Open-Meteo (decisão da revisão de requisitos).

## Fase 2: Depois do MVP (ordem a confirmar)

### US9.1. Consultar a previsão para planejar (Bruno, Should)

Como Bruno, quero consultar a previsão de uma data e de um lugar escolhidos, para planejar um compromisso.

- Dado que escolhi data e lugar, quando consulto, então vejo a previsão desse dia e lugar, sem criar nenhum compromisso na agenda (FR9).

### US10.1. Conectar a conta Google (Bruno, Should)

Como Bruno, quero conectar minha conta Google, para ver os compromissos.

- Dado que toco em "conectar conta Google", quando concedo o acesso, então o app lê meus compromissos em modo somente leitura (FR6.1, NFR6).
- Dado que tenho mais de uma agenda na conta, quando conecto, então vejo a lista de agendas para escolher quais exibir (FR6.2).
- Dado que conectei a agenda, quando o app lê os eventos, então vejo os eventos dos próximos 16 dias (FR6.3).

### US11.1. Ver a previsão dos meus compromissos (Bruno, Should)

Como Bruno, quero ver a previsão do local de cada compromisso dos próximos 16 dias, para saber como ele será.

- Dado que um evento tem endereço, quando o app abre a lista de eventos, então vejo a previsão do local desse evento (FR7.1).
- Dado que um evento não tem endereço, quando o app abre a lista, então vejo a previsão da minha localização atual (FR7.2).
- Dado que o endereço do evento não pode ser convertido, quando o app tenta, então vejo "não foi possível converter o endereço" e a previsão da localização atual (FR7.3).
- Dado que um evento está além de 16 dias, quando o vejo na lista, então vejo o aviso de que não há previsão (FR6.4).

### US12.1. Ver os compromissos sem conexão (Bruno, Should)

Como Bruno, quero ver meus compromissos sem conexão, para consultá-los em qualquer lugar.

- Dado que já li minha agenda com conexão, quando estou sem conexão, então vejo os eventos salvos com a data da última atualização (FR8).

### US15.1. História técnica: observabilidade da leitura da agenda (desenvolvedor responsável, Should)

Como desenvolvedor responsável pelo app, quero medir o sucesso da leitura da agenda, para verificar a meta de 99%.

- Dado que a leitura de eventos termina, quando registro o resultado, então o sucesso ou a falha entra na medição mensal (NFR2).

## Pendências

Os critérios abaixo ainda não estão definidos e precisam ser confirmados antes da Construção:

- Tempo máximo de resposta para a consulta contar como sucesso (NFR1 e NFR2).
- Se o limite de 3 segundos da tela de carregamento (FR5.1) é o mesmo tempo máximo de resposta.
- Quantidade de resultados que a busca de lugar mostra (FR2.1).
- Ordem dos incrementos depois do MVP (escopo).

## Assumptions & Open Questions

- [assumption] Os números de histórias e de critérios são uma primeira versão; a priorização MoSCoW é decidida no planejamento de entrega.
