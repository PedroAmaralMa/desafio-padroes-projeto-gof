# Desafio Padrões de Projeto GoF

Projeto desenvolvido em **Java com Spring Boot** como parte do desafio de aplicação dos **Padrões de Projeto GoF (Gang of Four)**.

Este projeto foi desenvolvido como um desafio da **DIO**, realizado durante o bootcamp **Santander 2026 - AI Java Back-end**.

A aplicação permite consultar livros por título, utilizando a **Google Books API**, processar e adaptar os dados recebidos, traduzir informações para português do Brasil e armazenar os livros em um banco de dados.

## Objetivo

O objetivo do projeto é aplicar padrões de projeto de software para melhorar a organização, reutilização, manutenção e desacoplamento da aplicação.

Durante o desenvolvimento, foram utilizados padrões como:

* **Adapter** — adaptação dos dados retornados pela Google Books API para o modelo interno `Livro`.
* **Strategy** — abstração dos serviços por meio de interfaces, permitindo diferentes implementações.
* **Facade** — simplificação do acesso às operações relacionadas aos livros por meio dos serviços e controller.
* **Singleton** — gerenciamento dos componentes pelo Spring, garantindo uma única instância dos beans durante o ciclo de vida da aplicação.

## Arquitetura

A aplicação segue uma organização baseada em camadas:

```text
src/
└── main/
    ├── java/
    │   └── ore.digitalinnovations.desafio.desafio_padroes_projeto_gof/
    │       ├── adapter/
    │       ├── config/
    │       ├── controller/
    │       ├── model/
    │       │   └── dto/
    │       ├── repository/
    │       └── service/
    │           └── impl/
    │
    └── resources/
        └── application.properties
```

### Fluxo principal

```text
Cliente
   │
   ▼
LivroController
   │
   ▼
LivroService
   │
   ├──────────────► GoogleAPIBooksService
   │                       │
   │                       ▼
   │                Google Books API
   │
   ├──────────────► GoogleAPIBooksAdapter
   │                       │
   │                       ▼
   │                     Livro
   │
   ├──────────────► TraducaoService
   │                       │
   │                       ▼
   │                 MyMemory API
   │
   └──────────────► LivroRepository
                           │
                           ▼
                       Banco H2
```

## APIs externas

### Google Books API

Utilizada para consultar informações sobre os livros, como:

* Título;
* Autores;
* Editora;
* Data de publicação;
* Descrição;
* Imagem da capa;
* Idioma original.

A comunicação é realizada utilizando **Spring Cloud OpenFeign**.

### MyMemory API

Utilizada para traduzir o título e a descrição dos livros para **português do Brasil** quando o idioma original do livro não é `pt-BR`.

Para descrições maiores, o texto é dividido em trechos antes de ser enviado à API, respeitando o limite utilizado pela aplicação.

## Padrões de Projeto

### Adapter

O `GoogleAPIBooksAdapter` implementa o padrão **Adapter**.

Sua responsabilidade é converter o objeto `GoogleAPIBooksResponse`, que representa a estrutura retornada pela Google Books API, para o modelo interno `Livro`.

```text
GoogleAPIBooksResponse
          │
          ▼
GoogleAPIBooksAdapter
          │
          ▼
        Livro
```

Dessa forma, o restante da aplicação não precisa conhecer a estrutura específica da API externa.

### Strategy

As interfaces de serviço representam o padrão **Strategy**, permitindo abstrair as operações realizadas pela aplicação.

Exemplos:

```text
LivroService
TraducaoService
GoogleAPIBooksService
MyMemoryAPIService
```

As implementações concretas ficam responsáveis pelo comportamento específico de cada serviço.

### Facade

O `LivroServiceImpl` atua como uma **Facade** ao coordenar diferentes componentes da aplicação.

Ele centraliza operações como:

1. Consulta do livro na Google Books API;
2. Conversão da resposta através do Adapter;
3. Garantia de utilização de HTTPS na URL da imagem;
4. Tradução dos dados quando necessário;
5. Persistência do livro no banco de dados.

Assim, o controller não precisa conhecer todos os detalhes dessas integrações.

### Singleton

Os componentes gerenciados pelo Spring, como `@Service`, `@Repository`, `@Controller` e `@Component`, são gerenciados pelo container do Spring.

Por padrão, esses beans possuem escopo **Singleton**, fazendo com que uma única instância seja utilizada pelo contexto da aplicação.

## Tecnologias utilizadas

* **Java 21**
* **Spring Boot**
* **Spring Web**
* **Spring Data JPA**
* **Spring Cloud OpenFeign**
* **H2 Database**
* **OpenAPI / Swagger**
* **Maven**
* **Java-dotenv**
* **MyMemory API**
* **Google Books API**

## Configuração

A chave da Google Books API é obtida por meio de uma variável de ambiente.

### 1. Criar o arquivo `.env`

Utilize o arquivo `.env.example` como modelo:

```env
GOOGLE_BOOKS_API_KEY=sua_chave_aqui
```

O arquivo `.env` **não deve ser versionado**, pois contém informações sensíveis.

### 2. Configuração da aplicação

No `application.properties`:

```properties
spring.application.name=desafio-padroes-projeto-gof
google.books.api.key=${GOOGLE_BOOKS_API_KEY}
spring.jpa.hibernate.ddl-auto=update
```

O `Java-dotenv` carrega as variáveis do `.env` durante a inicialização da aplicação.

## Como executar

### Pré-requisitos

* Java 21 ou superior;
* Maven;
* Chave da Google Books API.

### Execução

Clone o repositório:

```bash
git clone https://github.com/SEU_USUARIO/desafio-padroes-projeto-gof.git
```

Entre na pasta:

```bash
cd desafio-padroes-projeto-gof
```

Configure o arquivo `.env`:

```env
GOOGLE_BOOKS_API_KEY=sua_chave_aqui
```

Execute a aplicação com Maven:

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

## Documentação da API

Após iniciar a aplicação, a documentação dos endpoints pode ser acessada através do **Swagger UI**:

```text
http://localhost:8080/swagger-ui/index.html
```

A especificação OpenAPI pode ser acessada em:

```text
http://localhost:8080/v3/api-docs
```

## Endpoints principais

### Buscar todos os livros

```http
GET /livros
```

### Buscar livro por título

```http
GET /livros/{titulo}
```

### Consultar e armazenar um livro

```http
POST /livros
```

Corpo da requisição:

```text
Título do livro
```

### Atualizar um livro

```http
PUT /livros/{id}
```

### Excluir um livro

```http
DELETE /livros/{id}
```

## Banco de dados

O projeto utiliza o **H2 Database** para persistência dos livros durante a execução da aplicação.

O esquema do banco é atualizado automaticamente através da configuração:

```properties
spring.jpa.hibernate.ddl-auto=update
```

## Segurança das credenciais

A chave da Google Books API não é armazenada diretamente no código-fonte.

O projeto utiliza:

* `.env` para armazenamento local da chave;
* `.env.example` como modelo de configuração;
* `.gitignore` para impedir que o `.env` seja enviado ao repositório;
* `GoogleAPIBooksFeignConfig` para adicionar a chave às requisições realizadas pelo OpenFeign.

**Nunca publique sua chave real da API no GitHub.**

## Bootcamp

Este projeto foi desenvolvido como parte do **Santander 2026 - AI Java Back-end**, em um desafio proposto pela **DIO (Digital Innovation One)**.

O desafio tem como objetivo colocar em prática conceitos de desenvolvimento back-end com Java e Spring, especialmente a utilização de **Padrões de Projeto GoF**.

## Autor

**Pedro Amaral Machado**

Projeto desenvolvido para aplicação prática dos conceitos de **Padrões de Projeto GoF**, Spring Boot e integração com APIs externas.
