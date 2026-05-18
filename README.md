# API Bancaria - Clase 11

Práctica de FinTech: pasar la config a YAML y documentar la API con Swagger/OpenAPI.

Necesitás Java 17. Para compilar y levantar el proyecto uso el wrapper:

```bash
./mvnw spring-boot:run
```

(Si tenés Maven instalado también podés usar `mvn spring-boot:run`.)

## Config

El `application.properties` original lo dejé en `docs/application.properties.original` para comparar. Lo que usa la app está en `src/main/resources/application.yml`. La idea fue mantener lo mismo: puerto 8080, base H2 en memoria, consola H2 y paths de springdoc.

En el YAML hay que cuidar la indentación, por ejemplo `spring.jpa.hibernate.ddl-auto` queda anidado bajo `jpa` a `hibernate` a `ddl-auto`. En properties era una sola línea con puntos.

## Swagger

Agregué `springdoc-openapi-starter-webmvc-ui` y configuré los paths en el yml. La info general de la API está en `OpenApiConfig.java`.

Cuando levanta la app:

- Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- Definición OpenAPI (yaml): [http://localhost:8080/api-docs.yaml](http://localhost:8080/api-docs.yaml)

Para la parte del Swagger Editor importé el yaml en [https://editor.swagger.io/](https://editor.swagger.io/) (también quedó guardado en `docs/openapi-exportado.yaml`).

## Probar la API

Al iniciar se cargan dos cuentas de ejemplo:

- `0000123456789012345678` - María González
- `0000987654321098765432` - Carlos Rodríguez

Desde Swagger UI podés listar cuentas y hacer una transferencia entre esas dos. Si querés probar por consola:

```bash
curl -X POST http://localhost:8080/api/transferencias \
  -H "Content-Type: application/json" \
  -d '{"cuentaOrigen":"0000123456789012345678","cuentaDestino":"0000987654321098765432","monto":500,"concepto":"prueba"}'
```

Los endpoints están bajo `/api/cuentas` y `/api/transferencias`. El detalle completo sale en Swagger.

Consola H2 (por si la necesitás): [http://localhost:8080/h2-console](http://localhost:8080/h2-console) — JDBC URL `jdbc:h2:mem:bancodb`, user `sa`, sin password.