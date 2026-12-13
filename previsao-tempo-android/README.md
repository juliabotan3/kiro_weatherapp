# Previsão do Tempo (Android)

App Android somente consultivo que mostra a previsão do tempo da localização atual, com dados da Open-Meteo. Cache local de 24 horas. Código em Kotlin e Jetpack Compose.

## Requisitos

- JDK 17 (o Android Gradle Plugin 8.5 não roda em JDK 14). O JDK 17 que vem com o Android Studio também serve.
- Android SDK com a plataforma Android 34 instalada.
- `ANDROID_HOME` apontando para o SDK, ou `sdk.dir` no `local.properties`.

Exemplo no macOS com o JBR do Android Studio:

```bash
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
export ANDROID_HOME="$HOME/Library/Android/sdk"
```

## Comandos

```bash
./gradlew test            # testes unitários na JVM
./gradlew assembleDebug   # gera app/build/outputs/apk/debug/app-debug.apk
```

## Comportamento do cache

- Resposta da rede em até 3 s: mostra a previsão e grava no DataStore por lugar.
- Passou de 3 s ou sem rede, com cache válido (até 24 h): mostra o cache. Sem rede, esconde as horas. Passando de 3 s, mantém as horas e mostra "Atualizado em".
- Sem cache válido: mostra a mensagem de erro correspondente.
- Cada registro de cache tem limite de 5 MB.

## Estrutura

- `dominio/`: modelos, regra de validade do cache e interface `RepositorioPrevisao`.
- `dados/`: cliente Open-Meteo, conversão da resposta, cache em DataStore e implementação do repositório.
- `localizacao/`: localização atual do aparelho.
- `ui/`: ViewModel, estados e telas Compose.

## Pendências

- Busca de lugar e tela de permissão negada: unidade `busca-permissao`, ainda não implementada.
- ktlint e detekt (definidos no `team.md`): ainda não configurados.
- Cobertura de 80% de linhas: não medida ainda.
