# AmparaTech — API REST

Backend Java 17, Spring Boot e Spring Data JPA com MySQL. Inicie o MySQL e execute mvn spring-boot:run na pasta do pom.xml. A configuração padrão usa o banco ampara em localhost:3306, usuário root e senha vazia. Para personalizar, copie mysql-local.exemplo.properties para mysql-local.properties e ajuste a conexão.

Os recursos são /api/vitimas, /api/agressores, /api/medidas e /api/rondas. Em cada rota, GET lista e POST cadastra. Acrescente /{id} para consultar com GET, atualizar com PUT ou excluir com DELETE. PUT recebe o mesmo JSON do POST e preserva o ID. Atualização e exclusão retornam 204; ID inexistente retorna 404.

Exemplo de PUT /api/vitimas/1 com Content-Type: application/json

    {"nome":"Pessoa fictícia","cpf":"00000000001","endereco":"Rua de exemplo","telefone":"77000000000"}

GET /api/painel fornece um resumo JSON e os agentes disponíveis. O registro da ronda usa o ID do agente no campo agente. Atualizar a ronda atualiza sua ocorrência; se houver várias vinculadas, a API responde 409 para evitar alterar a ocorrência errada. Excluir uma ronda exclui suas ocorrências na mesma transação. A exclusão de uma vítima ou agressor com vínculos retorna 409. Use dados de demonstração.

Teste os endpoints no Postman ou Insomnia. Para os testes automatizados use mvn test.
