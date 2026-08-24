# 🏦 Itaú Unibanco - Desafio de Programação (API de Transações e Estatísticas)

[![Java](https://img.shields.io/badge/Java-25-orange.svg?style=flat&logo=openjdk)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.1-brightgreen.svg?style=flat&logo=springboot)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.9+-blue.svg?style=flat&logo=apachemaven)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

API REST desenvolvida em **Java** e **Spring Boot** para o Desafio de Programação do **Itaú Unibanco**. A aplicação recebe transações financeiras e calcula estatísticas em tempo real (últimos 60 segundos) sob armazenamento em memória, garantindo alta performance e segurança em concorrência.

---

## 📋 Sumário
- [Requisitos do Desafio](#-requisitos-do-desafio)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Arquitetura e Decisões Técnicas](#-arquitetura-e-decisões-técnicas)
- [Endpoints da API](#-endpoints-da-api)
  - [1. Receber Transação (`POST /transacao`)](#1-receber-transação-post-transacao)
  - [2. Limpar Transações (`DELETE /transacao`)](#2-limpar-transações-delete-transacao)
  - [3. Calcular Estatísticas (`GET /estatistica`)](#3-calcular-estatísticas-get-estatistica)
- [Como Executar o Projeto](#-como-executar-o-projeto)
  - [Pré-requisitos](#pré-requisitos)
  - [Executando Localmente com Maven](#executando-localmente-com-maven)
  - [Executando os Testes](#executando-os-testes)
- [Exemplos de Requisições (cURL)](#-exemplos-de-requisições-curl)
- [Estrutura do Projeto](#-estrutura-do-projeto)

---

## 🎯 Requisitos do Desafio

- [x] **Sem banco de dados externo ou cache:** Todo armazenamento é 100% em memória.
- [x] **Endpoints e formatos exatos:**
  - `POST /transacao` (Recebe JSON de transação com `valor` e `dataHora` no formato ISO 8601).
  - `DELETE /transacao` (Limpa as transações armazenadas).
  - `GET /estatistica` (Retorna `count`, `sum`, `avg`, `min`, `max` dos últimos 60 segundos).
- [x] **Validações de Negócio:**
  - Campos `valor` e `dataHora` obrigatórios.
  - Data/hora não pode ser no futuro.
  - Valor não pode ser negativo (`valor >= 0`).
  - Respostas HTTP estritas (`201`, `422`, `400`, `200`).
- [x] **Concorrência e Thread Safety:** Estrutura concorrente para lidar com múltiplas requisições simultâneas.

---

## 🛠️ Tecnologias Utilizadas

- **Java 25** (compatível com Java 17/21+)
- **Spring Boot 4 / Spring Framework** (Spring Web MVC)
- **Lombok**
- **Apache Maven**
- **JUnit 5 / Mockito** (Testes automatizados)

---

## 🧠 Arquitetura e Decisões Técnicas

- **Records do Java:** Utilizados para representação imutável de DTOs (`Transacao`, `EstatisticaResponse`).
- **Data/Hora com Fuso Horário:** Utilização de `OffsetDateTime` para manipulação precisa de timestamps no padrão ISO 8601 com offset/timezone.
- **Thread Safety em Memória:** Armazenamento utilizando coleções thread-safe (`CopyOnWriteArrayList` / listas sincronizadas) para garantir consistência em ambientes multithread.
- **Cálculo de Janela Deslizante (60 segundos):** Filtragem de transações dinamicamente com base no `OffsetDateTime.now().minusSeconds(60)` e consolidação dos valores de mínimo, máximo, soma, contagem e média.

---

## 🚀 Endpoints da API

### 1. Receber Transação (`POST /transacao`)
Recebe uma nova transação financeira.

**Corpo da Requisição (JSON):**
```json
{
  "valor": 123.45,
  "dataHora": "2026-08-24T17:30:00.000-03:00"
}
```

**Respostas:**
| Código HTTP | Condição | Corpo |
| :--- | :--- | :--- |
| `201 Created` | Transação válida e registrada com sucesso | *(Vazio)* |
| `422 Unprocessable Entity` | Transação inválida (data futura, valor negativo ou campo nulo) | *(Vazio)* |
| `400 Bad Request` | JSON malformatado ou erro de parse | *(Vazio)* |

---

### 2. Limpar Transações (`DELETE /transacao`)
Apaga todas as transações em memória.

**Respostas:**
| Código HTTP | Condição | Corpo |
| :--- | :--- | :--- |
| `200 OK` | Todas as informações foram apagadas com sucesso | *(Vazio)* |

---

### 3. Calcular Estatísticas (`GET /estatistica`)
Calcula e retorna as estatísticas das transações ocorridas nos últimos **60 segundos**.

**Corpo da Resposta (JSON):**
```json
{
  "count": 10,
  "sum": 1234.56,
  "avg": 123.456,
  "min": 12.34,
  "max": 123.56
}
```
> *Nota: Quando não houver transações nos últimos 60 segundos, todos os valores retornam como `0`.*

---

## 💻 Como Executar o Projeto

### Pré-requisitos
- **Java JDK 21+** ou **Java JDK 25** instalado
- **Git** configurado

### Executando Localmente com Maven

1. Clone o repositório:
```bash
git clone https://github.com/isgust/desafio-itau.git
cd desafio-itau
```

2. Compile e execute a aplicação:
- **No Linux/macOS:**
```bash
./mvnw clean spring-boot:run
```
- **No Windows:**
```cmd
.\mvnw.cmd clean spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

### Executando os Testes

```cmd
.\mvnw.cmd test
```

---

## 🧪 Exemplos de Requisições (cURL)

### Criar uma Transação Válida
```bash
curl -i -X POST http://localhost:8080/transacao \
  -H "Content-Type: application/json" \
  -d '{"valor": 150.75, "dataHora": "'$(date -u +"%Y-%m-%dT%H:%M:%S.000Z")'"}'
```

### Consultar Estatísticas
```bash
curl -i -X GET http://localhost:8080/estatistica
```

### Limpar Transações
```bash
curl -i -X DELETE http://localhost:8080/transacao
```

---

## 📁 Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/rocha/itau/desafioItau/
│   │   ├── DesafioItauApplication.java
│   │   ├── controller/
│   │   │   ├── TransacaoController.java
│   │   │   └── EstatisticaController.java
│   │   ├── service/
│   │   │   └── TransacaoService.java
│   │   ├── model/
│   │   │   ├── Transacao.java
│   │   │   └── EstatisticaResponse.java
│   │   └── exception/
│   │       └── TransacaoInvalidException.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/rocha/itau/desafioItau/
        └── DesafioItauApplicationTests.java
```

---

## 👤 Autor

- GitHub: [@isgust](https://github.com/isgust)
- Repositório: [desafio-itau](https://github.com/isgust/desafio-itau)
