# Baozi Store API — Trabalho de Desenvolvimento Web Back-End

API REST desenvolvida com Java 17, Spring Boot, Spring Data JPA e banco relacional H2. A organização segue MVC e separa `model`, `repository`, `service`, `controller` e `exception`.

## 1. Como executar

Pré-requisitos:
- JDK 17 ou superior
- Maven 3.6+ (ou abrir o projeto no IntelliJ IDEA / Eclipse com suporte Maven)

Na pasta do projeto, execute:

```bash
mvn spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

O H2 está configurado em memória. Os dados são reiniciados quando a aplicação é encerrada.

Console H2: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:baozidb`
- User Name: `sa`
- Password: deixar vazio

## 2. Entidades

### Cliente
- `id` (Long, gerado automaticamente)
- `nome` (String)
- `clienteDesde` (LocalDate, formato `AAAA-MM-DD`)

### Produto
- `id` (Long, gerado automaticamente)
- `nome` (String)
- `preco` (BigDecimal)
- `estoque` (Boolean: `true` disponível; `false` indisponível)

### Pedido
- `id` (Long, gerado automaticamente)
- `clienteId` (Long)
- `produtoId` (Long)
- `quantidade` (Integer)

Ao criar um pedido, a API verifica se o cliente e o produto informados existem.

## 3. Endpoints

| Método | Endpoint | Ação |
|---|---|---|
| POST | `/api/clientes` | Cadastrar cliente |
| GET | `/api/clientes` | Listar clientes |
| GET | `/api/clientes/{id}` | Consultar cliente |
| PUT | `/api/clientes/{id}` | Atualizar cliente |
| DELETE | `/api/clientes/{id}` | Excluir cliente |
| POST | `/api/produtos` | Cadastrar produto |
| GET | `/api/produtos` | Listar produtos |
| GET | `/api/produtos/{id}` | Consultar produto |
| PUT | `/api/produtos/{id}` | Atualizar produto |
| DELETE | `/api/produtos/{id}` | Excluir produto |
| POST | `/api/pedidos` | Registrar pedido |
| GET | `/api/pedidos` | Listar pedidos |
| GET | `/api/pedidos/{id}` | Consultar pedido |
| PUT | `/api/pedidos/{id}` | Atualizar pedido |
| DELETE | `/api/pedidos/{id}` | Excluir pedido |

## 4. Exemplos para Postman

Todos os exemplos usam `http://localhost:8080` e o cabeçalho `Content-Type: application/json`.

### Criar cliente
`POST http://localhost:8080/api/clientes`

```json
{
  "nome": "SEU NOME + SEU RU",
  "clienteDesde": "2026-11-28"
}
```

Substitua o texto pelo seu nome seguido do RU, conforme solicitado no enunciado. A data pode ser ajustada para a data usada no seu estudo de caso.

### Criar produto
`POST http://localhost:8080/api/produtos`

```json
{
  "nome": "Baozi tradicional",
  "preco": 12.50,
  "estoque": true
}
```

### Criar pedido
`POST http://localhost:8080/api/pedidos`

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 3
}
```

Crie primeiro o cliente e o produto. Use nos campos `clienteId` e `produtoId` os IDs realmente retornados pela API.

### Listar e consultar
- `GET http://localhost:8080/api/clientes`
- `GET http://localhost:8080/api/clientes/1`
- `GET http://localhost:8080/api/produtos`
- `GET http://localhost:8080/api/produtos/1`
- `GET http://localhost:8080/api/pedidos`
- `GET http://localhost:8080/api/pedidos/1`

### Excluir
- `DELETE http://localhost:8080/api/clientes/1`
- `DELETE http://localhost:8080/api/produtos/1`
- `DELETE http://localhost:8080/api/pedidos/1`

A exclusão retorna HTTP `204 No Content` quando concluída.

## 5. Observações importantes para a entrega

- O projeto implementa os CRUDs exigidos para as três entidades.
- O banco H2 é relacional e está autorizado pelo enunciado.
- Os endpoints recebem e retornam JSON.
- A API usa as camadas MVC e os pacotes mínimos solicitados.
- O código não cria prints fictícios do Postman. Execute os testes e capture as respostas reais para inserir no PDF.
- O enunciado também exige um PDF com estudo de caso, diagrama de caso de uso UML, especificação da API, prints do Postman e link do repositório GitHub. Esses itens são entregáveis separados do código-fonte.
