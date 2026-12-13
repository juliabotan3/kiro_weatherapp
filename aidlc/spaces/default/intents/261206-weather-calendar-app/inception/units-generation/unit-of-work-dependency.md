# Dependências entre Unidades

## Upstream References

- Unidades: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/units-generation/unit-of-work.md`

## Grafo

```mermaid
flowchart LR
    U1[Unidade 1: Previsão e cache] --> U2[Unidade 2: Busca de lugar e permissão]
    U2 --> AG[Incrementos da agenda, depois do MVP]
```

Texto equivalente: a Unidade 2 depende da Unidade 1, porque reutiliza o repositório de previsão. Os incrementos da agenda vêm depois da Unidade 2, porque usam a busca de lugar e a permissão de localização. Os incrementos não são unidades desta versão.

## Bloco de unidades

```yaml
units:
  - name: previsao-cache
    kind: ui
    depends_on: []
  - name: busca-permissao
    kind: ui
    depends_on: [previsao-cache]
```

A unidade da agenda não aparece aqui porque não faz parte desta versão.

## Ordem topológica

1. Unidade 1 (MVP)
2. Unidade 2 (MVP)
3. Incrementos da agenda (ordem a confirmar no planejamento de entrega)

## Assumptions & Open Questions

- [assumption] A ordem exata dos incrementos da agenda é escolha do planejamento de entrega.
