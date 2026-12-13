# kiro_weatherapp

## Relatório de Julia Botan sobre a experiência com KIRO neste projeto

Como havia sido dito que poderíamos fazer um projeto diferente do que a API de transferências, optei por fazer um projeto de aplicativo mobile, dado que tenho mais conhecimento desta stack e conseguiria ter mais senso crítico para as decisões e avaliação do código fonte gerado.

Este aplicativo é bem simples, para consulta de temperatura usando o Open Meteo API baseado na localização atual do dispositivo ou permitindo busca por um lugar específico.

Achei interessante a forma como é solicitado detalhes para a definição do problema e os detalhes da solução, a impressão que tive foi que o esforço maior foi pra definir o plano, mesmo considerando que esse aplicativo é extremamente simples em relações a requisitos funcionais a primeira vista, achei interessante que em alguns momentos ele permite assumir o risco de requisitos não fechados, porém se o risco é alto ele te força a decidir. Outro ponto que quis testar foi mudar os requisitos conforme a conversa para entender como ele se comportava e achei que a reação foi interessante, garantindo a atualização em todos os documentos gerados para atender a nova decisão e avisando a contradição.

Uma outra situação interessante foi a parte da correção, apesar dos testes unitários funcionando, quando instalei o apk da primeira vez houve erros, eu sinalizei e ele conseguiu corrigir sem precisar de interferencia.

Obs.: ele tbm conseguiu configurar o ambiente para execução do android / graddle na minha sozinho, o que achei bastante positivo. 
