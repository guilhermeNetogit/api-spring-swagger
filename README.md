# Web API Spring Swagger - Gestão de Usuários 🚀

Esta é uma API RESTful desenvolvida com **Spring Boot** para demonstração de operações de CRUD (Create, Read, Update, Delete) de usuários, integrando documentação automática via **Swagger (OpenAPI)** e tratamento de exceções customizado.

## 🛠️ Tecnologias Utilizadas

*   **Java 17** (ou superior)
*   **Spring Boot 3.x**
*   **Spring Doc OpenAPI (Swagger)** - Para documentação da API.
*   **Dotenv** - Para gerenciamento de variáveis de ambiente.
*   **SLF4J/Logback** - Para registro de logs.

## 📋 Funcionalidades

*   **Listar Usuários:** Retorna todos os usuários cadastrados.
*   **Buscar por ID:** Localiza um usuário específico com validação de existência.
*   **Cadastrar Usuário:** Insere um novo usuário (exige ausência de ID e campos obrigatórios).
*   **Atualizar Usuário:** Altera dados de um usuário existente (exige ID).
*   **Remover Usuário:** Exclui um registro por ID.
*   **Tratamento de Erros:** Respostas JSON padronizadas para campos nulos ou registros não encontrados.

## 🚀 Como Executar

1. **Clone o repositório:**
   ```bash
   git clone https://github.com
   ```

2. **Configure o ambiente:**
   Crie um arquivo `.env` na raiz (se necessário para a parte de banco de dados) ou verifique as propriedades no `application.properties`.

3. **Execute a aplicação:**
   Via Eclipse: `Right click em Application.java > Run As > Java Application`.
   Via Terminal: `./mvnw spring-boot:run`

## 📖 Documentação da API (Swagger)

Com a aplicação rodando, acesse a interface do Swagger para testar os endpoints:
[http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)

> **Nota:** A aba *Schemas* foi ocultada na interface para manter o foco nos endpoints.

## 📂 Estrutura de Pacotes

*   `controller`: Portas de entrada da API (Endpoints).
*   `model`: Classes de domínio (User).
*   `repository`: Lógica de persistência e simulação de dados.
*   `exceptions`: Tratamento customizado de erros de negócio.
*   `database`: Conectividade e utilitários de banco.

---
Desenvolvido por [Guilherme Neto](https://github.com/guilhermeNetogit) 👨‍💻
