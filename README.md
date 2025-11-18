# Sistema de Inventario Web

Aplicación web desarrollada en Java para gestionar entradas y salidas de productos en inventario.

## IDE utilizado
- Eclipse IDE for Enterprise Java Developers

## 🧑‍💻 Lenguaje de programación
- Java 11

## DBMS utilizado
- Microsoft SQL Server 2014

## Estructura del proyecto
- `/src`: Código fuente Java
- `/WebContent`: Archivos JSP y recursos web
- `/SCRIPTS`: Scripts SQL para crear y poblar la base de datos

## Pasos para correr la aplicación

1. Clona el repositorio:
   ```bash
   git clone https://github.com/TU_USUARIO/InventarioWebApp.git
2. Importa el proyecto en Eclipse como Dynamic Web Project.
3. Configura la conexión a la base de datos en DBUtil.java.
4. Ejecuta los scripts SQL en la carpeta SCRIPTS para crear la base de datos.
5. Inicia el servidor Apache Tomcat 9 desde Eclipse.
6. Accede a la aplicación en: http://localhost:8080/InventarioWebApp/
   