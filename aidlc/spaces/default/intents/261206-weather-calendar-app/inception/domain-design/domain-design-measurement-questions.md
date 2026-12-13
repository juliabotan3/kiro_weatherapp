# Medição da meta de 99%: Perguntas

## Q1. [Operação] Como a taxa de sucesso mensal das consultas deve ser calculada?

Os registros de cada consulta ficam no aparelho. Sem um caminho para lê-los, a meta não pode ser medida. A escolha precisa respeitar a regra de não enviar dados a servidor próprio (NFR6).

A. Tela de diagnóstico dentro do próprio app, que mostra a taxa do mês. Eu consulto o aparelho quando precisar medir.
B. Botão no app para exportar o registro em um arquivo, que eu analiso depois.
C. Serviço de monitoramento de terceiros (por exemplo, Firebase Crashlytics), que recebe os dados de falha. Precisa de análise de privacidade antes.
X. Other (please specify)

[Answer]: X. Other: por hora, arquivo local com os dados de cada consulta, sem tela de consulta. Depois, a pessoa pediu para retirar a observabilidade e os logs de erro do MVP nesse momento.

---

## Consolidated Summary Confirmation

Does this all look correct before I generate the artifact?

- Looks correct
- Request changes

[Answer]: Looks correct
