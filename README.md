# PII Search

Serviço local de OSINT que consulta fontes públicas para localizar informações básicas de pessoas (CPF, nome e data de nascimento), indexando os dados em Elasticsearch e expondo uma API de busca em Java.

Projeto pessoal de estudo: o backend está sendo escrito manualmente, linha por linha, como forma de aprender Java, Spring Boot e arquitetura em camadas. Por isso o código é intencionalmente simples e evolui em ritmo de aprendizado.

## Stack

- Java 17 + Spring Boot 4.2.1 (Web MVC, Validation, Actuator, Spring Data Elasticsearch)
- Lombok
- Elasticsearch, Kibana e Logstash via Docker Compose (`docker/`)
- Maven Wrapper (`./mvnw`)

## Uso

Subir a infraestrutura (Elasticsearch e Kibana):

```bash
make -C docker elasticsearch
make -C docker kibana        # opcional
```

O Elasticsearch fica em `http://localhost:9200` e o Kibana em `http://localhost:5601`.
As variáveis de ambiente ficam em `docker/.env` (versionado apenas localmente).

Logstash é executado manualmente, sob demanda:

```bash
make -C docker logstash
```

A aplicação lê as configurações de `src/main/resources/application.properties` e sobe em `http://localhost:8080`.

```bash
./mvnw spring-boot:run
```

Testes:

```bash
./mvnw test
```

## API

### `GET /`

Retorna um marcador simples:

```json
{ "error": "nothing to see here" }
```

### `GET /search?q=<cpf>`

Busca registros a partir de um termo (o parâmetro `q` é obrigatório).

Resposta de sucesso (`200`):

```json
{
  "data": {
    "basic": [
      {
        "cpf": "00000000000",
        "name": "Fulano de Tal",
        "birthdate": "1990-01-01"
      }
    ]
  }
}
```

Erros:

- `400`: `{ "error": "parameter cannot be empty" }` quando `q` não é informado
- `500`: `{ "error": "internal server error" }`

> Status: a busca no repositório ainda é um stub (`TODO`); o endpoint existe, mas retorna dados vazios até a integração com o Elasticsearch ser implementada.

## Estrutura

```
src/main/java/com/search/pii/
├── PiiApplication.java        # entrypoint Spring Boot
├── domain/                    # contratos e modelos (BasicModel, ISearchService...)
└── search/                    # controller, service, repository e DTOs
docker/                        # compose do Elasticsearch, Kibana e Logstash
```

## Aviso

O projeto destina-se a uso local e educacional, operando apenas sobre fontes públicas. Ao consultar ou armazenar dados pessoais, respeite a LGPD e a legislação aplicável.
