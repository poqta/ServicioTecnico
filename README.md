# Gestión de órdenes de servicio técnico

Práctica integradora – Desarrollo de Aplicaciones de Escritorio | Evaluación final del III corte.

Este proyecto consiste en una aplicación de escritorio que permite consultar las órdenes de servicio técnico registradas en una base de datos PostgreSQL. Su finalidad es facilitar la generación de un reporte general y un reporte por cliente, utilizando JavaFX y JasperReports.

## Tecnologías utilizadas

| Tecnología | Versión |
| --- | --- |
| Java (JDK) | 21 |
| JavaFX | 21.0.6 |
| Maven | Incluido mediante Maven Wrapper |
| PostgreSQL | Driver JDBC 42.7.13 |
| JasperReports | 7.0.3 |
| JasperReports PDF y JDT | 7.0.3 |
| Jaspersoft Studio | 7.0.8 |
| IntelliJ IDEA | Entorno de desarrollo |

Para el acceso a la base de datos se utilizó JDBC, con consultas parametrizadas mediante `PreparedStatement` y cierre automático de los recursos.

## Estructura del proyecto

```text
ServicioTecnico/
├── pom.xml
└── src/main/
    ├── java/ni/edu/uam/serviciotecnico/
    │   ├── controller/ReporteController.java
    │   ├── dao/
    │   │   ├── ClienteDAO.java
    │   │   └── OrdenServicioDAO.java
    │   ├── database/Conexion.java
    │   ├── model/
    │   │   ├── Cliente.java
    │   │   └── OrdenServicio.java
    │   ├── service/ReporteService.java
    │   ├── Launcher.java
    │   └── ReporteApplication.java
    ├── java/module-info.java
    └── resources/
        ├── ni/edu/uam/serviciotecnico/
        │   └── reportes-servicio.fxml
        └── reportes/
            ├── ReporteGeneralOrdenes.jrxml
            └── ReporteOrdenesCliente.jrxml
```

También se incluye el script `bdServicioTecnico.sql` y las capturas de las pruebas realizadas en la carpeta `evidencias`.

## 1. Configuración de la base de datos

Desde pgAdmin 4, abrir el Query Tool conectado a la base de datos `postgres` y ejecutar:

```sql
CREATE DATABASE bdservicio_tecnico;
```

Luego, conectarse a `bdservicio_tecnico` y ejecutar el archivo `bdServicioTecnico.sql`, que contiene la creación del schema `servicios`, las tablas `clientes` y `ordenes_servicio`, sus restricciones y los datos de prueba.

Se registraron 5 clientes y 15 órdenes con diferentes fechas, costos y estados (Pendiente, En proceso y Finalizada). El cliente con ID 5 no tiene órdenes, para comprobar la validación correspondiente.

## 2. Configuración de la conexión

La conexión se realiza desde la clase `Conexion.java` con los siguientes datos:

- URL: `jdbc:postgresql://localhost:5432/bdservicio_tecnico`
- Usuario: `postgres`
- Contraseña: variable de entorno `DB_PASSWORD`

Para configurar la contraseña en IntelliJ IDEA, entrar a **Run → Edit Configurations**, seleccionar la configuración de ejecución de la aplicación y agregar en **Environment variables**:

```text
DB_PASSWORD=tu_contraseña
```

La contraseña no está escrita directamente en el código y no debe incluirse en archivos compartidos del proyecto.

## 3. Ejecutar la aplicación

1. Abrir la carpeta del proyecto en IntelliJ IDEA como proyecto Maven.
2. Verificar que el SDK sea Java 21.
3. Recargar Maven para descargar las dependencias del archivo `pom.xml`.
4. Comprobar que PostgreSQL esté iniciado y que la variable `DB_PASSWORD` esté configurada.
5. Ejecutar la clase `Launcher.java`.

## 4. Funcionamiento de los reportes

| Reporte | Archivo JRXML | Parámetro |
| --- | --- | --- |
| General de órdenes de servicio | `ReporteGeneralOrdenes.jrxml` | No requiere parámetros |
| Órdenes de servicio por cliente | `ReporteOrdenesCliente.jrxml` | `P_ID_CLIENTE` (`java.lang.Integer`) |

El reporte general muestra todas las órdenes registradas, ordenadas por fecha e identificador. El segundo reporte muestra únicamente las órdenes del cliente ingresado y presenta su identificador y nombre. Ambos incluyen la cantidad total de órdenes y la suma de sus costos.

El filtro por cliente se realiza mediante el parámetro de JasperReports:

```sql
WHERE o.id_cliente = $P{P_ID_CLIENTE}
```

Los archivos JRXML se compilan desde `resources/reportes` utilizando `ReporteService.java`. Los reportes se llenan con los datos de PostgreSQL, se exportan a PDF en la carpeta temporal del sistema y se abren automáticamente con el visor predeterminado.

## 5. Pruebas realizadas

| Prueba | Resultado obtenido |
| --- | --- |
| Reporte general | Se genera el PDF con las 15 órdenes registradas |
| Cliente ID 1 | Carlos Martínez: 4 órdenes, total de 3,150.00 |
| Cliente ID 2 | María López: 4 órdenes, total de 4,200.00 |
| Cliente ID 5 | Alerta: el cliente no tiene órdenes de servicio |
| Campo vacío | Alerta: ingrese el ID del cliente |
| Entrada `abc` | Alerta: ingrese un número entero válido |
| Cliente ID 99 | Alerta: el cliente ingresado no existe |
| Entrada `-9` | Alerta: el ID debe ser un entero positivo |

El total esperado del reporte general, según los datos del script SQL, es de 13,600.00.

La aplicación también valida los identificadores iguales a cero y los errores de conexión o generación de reportes. El botón de reporte general no depende del contenido del campo ID del cliente.

Las capturas de ejecución y de las validaciones realizadas se encuentran en la carpeta `evidencias`.
