# Memoria API

API REST do jogo Memoria Infantil, desenvolvida com Java, Spring Boot, Spring Data JPA, Hibernate e PostgreSQL, seguindo a arquitetura Controller -> Service -> Repository -> Entity do guia.

## 1. Banco de dados

1. Abra o PostgreSQL/pgAdmin.
2. Crie um banco chamado `memoria_infantil` (ou altere `DB_URL`).
3. Execute o arquivo `banco projeto2 v3.sql` fornecido no projeto nesse banco.
4. Confira usuario e senha do PostgreSQL em `src/main/resources/application.properties` ou configure as variaveis `DB_URL`, `DB_USERNAME` e `DB_PASSWORD`.

O projeto usa `spring.jpa.hibernate.ddl-auto=validate`: o Hibernate confere se as tabelas existem, mas nao recria nem apaga a estrutura do seu SQL.

## 2. Executar

Requisitos: JDK 21 ou superior e Maven compativel com o projeto.

No terminal, dentro da pasta:
```bash
mvn spring-boot:run
```
A API inicia em `http://localhost:8080`.

Documentacao Swagger:
`http://localhost:8080/swagger-ui.html`

## 3. Endpoints

### Animais
- `GET /api/animais` - lista todos
- `GET /api/animais/{id}` - busca por ID
- `POST /api/animais` - cadastra
- `PUT /api/animais/{id}` - atualiza
- `DELETE /api/animais/{id}` - exclui

Exemplo de POST:
```json
{
  "nome": "Cachorro",
  "imagem": "imagens/cachorro.png"
}
```

### Usuarios
- `GET /api/usuarios` - lista usuarios (a senha nunca e incluida na resposta)
- `GET /api/usuarios/{id}` - busca por ID
- `POST /api/usuarios` - cadastra
- `DELETE /api/usuarios/{id}` - exclui usuario; o PostgreSQL apaga os rankings relacionados por `ON DELETE CASCADE`

Exemplo de POST:
```json
{
  "nome": "Ana",
  "email": "ana@email.com",
  "senha": "senha-informada-pelo-cliente"
}
```

### Ranking
- `GET /api/ranking` - lista registros ordenados pelo melhor tempo
- `GET /api/ranking/usuario/{usuarioId}` - ranking de um usuario
- `POST /api/ranking` - registra ou melhora resultado por usuario e dificuldade
- `DELETE /api/ranking/{id}` - exclui um registro

Exemplo de POST:
```json
{
  "usuarioId": 1,
  "dificuldade": "facil",
  "melhorTempo": 75,
  "menorTentativas": 12
}
```

As dificuldades aceitas sao `facil`, `medio` e `dificil`. Ao enviar outro resultado para o mesmo usuario/dificuldade, a API preserva o menor tempo e a menor quantidade de tentativas.

## Observacoes importantes
- Os caminhos `animal_img` sao strings, conforme o SQL. A API entrega o caminho da imagem; os arquivos de imagem devem continuar acessiveis ao frontend.
- O esquema SQL guarda a senha em `usuario_senha`. Esta versao nao implementa login, token JWT ou hash de senha. Nao publique em producao sem implementar hash (por exemplo BCrypt) e autenticacao.
- CORS esta liberado para facilitar testes locais. Em producao, restrinja as origens permitidas.
- O SQL enviado nao informa o nome do banco; `memoria_infantil` foi usado como nome padrao.
