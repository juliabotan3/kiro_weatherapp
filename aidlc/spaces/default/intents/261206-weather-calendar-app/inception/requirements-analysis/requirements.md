# Requisitos: Aplicativo Android de Previsão do Tempo

## Upstream References

- Declaração de Intenção: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/intent-capture/intent-statement.md`
- Escopo: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/scope-definition/scope-document.md`
- Práticas da equipe: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/practices-discovery/team-practices.md`
- Rascunhos de telas: `aidlc/spaces/default/intents/261206-weather-calendar-app/ideation/rough-mockups/wireframes.md`

## Análise da Intenção

O objetivo é que o usuário Android consulte a previsão do tempo do lugar onde está e, nos incrementos seguintes, a previsão do local de cada compromisso da agenda, sem trocar de aplicativo. Este primeiro ciclo entrega o MVP: previsão da localização atual, com cache, busca de lugar e informação manual como alternativa.

Tipo: nova funcionalidade (projeto novo, sem código). Complexidade: padrão, com integrações externas (Open-Meteo e, nos incrementos, Google Calendar).

## Requisitos Funcionais

### Área 1: Previsão do tempo (MVP)

- **FR1.** O app mostra a previsão do tempo do lugar atual do celular.
  - **FR1.1.** A tela inicial mostra, em destaque, o momento atual (temperatura, condição e chuva) e a previsão por hora, da hora atual até o fim do dia.
  - **FR1.2.** Abaixo, a lista dos próximos 16 dias, cada dia com temperatura máxima e mínima, condição do tempo (ícone e texto) e probabilidade e volume de chuva.
  - **FR1.3.** A previsão vem da Open-Meteo, sem chave de acesso.
- **FR2.** O usuário pode consultar a previsão de outro lugar.
  - **FR2.1.** Um campo de busca aceita cidade ou endereço e lista os resultados encontrados. Cada resultado mostra temperatura, condição climática e chuva.
  - **FR2.2.** Quando a busca não encontra nada, o app mostra "Nenhum lugar encontrado".
  - **FR2.3.** O usuário pode voltar à localização atual a qualquer momento.
  - **FR2.4.** Sem conexão, a busca de lugar mostra a tela de estado vazio (empty state), pois não há resultados salvos para buscar.
- **FR3.** Quando o usuário não concede a permissão de localização, o app oferece a alternativa.
  - **FR3.1.** A tela tem um botão para conceder a permissão, que usa a mensagem padrão do sistema operacional Android para pedir a permissão.
  - **FR3.2.** A tela oferece também a informação manual da localização (busca de lugar, FR2).
  - **FR3.3.** Se a permissão foi negada e há cache, a tela inicial mostra o último lugar consultado.
  - **FR3.4.** Se a permissão foi negada definitivamente pelo sistema, o botão leva às configurações do Android.
  - **FR3.5.** Com a permissão concedida e o GPS desligado, o app usa o cache do último lugar consultado, se houver. Se não houver cache, mostra a tela de estado vazio.
- **FR4.** Cache local da previsão.
  - **FR4.1.** A previsão consultada fica salva no aparelho.
  - **FR4.2.** A cada abertura do app com conexão, a previsão é atualizada (Q2).
  - **FR4.3.** Sem conexão, o app mostra a última previsão salva, com o aviso "Atualizado em" e a data e hora da última atualização. O aviso aparece como uma etiqueta pequena no canto superior direito da tela.
  - **FR4.4.** Quando a conexão volta, os dados são atualizados automaticamente.
  - **FR4.5.** Sem conexão e sem cache do lugar, a tela inicial mostra a tela de estado vazio (empty state).
  - **FR4.6.** O cache vale por 1 dia. Passado esse prazo, o cache é tratado como sem cache: a tela mostra o estado vazio (FR4.5) quando não há conexão. Pedido da pessoa após a aprovação dos contratos.
- **FR5.** Estados da tela inicial.
  - **FR5.1.** Enquanto carrega, a tela mostra um indicador de carregamento. Se a consulta passar de 3 segundos sem resposta, a tela vai para o estado de erro.
  - **FR5.2.** Se a consulta falha com conexão, a tela mostra a mensagem "erro ao carregar os dados" e o botão "tentar novamente".

### Área 2: Google Agenda (incremento 1, depois do MVP)

- **FR6.** O usuário conecta a conta Google por OAuth 2.0.
  - **FR6.1.** O app lê os eventos da agenda do usuário.
  - **FR6.2.** O usuário escolhe quais agendas da conta são exibidas.
  - **FR6.3.** Janela de eventos: os eventos dos próximos 16 dias.
  - **FR6.4.** Eventos além do limite de 16 dias são exibidos com o aviso de que não têm previsão.

### Área 3: Previsão por evento (incremento 2, depois do MVP)

- **FR7.** Cada evento mostra a previsão do local do evento.
  - **FR7.1.** O endereço do evento é convertido em coordenadas para consultar a previsão.
  - **FR7.2.** Se o evento não tem endereço, a previsão usada é a da localização atual do celular.
  - **FR7.3.** Se a conversão do endereço falha, o app usa a localização atual e mostra a mensagem "não foi possível converter o endereço".

### Área 4: Cache da agenda (incremento 3, depois do MVP)

- **FR8.** Eventos da agenda ficam salvos no aparelho para uso offline, com a data da última atualização.

### Área 5: Planejamento de novos compromissos (incremento 4, depois do MVP)

- **FR9.** O usuário escolhe data e local e consulta a previsão para planejar. O app não cria compromissos na agenda.

## Requisitos Não Funcionais

- **NFR1 (observabilidade, adiada).** Taxa de sucesso acima de 99% nas consultas à Open-Meteo, medida mensalmente (janela de 30 dias corridos). Fora do MVP nesse momento, por pedido da pessoa; volta ao escopo quando for planejado.
- **NFR2 (observabilidade, incremento da agenda).** Taxa de sucesso acima de 99% na leitura de eventos da agenda, medida mensalmente (janela de 30 dias corridos), com falha definida como leitura sem dados válidos.
- **NFR3 (acessibilidade).** Atendimento completo ao WCAG 2.1 AA: contraste, tamanho de toque, descrição para leitor de tela e ordem de foco por teclado.
- **NFR4 (idioma).** Interface apenas em português brasileiro.
- **NFR5 (unidades).** Temperatura em graus Celsius, vento em km/h e chuva em milímetros.
- **NFR6 (privacidade, somente consulta).** O app é somente consultivo: não cria, altera nem apaga eventos da agenda. Ele envia à Open-Meteo apenas a localização necessária para a consulta da previsão, e lê os compromissos da agenda seguindo as políticas de privacidade do Google, com acesso somente de leitura. Nenhum backend próprio.
- **NFR7 (plataforma).** Android 12 (API 31) ou superior.
- **NFR8 (qualidade do código).** Código formatado com ktlint e analisado com detekt, sem violações em cada incremento.
- **NFR9 (testes).** Comportamentos descritos em cenários BDD antes da implementação (práticas da equipe).
- **NFR10 (entrega).** Um APK gerado a cada incremento concluído para teste no celular.
- **NFR11 (cobertura de testes).** Pelo menos 80% das linhas de código cobertas por testes automatizados, verificado antes de cada incremento ser concluído (confirmado na revisão).

## Critérios de Aceite a Definir

Os critérios abaixo já foram respondidos e estão incorporados nas áreas acima: FR1.1, FR2.1, FR3.1, FR4.3, FR5.1, FR5.2, FR7.3, FR9, NFR6, e os casos sem conexão e sem GPS (FR2.4, FR3.5, FR4.5). Ainda faltam:

1. **NFR1 e NFR2:** tempo máximo de resposta para uma consulta contar como sucesso.
2. **Ordem dos incrementos:** confirmar a ordem depois do MVP, já que o escopo diz que ela será refinada.

## Restrições

- Android nativo em Kotlin com Jetpack Compose.
- Projeto Google Cloud com Calendar API e OAuth 2.0 ainda não configurado: pré-requisito dos incrementos de agenda (FR6 a FR8).
- OAuth em modo não verificado: só usuários de teste adicionados no Google Cloud conseguem entrar.
- Previsão limitada a 16 dias pela Open-Meteo.
- Desenvolvedor único, sem prazo fixo.
- Branch única `main`, sem walking skeleton (práticas da equipe).

## Premissas

- [assumption] A Open-Meteo continua gratuita e sem chave para o volume de uso pessoal e acadêmico.
- [assumption] O Android Geocoder converte endereços brasileiros em coordenadas com confiabilidade suficiente para o incremento 2.
- [assumption] A permissão de localização é concedida por padrão, e a alternativa (FR3.2) atende quem não concede.

## Fora do Escopo

- Outras agendas além do Google (Outlook, Apple Calendar).
- Notificações push ou alertas proativos de clima.
- Personalização avançada de interface e temas.
- Múltiplas contas Google ao mesmo tempo.
- Interface em inglês ou outros idiomas.
- Unidades imperiais.

## Questões em Aberto

- Confirmar a ordem dos incrementos depois do MVP ao planejar a entrega.
- Os critérios de aceite listados acima ainda precisam ser definidos.

## Assumptions & Open Questions

- [assumption] As premissas acima serão revisadas quando o código existir.
