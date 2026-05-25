# Saint Seiya Database

Aplicación Java Maven para gestionar caballeros y armaduras de Saint Seiya.

## Configuración

1. Configure la conexión PostgreSQL en `src/main/java/com/saintseiya/util/Database.java`:

   - `URL`: `jdbc:postgresql://<HOST>:5432/<DATABASE>`
   - `USER`: su usuario PostgreSQL
   - `PASSWORD`: su contraseña PostgreSQL

2. Ejecute el script SQL en `src/main/resources/db.sql` para crear tablas y cargar datos iniciales.

## Comandos

- Compilar: `mvn compile`
- Ejecutar: `mvn exec:java -Dexec.mainClass="com.saintseiya.App"`

## Funcionalidades

- Consultar un caballero por ID
- Consultar todos los caballeros
- Añadir caballeros
- Filtrar caballeros por nombre, constelación o rango
- Consultar armaduras
- Añadir armaduras
- Menú infinito con salida explícita
