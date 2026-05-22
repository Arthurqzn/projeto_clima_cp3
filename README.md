# 🌤️ Clima API - Checkpoint 3

API RESTful desenvolvida com Spring Boot para gerenciamento de dados climáticos e cidades.

> **Checkpoint 3:** Refatoração da API com DTOs e Mappers para separação de responsabilidades entre camadas.

---

## 📋 Tecnologias Utilizadas

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- MySQL 8.0
- Lombok
- SpringDoc OpenAPI (Swagger UI)
- Docker

---

## 🆕 Mudanças realizadas no Checkpoint 3

### Separação de responsabilidades com DTOs e Mappers

No Checkpoint 2, as Controllers recebiam e retornavam diretamente as entidades JPA (`Cidade` e `RegistroClima`). No Checkpoint 3, foram aplicadas as seguintes melhorias:

**DTOs de Request** — classes específicas para receber os dados das requisições:
- `CidadeRequestDTO` — usado nas operações POST e PUT de Cidade
- `RegistroClimaRequestDTO` — usado nas operações POST e PUT de RegistroClima

**DTOs de Response** — classes específicas para retornar os dados da API:
- `CidadeResponseDTO` — retornado em todas as operações de consulta e escrita de Cidade
- `RegistroClimaResponseDTO` — retornado em todas as operações de consulta e escrita de RegistroClima

**Mappers** — classes responsáveis pela conversão entre DTOs e Entidades:
- `CidadeMapper` — converte `CidadeRequestDTO` → `Cidade` e `Cidade` → `CidadeResponseDTO`
- `RegistroClimaMapper` — converte `RegistroClimaRequestDTO` → `RegistroClima` e `RegistroClima` → `RegistroClimaResponseDTO`

**Refatoração das Controllers** — as Controllers foram atualizadas para:
- Receber `RequestDTO` nas operações de criação e atualização
- Retornar `ResponseDTO` em todas as operações
- Usar os Mappers para conversão, sem lógica de montagem de objetos nas Controllers

### Estrutura de pacotes

```
src/main/java/com/checkpoint/clima/
├── controller/
│   ├── CidadeController.java
│   └── RegistroClimaController.java
├── dto/
│   ├── request/
│   │   ├── CidadeRequestDTO.java
│   │   └── RegistroClimaRequestDTO.java
│   └── response/
│       ├── CidadeResponseDTO.java
│       └── RegistroClimaResponseDTO.java
├── mapper/
│   ├── CidadeMapper.java
│   └── RegistroClimaMapper.java
├── model/
│   ├── Cidade.java
│   └── RegistroClima.java
├── repository/
│   ├── CidadeRepository.java
│   └── RegistroClimaRepository.java
└── ClimaApiApplication.java
```

---

## 🗄️ Entidades

### Cidade
| Campo | Tipo | Nullable |
|-------|------|----------|
| id | Long (PK) | Não |
| nome | String | Não |
| estado | String | Não |
| pais | String | Não |
| latitude | Double | Não |
| longitude | Double | Não |
| populacao | Long | **Sim** |

### RegistroClima
| Campo | Tipo | Nullable |
|-------|------|----------|
| id | Long (PK) | Não |
| cidadeNome | String | Não |
| temperaturaCelsius | Double | Não |
| umidadePercentual | Integer | Não |
| condicao | String | Não |
| dataHoraRegistro | LocalDateTime | Não |
| velocidadeVentoKmh | Double | **Sim** |
| observacoes | String | **Sim** |

---

## 🐳 Subindo o Banco de Dados com Docker

### Opção 1 — Docker Compose (recomendado)

```bash
docker-compose up -d
```

### Opção 2 — Docker Run direto

```bash
docker run -d \
  --name mysql-clima \
  -e MYSQL_ROOT_PASSWORD=root123 \
  -e MYSQL_DATABASE=clima_db \
  -p 3306:3306 \
  mysql:8.0
```

Aguarde ~15 segundos para o MySQL inicializar completamente antes de rodar a aplicação.

---

## ▶️ Como Rodar a Aplicação

### Pré-requisitos
- Java 17+
- Maven 3.8+
- Docker

### Passos

1. **Clone o repositório**
```bash
git clone https://github.com/Arthurqzn/Cp_2ClimaApi.git
cd Cp_2ClimaApi
```

2. **Suba o banco de dados**
```bash
docker-compose up -d
```

3. **Execute a aplicação**
```bash
./mvnw spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

---

## 📖 Documentação da API (Swagger)

Acesse o Swagger UI em: **http://localhost:8080/swagger-ui.html**

---

## 🔀 Endpoints Disponíveis

### Cidades (`/cidades`)
| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /cidades | Listar todas as cidades |
| GET | /cidades/{id} | Buscar cidade por ID |
| POST | /cidades | Criar nova cidade |
| PUT | /cidades/{id} | Atualizar cidade |
| DELETE | /cidades/{id} | Deletar cidade |

### Registros de Clima (`/registros-clima`)
| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /registros-clima | Listar todos os registros |
| GET | /registros-clima/{id} | Buscar registro por ID |
| POST | /registros-clima | Criar novo registro |
| PUT | /registros-clima/{id} | Atualizar registro |
| DELETE | /registros-clima/{id} | Deletar registro |

---

## 📦 Exemplos de Requisição

### Criar Cidade (POST /cidades)
```json
{
  "nome": "São Paulo",
  "estado": "São Paulo",
  "pais": "Brasil",
  "latitude": -23.5505,
  "longitude": -46.6333,
  "populacao": 12300000
}
```

### Criar Registro de Clima (POST /registros-clima)
```json
{
  "cidadeNome": "São Paulo",
  "temperaturaCelsius": 28.5,
  "umidadePercentual": 65,
  "condicao": "Parcialmente Nublado",
  "dataHoraRegistro": "2026-05-04T14:30:00",
  "velocidadeVentoKmh": null,
  "observacoes": null
}
```
