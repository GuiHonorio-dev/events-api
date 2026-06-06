# Events API

API REST de gerenciamento de eventos e inscrições com sistema de indicação ("member get member") e ranking de quem mais indicou

A ideia central: um usuário se inscreve em um evento e gera um **link de indicação**. Quando outras pessoas se inscrevem por esse link, a indicação é contabilizada e um **ranking dos maiores indicadores** é gerado por evento.

## ✨ Funcionalidades

- Cadastro e listagem de eventos
- Consulta de evento por *pretty name* (slug amigável na URL)
- Inscrição de usuários em eventos
- Inscrição com **indicação** (o novo inscrito é vinculado a quem o indicou)
- Geração de **link de indicação** personalizado
- **Ranking geral** dos maiores indicadores de um evento (Top 3)
- Ranking individual com a **posição** de um usuário específico
- Tratamento de erros com respostas HTTP apropriadas (404, 409)

## 🛠️ Tecnologias

- **Java 26**
- **Spring Boot 4.0.6**
  - Spring Web (MVC)
  - Spring Data JPA
  - Spring Boot DevTools
- **MySQL 8.4**
- **Lombok**
- **Maven** (com wrapper `mvnw`)
- **Docker / Docker Compose**

## 📁 Estrutura do projeto

```
src/main/java/br/com/honorio/events
├── controller        # Endpoints REST (Event, Subscription)
├── service           # Regras de negócio
├── repository        # Interfaces Spring Data JPA
├── model             # Entidades JPA (Event, User, Subscription)
├── dto               # Objetos de transferência e resposta
└── exception         # Exceções de domínio personalizadas
```

### Modelo de dados

- **tbl_event** — eventos (título, pretty name, local, preço, datas e horários)
- **tbl_user** — usuários (nome e e-mail único)
- **tbl_subscription** — inscrições, relacionando evento, inscrito e (opcionalmente) o indicador

## 📡 Endpoints

### Eventos

| Método | Rota                      | Descrição                          |
|--------|---------------------------|------------------------------------|
| POST   | `/events`                 | Cria um novo evento                |
| GET    | `/events`                 | Lista todos os eventos             |
| GET    | `/events/{prettyName}`    | Busca um evento pelo *pretty name* |

**Exemplo — criar evento**

```bash
curl -X POST http://localhost:8080/events \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Next Level Week 19",
    "prettyName": "nlw-19",
    "location": "Online",
    "price": 0.0,
    "startDate": "2026-06-08",
    "endDate": "2026-06-12",
    "startTime": "19:00:00",
    "endTime": "22:00:00"
  }'
```

### Inscrições

| Método | Rota                                          | Descrição                                       |
|--------|-----------------------------------------------|-------------------------------------------------|
| POST   | `/subscription/{prettyName}`                  | Inscreve um usuário em um evento                |
| POST   | `/subscription/{prettyName}/{userId}`         | Inscreve um usuário indicado por `{userId}`     |
| GET    | `/subscription/{prettyName}/ranking`          | Ranking dos 3 maiores indicadores do evento     |
| GET    | `/subscription/{prettyName}/ranking/{userId}` | Ranking e posição de um usuário específico      |

**Exemplo — inscrição com indicação**

```bash
curl -X POST http://localhost:8080/subscription/nlw-19/1 \
  -H "Content-Type: application/json" \
  -d '{ "name": "Maria", "email": "maria@email.com" }'
```

Resposta:

```json
{
  "subscriptionNumber": 2,
  "designation": "https://codecraft.com/nlw-19/2"
}
```

## ⚠️ Tratamento de erros

| Status | Situação                                                  |
|--------|----------------------------------------------------------|
| 404    | Evento não encontrado                                    |
| 404    | Usuário indicador inexistente                            |
| 409    | Usuário já inscrito no evento                            |


Desenvolvido por **Guilherme Honório Leandro** 🚀
