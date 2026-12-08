# El Ahorcado

Juego del ahorcado en español, construido con BDD (Cucumber + Gherkin en español), Java 25 y Spring Boot 4.

## Reglas

- La palabra secreta se elige al azar de `src/main/resources/palabras.txt`.
- Tienes 6 fallos antes de perder.
- Valen las 27 letras del español (A–Z y Ñ). La Ñ es una letra propia.
- Una vocal sin tilde revela sus formas con tilde (O revela Ó; U revela Ú y Ü).
- Las letras repetidas o las entradas inválidas no cuestan intentos.

## Jugar en Docker

```sh
docker compose up --build -d
```

Abre http://localhost:8080. Para detenerlo: `docker compose down`.

La imagen ejecuta todas las especificaciones al construirse; si alguna falla, la imagen no se crea.

## Ejecutar las especificaciones

Con Java 25 instalado:

```sh
./mvnw test
```

Sin Java, dentro de Docker:

```sh
docker run --rm -v "$PWD":/app -v "$HOME/.m2":/root/.m2 -w /app maven:3.9-eclipse-temurin-25 mvn -B test
```

## Estructura

| Ruta | Contenido |
| --- | --- |
| `src/test/resources/features/` | Especificaciones Gherkin (`# language: es`) |
| `src/test/java/.../bdd/` | Definiciones de pasos; juegan a través de la API HTTP |
| `src/main/java/.../dominio/` | Reglas del juego (`Partida`, `Letras`) |
| `src/main/java/.../web/` | API REST |
| `src/main/resources/static/index.html` | Página del juego |

## API

| Método | Ruta | Cuerpo | Descripción |
| --- | --- | --- | --- |
| `POST` | `/api/partidas` | — | Inicia una partida |
| `GET` | `/api/partidas/{id}` | — | Estado de la partida |
| `POST` | `/api/partidas/{id}/intentos` | `{"letra": "A"}` | Adivina una letra |
