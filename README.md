# Baozi Store — API REST
Projeto acadêmico com Java 17, Spring Boot 3.4.5, Spring Web, Spring Data JPA e MySQL.

## Executar
1. Instale JDK 17+, Maven e MySQL 8+.
2. Ajuste usuário e senha em `src/main/resources/application.properties`.
3. Abra a pasta pelo IntelliJ IDEA ou Eclipse como projeto Maven.
4. Execute `BaoziStoreApplication.java`. A API inicia em `http://localhost:8080`.

## Endpoints
Para `/clientes`, `/produtos` e `/pedidos`: POST cria; GET lista; GET `/{id}` consulta; DELETE `/{id}` exclui.
PUT não foi incluído porque é opcional no enunciado.

## Corpos de exemplo
Cliente: `{"nome":"Leonardo Inacio 4562068","clienteDesde":"2026-11-11"}`
Produto: `{"nome":"Baozi Tradicional","preco":8.50,"estoque":true}`
Pedido: `{"clienteId":1,"produtoId":1,"quantidade":5}`

Use os IDs que a API realmente retornar. O pedido valida se cliente e produto existem.
## Entrega
Importe `postman/BaoziStore.postman_collection.json` no Postman. Rode os testes e tire capturas reais. Acrescente os prints ao PDF e substitua o campo do GitHub pela URL verdadeira do repositório. Nunca envie senha real do MySQL ao GitHub.
