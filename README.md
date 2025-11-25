# 📚 README.md: Store Inventory Management API

Este proyecto implementa un sistema de gestión de inventario y ventas para una tienda, desarrollado bajo el framework **Spring Boot (Java)**. La arquitectura está diseñada bajo el **Principio de Responsabilidad Única (SRP)** para garantizar la escalabilidad y la fácil mantenibilidad.

---

## 🚀 1. Stack Tecnológico y Arquitectura

| Componente | Versión | Descripción |
| :--- | :--- | :--- |
| **Java** | 17+ | Lenguaje principal de desarrollo. |
| **Spring Boot** | 4.0.x | Framework para el desarrollo de la API REST. |
| **Base de Datos** | H2 Database | Base de datos en memoria (solo para desarrollo y pruebas). |
| **Persistencia** | Spring Data JPA / Hibernate | Manejo de entidades y base de datos. |
| **Pruebas** | JUnit 5 / Mockito | Pruebas Unitarias para la lógica de negocio (capa Service). |
| **Utilidades** | Lombok | Reducción de *boilerplate code* (`@Getter`, `@Setter`, etc.). |

### Estructura de Servicios (SRP)

El proyecto utiliza tres servicios especializados, siguiendo el Principio de Responsabilidad Única (SRP):

1.  **`InventoryService`**: Gestión de stock físico (reducir/aumentar cantidad).
2.  **`SalesAndStatisticsService`**: Registro de ventas y cálculo de métricas financieras.
3.  **`OrderManagementService`**: Gestión del ciclo de vida de las solicitudes de pedido (`PENDING`, `RECEIVED`).

---

## ⚙️ 2. Configuración y Ejecución Local

### Prerrequisitos

* JDK 17 o superior.
* Maven 3.6 o superior.

### Pasos para Ejecutar

1.  **Compilar y Ejecutar:**
    ```bash
    # Ejecuta todas las pruebas y arranca la aplicación en modo desarrollo
    mvn spring-boot:run
    ```

La aplicación estará disponible en **`http://localhost:8080`**.

### Inicialización de la Base de Datos

* El archivo `data.sql` carga automáticamente los productos iniciales (`pencil`, `aspirin`, etc.).
* Para acceder a la consola H2 (mientras la aplicación está corriendo): **`http://localhost:8080/h2-console`**

---

## 🎯 2. Endpoints de la API REST

Todos los *endpoints* operan bajo el puerto **8080**.

### 2.1 Gestión de Productos y Ventas (`/api/products`)

| Método | Endpoint | Descripción | Ejemplo de Body |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/products` | Lista todo el inventario de productos. | N/A |
| `POST` | `/api/products/sell` | **Venta de unidades.** Reduce el stock, registra la venta y **activa automáticamente un `OrderRequest`** si el stock cae por debajo del mínimo. | `{"productName": "pencil", "quantity": 5}` |

### 2.2 Gestión de Pedidos (`/api/orders`)

| Método | Endpoint | Descripción | Ejemplo de Body |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/orders/pending` | Lista todas las solicitudes de pedido que están en estado `PENDING`. | N/A |
| `POST` | `/api/orders/receive` | **Confirma la recepción de un pedido.** Marca el `OrderRequest` como `RECEIVED` y delega al `InventoryService` para aumentar el stock del producto. | `{"idRequest": 1}` |

### 2.3 Métricas de la Tienda (`/api/statistics`)

| Método | Endpoint | Descripción | Ejemplo de Body |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/statistics` | Retorna las métricas clave: Producto más vendido, Producto menos vendido, Ingreso total (`totalRevenue`) y Promedio de ventas. | N/A |

---

## 🧪 4. Pruebas Unitarias

El proyecto utiliza **JUnit 5** y **Mockito** para garantizar que la lógica de negocio funcione correctamente.

Para ejecutar todas las pruebas de servicio:

```bash
mvn test