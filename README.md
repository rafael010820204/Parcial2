# Saint Seiya Database

Aplicación Java Maven para gestionar caballeros y armaduras de Saint Seiya.

## Configuración

1. Cree un archivo `.env` en la raíz del proyecto con estas variables:

   ```env
   DB_URL=
   DB_USER=
   DB_PASSWORD=
   ```

   Ejemplo:

   ```env
   DB_URL=jdbc:postgresql://TU-URL-NEON/neondb?sslmode=require
   DB_USER=neondb_owner
   DB_PASSWORD=tu_password
   ```

2. No suba `.env` al repositorio. El archivo ya está ignorado en `.gitignore`.

3. Ejecute el script SQL en `src/main/resources/db.sql` para crear tablas y cargar datos iniciales.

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
