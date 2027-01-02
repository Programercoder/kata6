# Kata 6 – Persistencia con SQLite

## 1. Objetivo

El objetivo de esta kata es introducir persistencia en la aplicación, sustituyendo el origen de datos por una base de datos sin modificar la estructura general del programa.

Se trabaja con el patrón de puertos y adaptadores, separando el modelo de dominio de los mecanismos de obtención y almacenamiento de datos.

La implementación comienza utilizando SQLite y posteriormente se adapta para trabajar con MySQL, manteniendo la misma interfaz de acceso a los datos.

## 2. Tecnologías utilizadas

- **Java 25:** lenguaje de programación.
- **Maven:** gestión de dependencias del proyecto.
- **JDBC:** conexión y comunicación con las bases de datos.
- **SQLite:** almacenamiento mediante base de datos local.
- **MySQL 8.4:** almacenamiento mediante base de datos relacional.
- **Docker Compose:** configuración y ejecución de MySQL y Adminer.
- **Gson:** procesamiento de respuestas JSON.
- **RandomUser API:** obtención de datos aleatorios de personas.

## 3. Estructura del proyecto

El proyecto está organizado en dos paquetes principales:

### architecture

Contiene los elementos relacionados con el modelo y la abstracción del almacenamiento.

- `Person`: representa una persona mediante sus atributos `id` y `name`.
- `PersonStore`: interfaz que define las operaciones `loadAll()` y `add()`. Actúa como puerto de salida y permite trabajar con diferentes implementaciones de almacenamiento.

### infrastructure

Contiene las implementaciones concretas de `PersonStore`:

- `RandomPersonStore`: obtiene personas aleatorias utilizando RandomUser API.
- `SqlitePersonStore`: implementa el almacenamiento y recuperación de personas mediante SQLite.
- `MySqlPersonStore`: implementa el almacenamiento y recuperación de personas mediante MySQL.

La clase `Main` coordina el proceso: obtiene personas del origen de datos, las almacena en la base de datos y posteriormente las recupera para mostrarlas por consola.

## 4. Evolución de la implementación

La kata se ha repetido tres veces mediante las ramas `master`, `first-attempt` y `second-attempt`, manteniendo el mismo objetivo y una estructura equivalente.

En las tres repeticiones se ha seguido la misma secuencia de commits:

1. **initial-commit**

   Creación de la estructura inicial del proyecto.

2. **Implemented people retrieval from SQLite database**

   Se modifica `Main` para conectarse directamente a SQLite y ejecutar una consulta `SELECT * FROM people`.

   Los resultados obtenidos mediante `ResultSet` se transforman en objetos `Person`, utilizando los campos `id` y `name`.

   Para comprobar el funcionamiento de esta primera implementación, se creó manualmente un registro en la tabla `people` utilizando DB Browser for SQLite.

3. **Added random person generation and SQLite storage**

   Se modifica `Main` para utilizar `RandomPersonStore` como origen de datos y `SqlitePersonStore` como destino.

   Se generan cinco personas aleatorias, se almacenan en SQLite y posteriormente se recuperan para mostrarlas por consola.

4. **Update Main to use MySQL instead of SQLite**

   Se modifica `Main` para sustituir `SqlitePersonStore` por `MySqlPersonStore`.

   De esta manera, se cambia el mecanismo de persistencia utilizado sin modificar el flujo general de la aplicación.

Las tres ramas mantienen la misma secuencia de trabajo y permiten repetir el ejercicio con un alcance equivalente.

## 5. Configuración y ejecución

### Requisitos previos

- Tener instalado JDK 25.
- Tener IntelliJ IDEA.
- Tener Docker Desktop instalado y en ejecución.

### Preparación del entorno

El proyecto incluye un archivo `docker-compose.yaml` que configura los siguientes servicios:

- **MySQL 8.4:** servidor de base de datos, utilizando el puerto 3306.
- **Adminer:** herramienta para consultar y gestionar la base de datos desde el navegador, disponible en el puerto 8080.

Para iniciar los servicios:

1. Abrir Docker Desktop y esperar a que esté iniciado.
2. Abrir el proyecto en IntelliJ IDEA.
3. Abrir la terminal integrada de IntelliJ IDEA.
4. Situarse en el directorio raíz del proyecto y ejecutar:

   ```bash
   docker compose up
   ```

5. Esperar a que MySQL esté iniciado y disponible.

### Compilación desde IntelliJ IDEA

1. Abrir el proyecto desde IntelliJ IDEA.
2. Esperar a que Maven reconozca el archivo `pom.xml` y descargue las dependencias.
3. Comprobar que el Project SDK está configurado con JDK 25.
4. Recargar el proyecto Maven si es necesario.
5. Comprobar que el proyecto no presenta errores de compilación.

### Ejecución de la aplicación

Una vez iniciado MySQL mediante Docker Compose:

1. Abrir la clase `Main`.
2. Ejecutar el método `main`.
3. La aplicación obtiene cinco personas aleatorias mediante RandomUser API.
4. Almacena las personas obtenidas en MySQL.
5. Recupera los registros almacenados y los muestra por consola.

### Consulta de la base de datos

Para comprobar los datos almacenados se puede utilizar Adminer desde el navegador:

http://localhost:8080

Seleccionar MySQL como sistema de gestión y utilizar los datos de conexión definidos en `docker-compose.yaml`.

La base de datos utilizada por la aplicación se llama `people`.

La tabla `people` se crea automáticamente desde `MySqlPersonStore` si todavía no existe.

## 6. Verificación

La comprobación del funcionamiento se ha realizado mediante la ejecución de la aplicación y la consulta directa de las bases de datos.

Se han realizado las siguientes comprobaciones:

- Ejecución de la primera implementación y recuperación de registros almacenados previamente en SQLite.
- Obtención de personas aleatorias mediante RandomUser API.
- Almacenamiento de las personas obtenidas en SQLite.
- Sustitución del adaptador SQLite por el adaptador MySQL.
- Recuperación de los registros almacenados y visualización por consola.
- Consulta de la tabla `people` para comprobar que los registros generados por la aplicación se han insertado correctamente en MySQL.

En las últimas implementaciones se ha comprobado el contenido de la base de datos para verificar que los registros generados se encuentran almacenados correctamente.

## 7. Vídeo explicativo

[Vídeo explicativo de la Kata 6](https://youtu.be/CRTo_g0umZg)