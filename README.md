# Saint Seiya Database 🛡️

**Aplicación Java conectada a PostgreSQL (NEON) para gestionar información de Los Caballeros del Zodiaco**

Una aplicación profesional que demuestra arquitectura en capas, DAO Pattern, persistencia de datos y buenas prácticas de desarrollo en Java.

---

## 📋 Descripción

Esta aplicación permite:
- **Gestionar caballeros y armaduras** del universo Saint Seiya
- **Consultar registros** de forma individual o total
- **Adicionar nuevos caballeros y armaduras** a la base de datos
- **Filtrar información** por criterios avanzados (nivel de poder, rango, tipo)
- **Menú interactivo infinito** con interfaz intuitiva

Inspirado en personajes como Seiya (Pegaso), Shiryu (Dragón), Hyoga (Cisne), Shun (Andrómeda), Ikki (Fénix) y los Caballeros Dorados.

---

## 🛠️ Tecnologías Utilizadas

| Tecnología | Versión | Propósito |
|---|---|---|
| **Java** | 21.0.9 LTS | Lenguaje principal |
| **Maven** | 3.x | Gestor de dependencias y construcción |
| **PostgreSQL** | 16+ | Base de datos en NEON |
| **JDBC Driver** | 42.7.3 | Conectividad a PostgreSQL |
| **java-dotenv** | 5.2.2 | Gestión de variables de entorno |
| **Kotlin stdlib** | 1.9.10 | Dependencia transitiva de dotenv |

---

## 📁 Estructura del Proyecto

```
Parcial2/
├── pom.xml                                  # Configuración Maven
├── .env                                     # Variables de entorno (ignorado en git)
├── .gitignore                               # Archivos a ignorar
├── README.md                                # Este archivo
├── src/
│   └── main/
│       ├── java/com/saintseiya/
│       │   ├── App.java                    # Aplicación principal con menú
│       │   ├── model/
│       │   │   ├── Caballero.java          # Modelo de Caballero
│       │   │   └── Armadura.java           # Modelo de Armadura
│       │   ├── dao/
│       │   │   ├── CaballeroDAO.java       # DAO para caballeros
│       │   │   └── ArmaduraDAO.java        # DAO para armaduras
│       │   └── util/
│       │       └── Database.java           # Gestión de conexiones JDBC
│       └── resources/
│           └── db.sql                      # Script de inicialización BD
└── lib/                                     # JARs descargados (generado)
```

---

## 🚀 Instalación y Configuración

### Paso 1: Clonar el repositorio

```bash
git clone <URL_REPOSITORIO>
cd Parcial2
```

### Paso 2: Configurar variables de entorno

Cree un archivo `.env` en la raíz del proyecto:

```env
DB_URL=jdbc:postgresql://HOST:5432/DATABASE?sslmode=require&channel_binding=require
DB_USER=usuario_neon
DB_PASSWORD=tu_password_neon
```

**Ejemplo con NEON:**
```env
DB_URL=jdbc:postgresql://ep-plain-frost-aqwoa554-pooler.c-8.us-east-1.aws.neon.tech/neondb?sslmode=require&channel_binding=require
DB_USER=neondb_owner
DB_PASSWORD=npg_hZ4xQtSF7YRw
```

⚠️ **IMPORTANTE:** El archivo `.env` está en `.gitignore` y **NUNCA** se sube al repositorio.

### Paso 3: Crear tablas en la base de datos

Ejecute el script SQL:

```bash
# Desde tu cliente PostgreSQL o NEON console
psql -U usuario -d neondb -f src/main/resources/db.sql
```

O copie y pegue el contenido de `src/main/resources/db.sql` en la consola de NEON.

### Paso 4: Descargar dependencias (sin Maven)

Si no tiene Maven instalado, los JARs ya están en `lib/`:
- `postgresql-42.7.3.jar`
- `java-dotenv-5.2.2.jar`
- `kotlin-stdlib-1.9.10.jar`
- `slf4j-api-2.0.7.jar`

---

## ▶️ Compilación y Ejecución

### Con Maven

```bash
# Compilar
mvn clean compile

# Ejecutar
mvn exec:java -Dexec.mainClass="com.saintseiya.App"
```

### Sin Maven (Windows PowerShell)

```powershell
# Compilar
javac -d out -cp "lib/*" `
  src/main/java/com/saintseiya/App.java `
  src/main/java/com/saintseiya/dao/*.java `
  src/main/java/com/saintseiya/model/*.java `
  src/main/java/com/saintseiya/util/*.java

# Ejecutar
java -cp "out;lib/*" com.saintseiya.App
```

### Sin Maven (Linux/Mac)

```bash
# Compilar
javac -d out -cp "lib/*" \
  src/main/java/com/saintseiya/App.java \
  src/main/java/com/saintseiya/dao/*.java \
  src/main/java/com/saintseiya/model/*.java \
  src/main/java/com/saintseiya/util/*.java

# Ejecutar
java -cp "out:lib/*" com.saintseiya.App
```

---

## 📊 Funcionalidades Principales

### Menú Interactivo

```
=== Saint Seiya Database ===
1. Consultar caballero por ID
2. Consultar todos los caballeros
3. Añadir caballero
4. Filtrar caballeros
5. Consultar armaduras
6. Añadir armadura
0. Salir
```

### Operaciones Disponibles

#### 1. Consultar Caballero por ID
- Busca un caballero específico por su ID
- Muestra toda la información incluida la armadura asociada

#### 2. Consultar todos los caballeros
- Muestra todos los caballeros registrados
- Formato: `[ID] Nombre - Constelación - Rango - Cosmos - Poder - ArmaduraID`

#### 3. Añadir Caballero
- Solicita datos del nuevo caballero
- Valida referencias a armaduras existentes
- Inserta en BD usando `PreparedStatement`

#### 4. Filtrar Caballeros (búsqueda por texto)
- Busca por nombre, constelación o rango (coincidencia parcial con `LIKE` desde DAO)

#### 5. Filtrar Caballeros complejos (Opción 7 del menú)
Subopciones:
- **1) nivel_poder > X**
- **2) nivel_poder BETWEEN A AND B**
- **3) rango = Oro**
- **4) rango = Bronce**
- **5) rango != Oro**

> Estas subopciones usan JDBC + `PreparedStatement` (sin concatenar SQL).

#### 6. Consultar Armaduras
- Lista todas las armaduras disponibles
- Muestra: ID, Nombre, Tipo, Material, Nivel Defensa

#### 7. Añadir Armadura
- Registra nuevas armaduras


---

## 🗄️ Modelo de Base de Datos

### Tabla: `armadura`

```sql
CREATE TABLE armadura (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    tipo VARCHAR(50) NOT NULL,          -- 'Bronce', 'Oro', etc.
    material VARCHAR(50) NOT NULL,      -- 'Oricalco', 'Mithril', etc.
    nivel_defensa INT NOT NULL
);
```

**Índices:**
- PRIMARY KEY en `id` (auto-incremento)

### Tabla: `caballero`

```sql
CREATE TABLE caballero (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    constelacion VARCHAR(100) NOT NULL,
    rango VARCHAR(50) NOT NULL,
    cosmos VARCHAR(100) NOT NULL,
    nivel_poder INT NOT NULL,
    armadura_id INT NOT NULL,
    CONSTRAINT fk_armadura FOREIGN KEY (armadura_id) REFERENCES armadura(id)
);
```

**Relación:** Many-to-One (muchos caballeros → una armadura)

---

## 📐 Diagrama Entidad-Relación (ER)

```
┌──────────────────┐         ┌─────────────────┐
│    ARMADURA      │         │   CABALLERO     │
├──────────────────┤         ├─────────────────┤
│ id (PK)          │◀────────│ id (PK)         │
│ nombre           │ 1    *  │ nombre          │
│ tipo             │         │ constelacion    │
│ material         │         │ rango           │
│ nivel_defensa    │         │ cosmos          │
└──────────────────┘         │ nivel_poder     │
                             │ armadura_id (FK)│
                             └─────────────────┘
```

**Relación:** `1 Armadura` → `N Caballeros`

---

## 🏗️ Diagrama de Clases

```
┌─────────────────────────────┐
│         App.java            │
├─────────────────────────────┤
│ main(String[])              │
│ printMenu()                 │
│ consultarCaballero()        │
│ consultarTodosCaballeros()  │
│ agregarCaballero()          │
│ filtrarCaballeros()         │
│ consultarTodasArmaduras()   │
│ agregarArmadura()           │
└──────────┬────────┬─────────┘
           │        │
    ┌──────▼──┐  ┌──▼────────┐
    │CaballeroDAO ArmaduraDAO
    └─────┬──────────────┬────┘
          │              │
    ┌─────▼──┐      ┌───▼──────┐
    │Caballero    │Armadura   │
    ├──────────   ├────────────┤
    │-id          │-id         │
    │-nombre      │-nombre     │
    │-constelacion
    │-rango       │-tipo       │
    │-cosmos      │-material   │
    │-nivelPoder  │-nivelDefensa
    │-armaduraId  │
    │             │
    │+getId()     │+getId()    │
    │+getNombre() │+getNombre()│
    │+...         │+...        │
    └─────────────┴────────────┘
           ▲           ▲
           │           │
    ┌──────┴───────────┴─────────┐
    │      Database.java         │
    ├────────────────────────────┤
    │+getConnection(): Connection│
    └────────────────────────────┘
```

---

## 💾 Architektura DAO Pattern

La aplicación sigue el patrón DAO (Data Access Object):

```
App.java (Presentación)
    ↓
CaballeroDAO / ArmaduraDAO (Acceso a Datos)
    ↓
Database.java (Gestión de Conexiones)
    ↓
PostgreSQL NEON (Persistencia)
```

**Ventajas:**
- Separación de responsabilidades
- Queries centralizadas
- Fácil de testear y mantener
- Manejo seguro de conexiones con try-with-resources

---

## 🔒 Seguridad

### PreparedStatement
Todas las queries usan `PreparedStatement` para prevenir SQL Injection:

```java
String sql = "INSERT INTO caballero(...) VALUES (?, ?, ?, ?, ?, ?)";
try (PreparedStatement stmt = conn.prepareStatement(sql)) {
    stmt.setString(1, caballero.getNombre());
    // ... más setters
    stmt.executeUpdate();
}
```

### Variables de Entorno
Las credenciales se cargan desde `.env` usando `java-dotenv`:

```java
Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
String url = dotenv.get("DB_URL");
```

### .gitignore
El archivo `.env` está ignorado y **NUNCA** se sube a git.

---

## 📝 Ejemplos de Uso

### Insertar Caballero
```
Opción 3
Nombre: Hyoga
Constelación: Cisne
Rango: Oro
Cosmos: Aurora Execution
Nivel de poder: 9200
Armadura ID: 3
✓ Caballero agregado correctamente.
```

### Filtrar por Nivel
```
Opción 4
Ingrese criterio: nivel_poder > 9000
[1] Seiya - Pegaso - Oro - poder=9500
[7] Shiryu - Dragón - Oro - poder=9400
...
```

### Consultar Armaduras
```
Opción 5
[1] Pegaso - Bronce - Oricalco - defensa=80
[2] Dragón - Bronce - Oricalco - defensa=75
[3] Cisne - Bronce - Oricalco - defensa=72
[7] Géminis - Oro - Oricalco - defensa=95
```

---

## 🧪 Testing de Conexión

Para verificar que la conexión a NEON funciona:

```powershell
java -cp "out;lib/*" TestConnection
# Resultado esperado: CONNECTION_OK
```

---

## 📌 Notas Técnicas

### Gestión de Recursos
Todas las conexiones, statements y result sets usan try-with-resources:

```java
try (Connection conn = Database.getConnection();
     PreparedStatement stmt = conn.prepareStatement(sql);
     ResultSet rs = stmt.executeQuery()) {
    // código
} // Auto-cierre de recursos
```

### Mapeo Objeto-Relacional
Las filas de la BD se convierten a objetos Java en métodos `mapRow()`:

```java
private Caballero mapRow(ResultSet rs) throws SQLException {
    return new Caballero(
        rs.getInt("id"),
        rs.getString("nombre"),
        // ... más campos
    );
}
```

### Manejo de Errores
Los errores de BD se capturan y se imprimen en stderr sin interrumpir la app:

```java
catch (SQLException e) {
    System.err.println("Error en DAO: " + e.getMessage());
}
```

---

## 📄 Licencia

Proyecto educativo para demostración de patrones Java.

---

## 👨‍💻 Autor

**Rafael** — Parcial 2 de Programación Orientada a Objetos

**Fecha:** Mayo 2026
