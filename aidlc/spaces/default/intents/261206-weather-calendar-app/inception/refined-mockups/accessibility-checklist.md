# Checklist de Acessibilidade: WCAG 2.1 AA

## Upstream References

- Mockups: `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/refined-mockups/mockups.md`
- Histórias de acessibilidade: US14.1 em `aidlc/spaces/default/intents/261206-weather-calendar-app/inception/user-stories/stories.md`

## Por tela

| Tela | Títulos e ordem de leitura | Toque (48 dp) | Contraste | Foco pelo teclado | Leitor de tela |
|---|---|---|---|---|---|
| Início | Nome do lugar como título; ordem: atual, por hora, dias | Sim | Verificar no tema claro e escuro | Seletor de lugar primeiro | Ícones têm descrição; etiqueta "Atualizado" é lida |
| Buscar | "Buscar lugar" como título | Sim | Verificar | Campo de busca primeiro | Resultados são itens focáveis com rótulo completo |
| Permissão ou vazio | Mensagem principal como título | Sim | Verificar | Botão principal primeiro | Mensagem lida antes dos botões |
| Erro | "erro ao carregar os dados" como título | Sim | Verificar | "tentar novamente" primeiro | Mensagem lida antes do botão |
| Carregando | "Carregando previsão" como título | Não se aplica | Verificar | Não há elementos focáveis | Anunciado como carregando |

## Regras gerais

- Nenhuma informação depende só de cor ou de ícone: a condição do tempo sempre tem texto.
- Texto que aumenta de tamanho nas configurações do celular não corta a tela.
- Mudanças de dados (como a atualização automática) são anunciadas sem tirar o foco.

## Assumptions & Open Questions

- [assumption] A verificação de contraste será feita na construção, com as cores finais do tema.
