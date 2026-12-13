# Resumo dos Contratos

## Upstream References

- Unidades: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/units-generation/unit-of-work.md`
- Dependências: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/units-generation/unit-of-work-dependency.md`
- Componentes: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/domain-design/components.md`
- Requisitos: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/requirements-analysis/requirements.md`

Campos da Open-Meteo que o app lê: só os necessários para as telas aprovadas (Q1, opção A).

## Contratos

| # | Fornecedor | Consumidor | Mecanismo | Dono |
|---|---|---|---|---|
| C-1 | previsao-cache (RepositorioPrevisao) | busca-permissao (BuscaViewModel e RepositorioLugar) | Interface em código (mesmo app, sem rede) | previsao-cache |
| C-2 | External: Open-Meteo (API pública) | previsao-cache (ClienteOpenMeteo) | HTTP REST, somente leitura | Open-Meteo (contrato externo) |

Não há API exposta para fora do app. Por isso não existe contrato de API pública própria.

## C-1: RepositorioPrevisao (interface entre as unidades)

```yaml
interface: RepositorioPrevisao
owner: previsao-cache
consumers: [busca-permissao (RepositorioLugar, para mostrar a previsão do lugar escolhido)]
note: previsao-cache guarda o último lugar consultado no armazenamento local (C7), sem depender de RepositorioLugar (C5)
operations:
  - name: obterPrevisao
    input:
      lugar: { latitude: number, longitude: number, nome: string }
    output:
      previsao:
        atualizadaEm: datetime
        origem: enum [rede, cache]
        atual: { temperatura: number, condicao: string, chuvaProbabilidade: number, chuvaMilimetros: number }
        horas: [ { hora: datetime, temperatura: number, condicao: string, chuvaProbabilidade: number } ]
        dias: [ { data: date, maxima: number, minima: number, condicao: string, chuvaProbabilidade: number, chuvaMilimetros: number } ]
    errors:
      - SemConexaoSemCache   # tela de estado vazio (FR4.5)
      - ConsultaFalhou       # tela de erro (FR5.2)
      - TempoEsgotado        # passou de 3 segundos (FR5.1)
    timeout_ms: 3000
    retry: nenhum (o usuário toca em "tentar novamente")
```

Regras:

- Quem chama recebe sempre `origem`, para saber se o dado é do cache.
- Tempo esgotado com cache (proposta a confirmar): se a consulta passa de 3 segundos e há cache, o app mostra o cache com o aviso "Atualizado em". O erro aparece só quando não há cache. Essa regra não estava escrita nos requisitos e precisa de confirmação.
- Validade do cache: 1 dia (pedido da pessoa). Cache com mais de 1 dia é tratado como sem cache (FR4.6). A origem `cache` só é devolvida para dados dentro desse prazo.
- A condição do tempo chega como código numérico da Open-Meteo e é convertida em texto pelo app (tabela de mapeamento na construção). As datas e horas usam o fuso local do lugar, pedido à Open-Meteo.
- A mudança de campos segue a regra de dono: só previsao-cache altera a interface.
- Campos novos podem ser somados. Campos existentes não mudam de tipo.

## C-2: Open-Meteo (contrato externo que o app consome)

```yaml
api: Open-Meteo Forecast
owner: externo (Open-Meteo)
consumer: previsao-cache (ClienteOpenMeteo)
request:
  method: GET
  parametros: latitude, longitude, timezone, forecast_days=16, hourly, daily, current
fields_used:
  current: [temperature_2m, weather_code, precipitation_probability, precipitation]
  daily: [temperature_2m_max, temperature_2m_min, weather_code, precipitation_probability_max, precipitation_sum]
  hourly: [temperature_2m, weather_code, precipitation_probability]
units:
  temperature: celsius
  precipitation: mm
  wind: km/h (não usado nesta versão)
timeout_ms: 3000
errors_handled:
  - rede indisponível: origem cache ou estado vazio
  - resposta inválida: ConsultaFalhou
  - tempo esgotado: TempoEsgotado
```

## Regras de dono e mudança

- A Open-Meteo é dona do próprio contrato. O app só lê os campos listados acima.
- Se a Open-Meteo mudar um campo usado, o app é atualizado na previsao-cache. Nenhuma outra unidade é afetada.
- Campos novos da Open-Meteo são ignorados até o app precisar deles.

## Perguntas em aberto

| Contrato | Pergunta | Bloqueia |
|---|---|---|
| C-2 | Confirmar o nome exato dos parâmetros da Open-Meteo na documentação oficial antes da construção | previsao-cache |
| C-1 | Tempo máximo que conta como sucesso (NFR1 e NFR2) segue pendente | nenhuma (NFR adiado) |

## Assumptions & Open Questions

- [assumption] Os nomes dos parâmetros da Open-Meteo serão conferidos na documentação oficial durante a construção.

