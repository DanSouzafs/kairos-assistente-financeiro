# 🚀 Kairos | Assistente Financeiro Inteligente por Voz

O **Kairos** é uma API RESTful de gestão financeira inovadora que vai além do tradicional "CRUD". Construída com Java e Spring Boot, a aplicação utiliza Inteligência Artificial Multimodal (Spring AI + Google Gemini) para processar ficheiros de áudio, extrair dados financeiros estruturados, realizar cálculos matemáticos automáticos e responder ao utilizador com uma confirmação em áudio (Text-to-Speech).

## 🛠️ Tecnologias Utilizadas

* **Java 21**
* **Spring Boot 4.10**
* **Spring AI** (Integração com LLMs)
* **Google Gemini API** (Processamento Multimodal e Raciocínio Logico)
* **Text-to-Speech (TTS)** (Geração de resposta em áudio)
* **Spring Data JPA & Hibernate**
* **MariaDB** (Banco de Dados Relacional)
* **Lombok** (Redução de Boilerplate)
* **OpenAPI / Swagger** (Documentação da API)
# 🚀 Kairos | Assistente Financeiro Inteligente por Voz

O **Kairos** é uma API RESTful de gestão financeira inovadora que vai além do tradicional "CRUD". Construída com Java e Spring Boot, a aplicação utiliza Inteligência Artificial Multimodal (Spring AI + Google Gemini) para processar ficheiros de áudio, extrair dados financeiros estruturados, realizar cálculos matemáticos automáticos e responder ao utilizador com uma confirmação em áudio (Text-to-Speech).

## 🛠️ Tecnologias Utilizadas

* **Java 21**
* **Spring Boot 4.10**
* **Spring AI** (Integração com LLMs)
* **Google Gemini API** (Processamento Multimodal e Raciocínio Lógico)
* **Text-to-Speech (TTS)** (Geração de resposta em áudio)
* **Spring Data JPA & Hibernate**
* **MariaDB** (Banco de Dados Relacional)
* **Lombok** (Redução de Boilerplate)
* **OpenAPI / Swagger** (Documentação da API)

## ✨ Principais Funcionalidades

1. 🎙️ **Processamento Multimodal de Áudio:** O endpoint principal recebe ficheiros de áudio (ex: `.mp3`). O utilizador pode falar naturalmente: *"Fui à padaria e gastei 30 reais em pão e 10 reais em queijo e presunto"*.
   
2. 🧠 **Extração de Dados Estruturados (Structured Output):** Através do `BeanOutputConverter` do Spring AI, o modelo processa o áudio, realiza a **soma matemática automática** dos valores e devolve um objeto Java (`TransactionRequest`) perfeitamente preenchido com a descrição limpa e a categoria mapeada automaticamente (ex: `GROCERIES`).

3. 🗣️ **Resposta com Voz (Text-to-Speech):**
   A API não devolve apenas um JSON frio. Após guardar a transação, a aplicação utiliza um modelo TTS para gerar um ficheiro MP3 com uma mensagem de confirmação (ex: *"Transação de 40 reais em pão, queijo e presunto criada com sucesso"*), devolvendo o áudio diretamente ao cliente.

4. 🕰️ **Auditoria Automática de Dados:**
   Implementação de JPA Auditing (`@EnableJpaAuditing` e `@CreatedDate`). A base de dados regista automaticamente o carimbo exato de data e hora de cada transação gerada, sem necessidade de manipulação manual de datas no código.

5. 🏗️ **Clean Architecture (Arquitetura Hexagonal):**
   Separação rigorosa das responsabilidades do sistema. A camada de Domínio (`Transaction`) é pura e isolada da camada de Infraestrutura (`TransactionEntity`), garantindo um código escalável e fácil de manter.

## 🚀 Como Testar a API (via Apidog / Postman)

Com a aplicação a correr localmente (na porta `8080`), podes testar os endpoints abaixo:

## 1. Criar Transação via Áudio (Inteligência Artificial) 🎙️
Este é o endpoint principal que utiliza o Gemini Multimodal e Text-to-Speech.
* **Método:** `POST`
* **URL:** `http://localhost:8080/transactions/ai`
* **Configuração do Body:** Seleciona `form-data` (ou `multipart/form-data`).
* **Parâmetros:**
  * **Key:** `file` (Muda o tipo de 'Text' para 'File').
  * **Value:** Anexa um ficheiro de áudio `.mp3` ou `.wav` (Ex: *"Gastei 40 reais na padaria"*).
* **O que acontece:** A IA vai extrair os dados, calcular, gravar no MariaDB e **devolver-te um ficheiro de áudio** com a resposta falada! (`Status: 201 Created`).

## 2. Criar Transação Manualmente (Texto) 📝
Caso queiras registar uma transação sem usar voz, usando o padrão REST comum.
* **Método:** `POST`
* **URL:** `http://localhost:8080/transactions`
* **Configuração do Body:** Seleciona `raw` e o formato `JSON`.
* **Exemplo de Payload:**
```json
{
  "description": "Compra de material escolar",
  "amount": 150.00,
  "category": "EDUCATION"
}

    O que acontece: O sistema guarda os dados normais e devolve o JSON da transação com o ID e a data de criação gerados.
```

### 3. Listar Transações por Categoria 🔍

Para ver os dados que já estão gravados na base de dados.

    Método: GET

    URL: http://localhost:8080/transactions/{category}

    Exemplo prático: http://localhost:8080/transactions/GROCERIES

    O que acontece: Devolve uma lista em JSON com todas as compras feitas em padarias, mercados, etc., que a IA guardou nessa categoria.

📚 Documentação Swagger

Com a aplicação em execução, a documentação interativa da API pode ser acedida através do browser no endereço padrão do Swagger UI:
http://localhost:8080/swagger-ui.html

A interface foi personalizada com @OpenAPIDefinition para apresentar uma interface limpa e profissional.

Desenvolvido por Daniel Souza Ferreira Silva durante o Bootcamp Santander 2026 - Desenvolvendo sua API Inteligente com Reconhecimento de Fala e Spring Boot.
