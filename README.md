# Clínica Vida Animal - API (Spring Boot)

Projeto didático simples, com **CRUD de Animais e Consultas**, usando **Spring Boot 3**, **Java 17**, **Spring Data JPA**, **H2 em memória** e **Swagger (springdoc)**.

## Requisitos
- Java 17 instalado e no PATH (`java -version`)
- Maven 3.9+ (`mvn -version`) ou usar o Maven embutido do Eclipse/STS/IntelliJ

## Como rodar
```bash
mvn spring-boot:run
```
ou importe no Eclipse/STS como **Existing Maven Project** e rode a classe `ClinicaVidaAnimalApplication`.

## Endpoints principais
- `POST /animais` - cria animal
- `GET  /animais` - lista todos
- `GET  /animais/{id}` - busca por id
- `PUT  /animais/{id}` - atualiza
- `DELETE /animais/{id}` - exclui

- `POST /consultas` - cria consulta (enviar `{"animal":{"id":1}, "data":"2025-08-20", "diagnostico":"...", "tratamento":"..."}`)
- `GET  /consultas` - lista todas
- `GET  /consultas/{id}` - busca por id
- `PUT  /consultas/{id}` - atualiza
- `DELETE /consultas/{id}` - exclui

## Swagger UI
Acesse:
- `http://localhost:8080/swagger-ui.html`

## H2 Console
- `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:clinica`
- User: `sa` / senha vazia

## Observações
- O **Relacionamento** `Consulta -> Animal` é **ManyToOne**.
- O `data.sql` insere alguns exemplos iniciais.
- O projeto está organizado em camadas: `entity`, `repository`, `service`, `controller`, `exception`.
```

