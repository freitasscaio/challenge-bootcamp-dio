# Cadastro de Leitor com busca de Livro por ISBN na BrasilAPI


API REST de cadastro de leitores. Ao cadastrar um leitor, basta informar o ISBN do livro: a aplicação consulta a [BrasilAPI](https://brasilapi.com.br/docs) via OpenFeign, preenche automaticamente os dados do livro (título, editora, ano, páginas...) e salva tudo no banco H2.

## Tecnologias

- Java 25
- Spring Boot (4.2)
- H2 Database
- Spring Data JPA
- Maven
- Spring Cloud OpenFeign
- Spring Doc (Swagger)
- [BrasilAPI](https://brasilapi.com.br/docs) (consulta de livros por ISBN)

## Funcionalidades

- Cadastro de Leitor
- Busca de todos os Leitores cadastrados
- Busca de leitor por id
- Atualização do Leitor
- Exclusão do Leitor

## Endpoints

| Método | Rota | Descrição | Status |
| --- | --- | --- |--- |
| POST| /leitor | Cadastra Leitor| 201 Created |
| GET| /leitor| Lista todos os Leitores| 200 OK|
| GET| /leitor/{id}| Busca um Leitor por Id| 200 OK|
| PUT| /leitor/{id}| Atualiza os dados do Leitor| 200 Ok|
| DELETE| /leitor/{id}| Remove um Leitor| 204 No Content |

## Exemplo de requisição:

***POST*** `localhost:8080/leitor`

body:

```json
{
  "nomeLeitor": "Caio",
  "livro": {
    "isbn": "9788545702870"
  }
}
```

**Resposta (201 Created):**
```
{
  "id": 1,
  "livro": {
    "isbn": "9786555113617",
    "page_count": 0,
    "publisher": "HarperCollins Brasil",
    "subtitle": "Lições atemporais sobre fortuna, ganância e felicidade",
    "title": "A psicologia financeira",
    "year": 2022
  },
  "nomeLeitor": "Caio"
}
```

> ISBN para teste: `9788545702870`. Para outros, use o número que fica acima do código de barras no verso do livro.

## Padrões de projeto utilizados

- **Arquitetura em camadas**: Controller → Service → Repository
- **Repository**: acesso ao banco isolado com Spring Data JPA
- **Programação para interface**: `LeitorService` + `LeitorServiceImpl`

## Como executar

1. Clone o repositório
2. Na raiz do projeto, rode:
   ```bash
   mvn spring-boot:run
   ```
3. Acesse a documentação no Swagger: `http://localhost:8080/swagger-ui.html`
4. Console do H2: `http://localhost:8080/h2-console`

## O que aprendi

- **Consumir APIs externas com OpenFeign**: criar o client com `@FeignClient` e habilitar com `@EnableFeignClients` na classe principal. Sem essa anotação, o Spring não encontra o bean e a injeção falha.
- **Mapear JSON com nomes diferentes dos atributos**: a BrasilAPI retorna campos em snake_case (`page_count`), então usei `@JsonProperty` para ligar o JSON ao atributo Java. Também aprendi que o Jackson só preenche os campos cujo nome bate com o JSON; os outros ficam `null`.
- **Não é preciso mapear todos os campos da API**: o `required` da documentação indica o que a API sempre devolve, não o que meu modelo é obrigado a ter. Escolhi só os campos que faziam sentido para o projeto.
- **Palavras reservadas no banco**: `year` é palavra reservada no H2 e quebrava a criação da tabela. Resolvi com `@Column(name = "ano_publicacao")`, mantendo o nome do atributo no Java.
- **Ler stack traces**: o erro `Table "LIVRO" not found` era só consequência do erro anterior. Aprendi a procurar a primeira causa no log.
- **Status HTTP corretos**: devolver 201 na criação, 200 nas consultas e atualização e 204 na exclusão, em vez de 200 para tudo.