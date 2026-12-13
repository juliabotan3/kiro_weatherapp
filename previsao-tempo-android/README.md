# Previsão do Tempo (Android)

App Android que mostra a previsão do tempo com dados da Open-Meteo. O app só consulta dados e não cria compromissos nem envia informações pessoais além das coordenadas do lugar consultado.

![Tela principal do app com a previsão de Localização atual](docs/tela-principal.png)

## Resumo da aplicação

- **Previsão da localização atual**: ao abrir, o app pede permissão de localização aproximada e mostra a previsão do lugar onde o aparelho está. Se o GPS, a rede ou a permissão não fornecerem a posição, o app mostra São Paulo, SP, como padrão.
- **Busca de cidade**: o campo "Buscar cidade" procura cidades pelo nome (em português). Ao tocar em um resultado, a previsão dessa cidade é exibida. "Usar localização atual" volta para o lugar do aparelho.
- **Conteúdo da previsão**: temperatura e condição atual, chance de chuva e volume em milímetros, horas restantes do dia e a previsão para 16 dias, começando hoje.
- **Atualização**: o texto "Atualizado em" no topo informa quando os dados foram obtidos pela Open-Meteo.
- **Cache de 24 horas**: a última previsão de cada lugar fica salva no aparelho, com limite de 5 MB por registro.
- **Regras de consulta**:
  - Resposta da rede em até 3 segundos: a previsão é exibida e o cache é atualizado.
  - Mais de 3 segundos com cache válido: o cache é exibido com a data de atualização.
  - Sem conexão com cache válido: o cache é exibido sem as horas, só com os dias.
  - Sem conexão e sem cache válido: o app mostra a mensagem de erro e o botão "Tentar novamente".

### Fora desta versão

- Integração com a Google Agenda (OAuth).
- Tela de permissão negada com alternativa de busca manual. Hoje, sem permissão, o app pede para buscar uma cidade.
- Logs de erro e monitoramento.

## Requisitos para executar

| Item | Versão ou detalhe |
|---|---|
| JDK | 17 (o Android Gradle Plugin 8.5 não roda em JDK 14) |
| Android SDK | Plataforma Android 34 instalada |
| Dispositivo ou emulador | Android 12 (API 31) ou superior |
| Conexão | Internet para consultar a Open-Meteo |
| Localização | GPS ou rede ativados no aparelho, para a previsão da localização atual |

O projeto usa Gradle 8.9 pelo wrapper incluído (`./gradlew`), então não é preciso instalar o Gradle separadamente.

### Configuração do ambiente

1. Instale o Android Studio, que já traz um JDK 17 (no macOS, em `/Applications/Android Studio.app/Contents/jbr/Contents/Home`).
2. Defina as variáveis de ambiente, ou use o `local.properties`:

```bash
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
export ANDROID_HOME="$HOME/Library/Android/sdk"
```

3. Se preferir o `local.properties`, crie o arquivo na raiz do projeto:

```properties
sdk.dir=/Users/seu-usuario/Library/Android/sdk
```

## Como executar

Na raiz do projeto:

```bash
./gradlew test            # testes unitários na JVM (30 testes)
./gradlew assembleDebug   # gera app/build/outputs/apk/debug/app-debug.apk
```

Para instalar em um aparelho com depuração USB autorizada:

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Também é possível abrir o projeto no Android Studio e usar o botão Run.

## Estrutura do código

- `dominio/`: modelos (`Lugar`, `Previsao`), regra de validade do cache, interfaces `RepositorioPrevisao` e `BuscaLugar`.
- `dados/`: cliente da previsão (Open-Meteo), cliente de geocodificação, conversão das respostas, cache em DataStore e implementação do repositório com as regras de 3 segundos e 24 horas.
- `localizacao/`: localização atual pelo Google Play Services (Fused Location).
- `ui/`: ViewModel, estados da tela e telas em Jetpack Compose.

## Testes

- `ValidadeCacheTest`: prazo de 24 horas.
- `RespostaOpenMeteoTest`: conversão da resposta da previsão.
- `RepositorioPrevisaoPadraoTest`: sucesso, timeout, sem conexão, cache expirado, erro do servidor e corpo inválido.
- `ClienteOpenMeteoTest`: montagem da URL da previsão.
- `GeocodificacaoOpenMeteoTest`: conversão e URL da busca de cidades.
- `PrevisaoViewModelTest`: termo curto, busca sem resultados, escolha de cidade e falha da busca.

## Pendências

- Permissão negada: tela própria com alternativa, prevista na unidade `busca-permissao`.
- ktlint e detekt, definidos no `team.md`, ainda não estão configurados.
- Cobertura de 80% das linhas, ainda não medida.
- Tempo máximo de resposta para os NFRs de desempenho, ainda não definido.
