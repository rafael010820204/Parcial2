# Parcial 2 - Saint Seiya Database Project

## Objetivo
Construir una aplicación Java conectada a PostgreSQL (NEON) para gestionar información de Los Caballeros del Zodiaco (Saint Seiya), aplicando POO, DAO Pattern y persistencia de datos.

La aplicación debe:
- Consultar un registro
- Consultar todos los registros
- Adicionar registros
- Filtrar información
- Tener menú infinito

---

# Tema del proyecto

## Modelo 1
Caballero

## Modelo 2
Armadura

Inspirado en:
- Pegasus Seiya
- Dragon Shiryu
- Cygnus Hyoga
- Andromeda Shun
- Phoenix Ikki
- Caballeros Dorados

---

# Requisitos obligatorios

## Base de datos
- PostgreSQL en NEON
- Tablas relacionadas
- Persistencia funcional
- Relaciones correctas

## Java
- Modelo Java correcto
- DAO Pattern
- PreparedStatement
- Gestión de conexiones
- Mapeo objeto-relacional
- Separación de responsabilidades
- Convenciones Java

## Funcionalidades
- Consultar un registro
- Consultar todos
- Adicionar registro
- Filtrar según criterio
- Menú infinito

---

# Modelo de datos

## Tabla caballero

Campos:
- id
- nombre
- constelacion
- rango
- cosmos
- nivel_poder
- armadura_id

Ejemplos:
- Seiya
- Shiryu
- Hyoga
- Ikki
- Shun
- Mu
- Saga
- Aioria

---

## Tabla armadura

Campos:
- id
- nombre
- tipo
- material
- nivel_defensa

Ejemplos:
- Pegaso
- Dragón
- Cisne
- Fénix
- Andrómeda
- Leo
- Géminis

---

# Relación entre tablas

- Una armadura puede pertenecer a varios caballeros
- Un caballero usa una armadura

Relación:
- Many to One

---

# SQL de tablas

## Tabla armadura

```sql
CREATE TABLE armadura (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100),
    tipo VARCHAR(50),
    material VARCHAR(50),
    nivel_defensa INT
);

---

# Orden recomendado de desarrollo

## Paso 1
Crear proyecto Maven Java

## Paso 2
Agregar dependencia PostgreSQL al pom.xml

```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.7.3</version>
</dependency>