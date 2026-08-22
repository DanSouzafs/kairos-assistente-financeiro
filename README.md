# 🚀 Kairos | Assistente Financeiro Inteligente por Voz

O Kairos é uma API REST para gestão financeira desenvolvida com **Java e Spring Boot**, com integração de Inteligência Artificial multimodal por meio do **Spring AI e Google Gemini**.

A aplicação permite registrar transações manualmente ou por comandos de voz. No fluxo com IA, um arquivo de áudio é processado para extrair informações financeiras estruturadas, como descrição, valor e categoria. Depois do processamento, a transação é salva no banco de dados e a aplicação pode gerar uma confirmação em áudio utilizando Text-to-Speech.

O projeto foi desenvolvido durante o **Santander Bootcamp 2026 | AI Java Back-end**, com foco em APIs REST, Spring Boot, persistência de dados e integração de aplicações Java com serviços de IA.

## 🛠️ Tecnologias

* Java 21
* Spring Boot 4.1.0
* Spring AI 2.0.0
* Google Gemini
* ElevenLabs Text-to-Speech
* Spring Data JPA
* Hibernate
* MariaDB
* Docker Compose
* Lombok
* Bean Validation
* OpenAPI
* Swagger UI
* Gradle

## ✨ Funcionalidades

1. **Registro manual de transações**

   Permite criar transações financeiras através de uma requisição JSON tradicional.

2. **Registro de transações por áudio**

   O endpoint de IA recebe arquivos de áudio e utiliza o Google Gemini para interpretar o conteúdo e extrair os dados financeiros.

3. **Extração estruturada de dados**

   O Spring AI converte a resposta do modelo para um objeto Java, permitindo identificar campos como descrição, valor e categoria.

4. **Categorização de transações**

   As informações interpretadas pela IA são associadas às categorias utilizadas pela aplicação.

5. **Persistência em banco de dados**

   As transações são armazenadas em MariaDB utilizando Spring Data JPA e Hibernate.

6. **Consulta por categoria**

   A API permite consultar transações já registradas utilizando a categoria como filtro.

7. **Resposta em áudio**

   Após o processamento da transação, a aplicação pode utilizar Text-to-Speech para gerar uma confirmação em áudio.

8. **Auditoria automática**

   O JPA Auditing registra automaticamente a data de criação das transações.

9. **Documentação interativa da API**

   Os endpoints podem ser visualizados e testados através do Swagger UI, utilizando a especificação OpenAPI.

## 🎙️ Fluxo com IA

O fluxo principal funciona da seguinte forma:

```text
Áudio do usuário
      ↓
Google Gemini
      ↓
Extração dos dados financeiros
      ↓
TransactionRequest
      ↓
Persistência no MariaDB
      ↓
Text-to-Speech
      ↓
Resposta em áudio
```

Exemplo de entrada:

```text
"Gastei 30 reais em pão e 10 reais em queijo e presunto."
```

A aplicação interpreta a fala, organiza os dados da transação, calcula o valor correspondente, persiste as informações e pode devolver uma confirmação em áudio.

## 🏗️ Organização do projeto

O projeto mantém separadas as responsabilidades de domínio, aplicação e infraestrutura.

A entidade de domínio `Transaction` representa os conceitos da aplicação, enquanto a camada de persistência utiliza sua própria representação para comunicação com o banco de dados.

Essa separação reduz o acoplamento entre as regras da aplicação e os detalhes de infraestrutura.

## 📌 Endpoints principais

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

### Criar transação com IA

```http
POST /transactions/ai
```

O endpoint recebe um arquivo de áudio utilizando `multipart/form-data`.

Exemplo de parâmetro:

```text
file: audio.mp3
```

O áudio é processado pelo Gemini e convertido em dados financeiros estruturados.

### Consultar transações por categoria

```http
GET /transactions/{category}
```

Exemplo:

```http
GET /transactions/GROCERIES
```

A resposta contém as transações registradas naquela categoria.

## ⚙️ Pré-requisitos

Antes de executar o projeto, tenha instalado:

* Java 21
* Docker
* Docker Compose

Também são necessárias as seguintes variáveis de ambiente:

```text
GEMINI_API_KEY
ELEVENLABS_API_KEY
```

Nunca envie chaves reais de API para o GitHub.

## 🔐 Configuração das variáveis de ambiente

### Linux e macOS

```bash
export GEMINI_API_KEY="sua-chave"
export ELEVENLABS_API_KEY="sua-chave"
```

### IntelliJ IDEA

Acesse:

```text
Run > Edit Configurations > Environment variables
```

Adicione:

```text
GEMINI_API_KEY=sua-chave
ELEVENLABS_API_KEY=sua-chave
```

## 🗄️ Banco de dados

O projeto utiliza MariaDB através do Docker Compose.

A configuração local utiliza:

```text
Banco: kairos
Usuário: kairos_user
Porta: 3310
```

Para iniciar o banco:

```bash
docker compose up -d
```

Para verificar o container:

```bash
docker ps
```

O serviço deverá aparecer como:

```text
kairos-db
```

Os dados são persistidos no volume Docker `kairos_data`.

## ▶️ Executando a aplicação

No Linux ou macOS:

```bash
./gradlew bootRun
```

No Windows:

```powershell
gradlew.bat bootRun
```

Quando a aplicação iniciar corretamente, ela ficará disponível em:

```text
http://localhost:8080
```

## 📚 Swagger e OpenAPI

Com a aplicação em execução, abra:

```text
http://localhost:8080/swagger-ui/index.html
```

O Swagger UI permite visualizar e testar os endpoints da API diretamente pelo navegador.

A especificação OpenAPI também pode ser acessada em:

```text
http://localhost:8080/v3/api-docs
```

OpenAPI é utilizado apenas para descrever e documentar a API REST. A integração de Inteligência Artificial do projeto utiliza Google Gemini.

## 🐳 Docker Compose

O MariaDB utilizado localmente é configurado pelo arquivo `compose.yml`.

A porta `3306` do container é exposta localmente como:

```text
3310
```

Isso permite que a aplicação acesse o banco através de:

```text
jdbc:mariadb://localhost:3310/kairos
```

## 🎯 Objetivo do projeto

O Kairos foi desenvolvido para colocar em prática conceitos de:

* desenvolvimento back-end com Java;
* APIs REST com Spring Boot;
* persistência com JPA e banco de dados relacional;
* integração com modelos de IA;
* processamento de áudio;
* Structured Output;
* integração com serviços externos;
* Docker e infraestrutura local;
* documentação de APIs com OpenAPI e Swagger.

O foco do projeto é demonstrar como recursos de Inteligência Artificial podem ser integrados a uma aplicação back-end tradicional, mantendo API REST, persistência de dados e separação de responsabilidades.

## 👨‍💻 Autor

**Daniel Ferreira**

Projeto desenvolvido durante o **Santander Bootcamp 2026 | AI Java Back-end**, na etapa de desenvolvimento de APIs inteligentes com reconhecimento de fala e Spring Boot.
