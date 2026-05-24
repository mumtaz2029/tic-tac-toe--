# Tic Tac Toe Java Web Application

This project is a Java Tic Tac Toe web application prepared for end-to-end DevOps CI/CD practice. It builds with Maven, produces a WAR file, exposes web endpoints, and is ready to be used by Jenkins, SonarQube, Nexus, Tomcat, and AWS S3 artifact stages.

## Tech Stack :

- Java 21
- Maven
- Servlet API
- JUnit 5
- SLF4J
- Jackson
- Tomcat-compatible WAR packaging

## Folder Structure

```text
.
+-- pom.xml
+-- README.md
+-- src
    +-- main
    |   +-- java
    |   |   +-- com/ikram/tictactoe
    |   |       +-- controller
    |   |       +-- listener
    |   |       +-- model
    |   |       +-- service
    |   |       +-- util
    |   +-- resources
    |   +-- webapp
    |       +-- WEB-INF/web.xml
    |       +-- assets
    |       +-- index.html
    +-- test
        +-- java
            +-- com/ikram/tictactoe/service
```

## Build

```bash
mvn clean package
```

The WAR file is generated at:

```text
target/tic-tac-toe.war
```

## Run Tests

```bash
mvn test
```

## Run Locally

Deploy the generated WAR to a local Tomcat server:

1. Build the project with `mvn clean package`
2. Copy `target/tic-tac-toe.war` into Tomcat's `webapps` folder
3. Start Tomcat
4. Open `http://localhost:8080/tic-tac-toe/`

## API Endpoints

### Health

```http
GET /tic-tac-toe/health
```

Example response:

```json
{
  "status": "UP",
  "application": "tic-tac-toe"
}
```

### Game Status

```http
GET /tic-tac-toe/status
```

### Play Move

```http
POST /tic-tac-toe/play
Content-Type: application/json

{
  "player": "X",
  "position": 0
}
```

Positions are zero-based from `0` to `8`.

## CI/CD Readiness

This project intentionally does not include a Jenkinsfile, Dockerfile, or AWS script. It is source-code ready for external pipeline stages:

- Jenkins can run `mvn clean package`
- SonarQube can analyze the Maven project
- Nexus can store `target/tic-tac-toe.war`
- Tomcat can deploy `target/tic-tac-toe.war`
- AWS S3 stages can upload the generated WAR artifact
