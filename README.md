# Sistema de Monitoramento de Preços em Tempo Real

Ferramenta em **Spring Boot + Java 21** para rastrear preços em múltiplos sites e notificar usuário via **E-mail** e/ou **Discord** quando o valor cair abaixo do preço alvo.

## Stack
- Java 21 (Virtual Threads)
- Spring Boot 3
- Spring Cache (Caffeine)
- Jsoup (web scraping)
- PostgreSQL (histórico)

## Funcionalidades
- Cadastro de produtos alvo com URL e seletor CSS.
- Coleta agendada de preços (`@Scheduled`).
- Execução concorrente com **Virtual Threads**.
- Cache de páginas HTML para evitar requisições repetitivas.
- Histórico de preços por produto.
- Notificação automática em queda de preço (E-mail/Discord).
- Endpoint para verificação manual imediata.

## Configuração
1. Suba o PostgreSQL e crie o banco `price_monitor`.
2. Ajuste variáveis de e-mail:
   - `MAIL_USERNAME`
   - `MAIL_PASSWORD`
3. Rode a aplicação:

```bash
mvn spring-boot:run
```

## API principal
### Criar target
`POST /api/targets`

```json
{
  "name": "Notebook X",
  "url": "https://site.com/produto-x",
  "cssSelector": ".price-value",
  "alertPrice": 3999.90,
  "currency": "BRL",
  "notificationChannel": "BOTH",
  "email": "voce@email.com",
  "discordWebhookUrl": "https://discord.com/api/webhooks/...",
  "active": true
}
```

### Executar checagem imediata
`POST /api/targets/{id}/check-now`

### Histórico recente
`GET /api/targets/{id}/history`
