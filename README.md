# 🚀 Kairos | Assistente Financeiro Inteligente por Voz

API REST desenvolvida com **Java e Spring Boot** para gerenciamento de transações financeiras, integrando **Inteligência Artificial generativa e processamento de áudio**.

O Kairos permite registrar transações manualmente ou através de comandos de voz. No fluxo com IA, um arquivo de áudio é processado para extrair informações financeiras estruturadas, como descrição, valor e categoria. Após o processamento, a transação é persistida no banco de dados e a aplicação pode gerar uma confirmação em áudio utilizando Text-to-Speech.

Projeto desenvolvido durante o **Santander Bootcamp 2026 — AI Java Back-end**, com foco em Spring Boot, APIs REST e integração de aplicações Java com serviços de Inteligência Artificial.

---

## Tecnologias

* Java 21
* Spring Boot 4.1.0
* Spring AI 2.0.0
* Google Gemini
* ElevenLabs Text-to-Speech
* Spring Data JPA
* Hibernate
* MariaDB
* Docker Compose
* Bean Validation
* Lombok
* OpenAPI / Swagger
* Gradle

---

## Funcionalidades

* Registro manual de transações financeiras
* Registro de transações através de áudio
* Processamento multimodal utilizando Google Gemini
* Extração estruturada de dados financeiros
* Categorização de transações
* Persistência em MariaDB
* Consulta de transações por categoria
* Geração de resposta em áudio com Text-to-Speech
* Auditoria automática da data de criação das transações
* Documentação interativa com Swagger / OpenAPI

---

## Fluxo com Inteligência Artificial

O principal fluxo do projeto utiliza áudio como entrada:

```text
Áudio do usuário
      ↓
Google Gemini
      ↓
Extração de dados financeiros
      ↓
TransactionRequest
      ↓
Persistência no MariaDB
      ↓
Text-to-Speech
      ↓
Resposta em áudio
```

Por exemplo, o usuário pode enviar um áudio dizendo:

> "Gastei 40 reais na padaria."

A aplicação processa a informação, identifica os dados necessários para a transação, salva o registro e gera uma resposta de confirmação.

---

## Endpoints

### Criar transação manualmente

```http
POST /transactions
```

Exemplo:

```json
{
  "description": "Compra de material escolar",
  "amount": 150.00,
  "category": "EDUCATION"
}
```

---

### Criar transação utilizando IA e áudio

```http
POST /transactions/ai
```

O endpoint recebe um arquivo de áudio utilizando `multipart/form-data`.

Parâmetro:

```text
file: arquivo .mp3 ou .wav
```

O áudio é processado pela integração de IA para gerar os dados estruturados da transação.

---

### Consultar transações por categoria

```http
GET /transactions/{category}
```

Exemplo:

```http
GET /transactions/GROCERIES
```

Retorna as transações armazenadas naquela categoria.

---

## Arquitetura

O projeto procura manter separadas as responsabilidades relacionadas a:

```text
API / Controllers
       ↓
Application / Services
       ↓
Domain
       ↓
Infrastructure / Persistence
       ↓
MariaDB
```

A entidade de domínio e a representação utilizada na persistência são mantidas separadas, reduzindo o acoplamento entre regra de negócio e infraestrutura.

---

## Pré-requisitos

Para executar o projeto localmente:

* Java 21
* Docker
* Docker Compose
* Chave de API do Google Gemini
* Chave de API da ElevenLabs

---

## Configuração das APIs de IA

A aplicação espera duas variáveis de ambiente:

```text
GEMINI_API_KEY
ELEVENLABS_API_KEY
```

### Linux / macOS

```bash
export GEMINI_API_KEY="sua-chave"
export ELEVENLABS_API_KEY="sua-chave"
```

### IntelliJ IDEA

Em:

```text
Run → Edit Configurations → Environment variables
```

adicione:

```text
GEMINI_API_KEY=sua-chave
ELEVENLABS_API_KEY=sua-chave
```

> Nunca envie chaves de API reais para o GitHub.

---

## Banco de dados

O ambiente local utiliza **MariaDB** através do Docker Compose.

A configuração padrão utiliza:

```text
Banco: kairos
Usuário: kairos_user
Porta local: 3310
```

Suba o banco com:

```bash
docker compose up -d
```

Confira o container:

```bash
docker ps
```

O serviço deverá aparecer como:

```text
kairos-db
```

O volume `kairos_data` é utilizado para persistir os dados do MariaDB.

---

## Executando a aplicação

No Linux/macOS:

```bash
./gradlew bootRun
```

No Windows:

```powershell
gradlew.bat bootRun
```

Quando a aplicação iniciar corretamente, o Spring Boot ficará disponível em:

```text
http://localhost:8080
```

---

## Swagger / OpenAPI

Com a aplicação em execução, acesse:

```text
http://localhost:8080/swagger-ui/index.html
```

A documentação permite visualizar e testar os endpoints diretamente pelo navegador.

Principais operações disponíveis:

```text
POST /transactions
POST /transactions/ai
GET  /transactions/{category}
```

---

## Banco e persistência

As transações são persistidas utilizando:

* Spring Data JPA
* Hibernate
* MariaDB

O projeto também utiliza auditoria do JPA para registrar automaticamente a data de criação das transações.

---

## Estrutura do projeto

```text
src/
├── main/
│   ├── java/
│   └── resources/
└── test/

compose.yml
build.gradle
settings.gradle
gradlew
gradlew.bat
```

---

## Objetivo do projeto

O Kairos foi desenvolvido para colocar em prática conceitos de:

* desenvolvimento back-end com Java;
* criação de APIs REST com Spring Boot;
* persistência com JPA e bancos relacionais;
* integração de aplicações com modelos de IA;
* processamento de entradas multimodais;
* Structured Output;
* integração com serviços externos;
* organização e separação de responsabilidades;
* Docker para infraestrutura local;
* documentação de APIs com OpenAPI.

O foco do projeto é demonstrar como recursos de **IA generativa podem ser integrados a uma aplicação back-end tradicional**, mantendo persistência de dados, regras de domínio e uma API REST utilizável independentemente do fluxo de IA.

---

## Autor

**Daniel Ferreira**

Projeto desenvolvido durante o **Santander Bootcamp 2026 — AI Java Back-end**, na trilha de desenvolvimento de APIs inteligentes com reconhecimento de fala e Spring Boot.
https://github.com/DanSouzafs/Luizalabs-desafio/blob/master/pyproject.toml
