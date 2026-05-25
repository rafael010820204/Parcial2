# TODO — REQUISITOS OBLIGATORIOS DEL PARCIAL

## REQUISITO 1 — Modelo Java correcto
- Crear clase Caballero
- Crear clase Armadura
- Usar:
  - atributos privados
  - constructores
  - getters/setters
  - toString()

---

## REQUISITO 2 — Tabla BD correcta
- Crear tabla caballero
- Crear tabla armadura
- Implementar:
  - PRIMARY KEY
  - FOREIGN KEY
  - relación correcta

---

## REQUISITO 3 — Consultar UN registro
Implementar:
- buscar caballero por ID
- buscar armadura por ID

Métodos:
- obtenerCaballeroPorId()
- obtenerArmaduraPorId()

---

## REQUISITO 4 — Consultar TODOS
Implementar:
- listar todos los caballeros
- listar todas las armaduras

Métodos:
- obtenerTodos()
- obtenerTodas()

---

## REQUISITO 5 — Adicionar registro
Implementar:
- insertar caballero
- insertar armadura

Usar:
- INSERT INTO
- PreparedStatement

---

## REQUISITO 6 — Filtrar por criterio
Implementar filtros elaborados:
- caballeros dorados
- nivel_poder > X
- armaduras tipo Oro
- caballeros por constelación

NO hacer filtros básicos únicamente.

---

## REQUISITO 7 — Menú infinito funciona
Implementar:
- while(true)
- switch
- Scanner

Opciones:
- agregar
- consultar
- filtrar
- salir

---

## REQUISITO 8 — DAO Pattern implementado
Separar:
- modelos
- DAOs
- conexión
- App.java

NO mezclar responsabilidades.

---

## REQUISITO 9 — Gestión de conexiones
Crear:
- Database.java

Debe:
- usar JDBC
- conectarse a NEON
- centralizar conexión

---

## REQUISITO 10 — PreparedStatement correcto
Usar PreparedStatement en:
- INSERT
- SELECT
- filtros

NO concatenar SQL.

---

## REQUISITO 11 — Mapeo Objeto-Relacional
Convertir:
- ResultSet -> Objetos Java

Ejemplo:
- ResultSet -> Caballero

---

## REQUISITO 12 — Separación de responsabilidades
Separar:
- conexión
- SQL
- menú
- modelos

NO poner todo en App.java.

---

## REQUISITO 13 — Convenciones Java
Usar:
- PascalCase en clases
- camelCase en métodos
- atributos privados
- encapsulamiento

---

## REQUISITO 14 — Historial progresivo (8+ commits)
Realizar commits progresivos:
1. estructura
2. Maven
3. conexión
4. modelos
5. DAOs
6. filtros
7. menú
8. README

---

## REQUISITO 15 — Diagrama del proyecto
Crear:
- diagrama de clases
o
- entidad relación

Guardar:
- docs/diagram.png

---

## REQUISITO 16 — Estructura repositorio limpia
Mantener:
- src organizado
- packages separados
- nombres claros

---

## REQUISITO 17 — README completo
Debe incluir:
- descripción
- tecnologías
- instrucciones
- conexión
- diagramas
- screenshots

---

## REQUISITO 18 — Comentarios en código crítico
Comentar:
- conexión
- queries importantes
- filtros

NO comentar código obvio.

---

## REQUISITO 19 — Credenciales documentadas sin exponerse
Usar:
- .env
- .gitignore

NO subir passwords reales.

---

## REQUISITO 20 — Filtro elaborado
Implementar mínimo un filtro complejo:
- caballeros con nivel > 9000
- caballeros dorados
- armaduras legendarias
- búsqueda por múltiples criterios