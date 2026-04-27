# Proyecto Bodega API - Rama Taller8

Este proyecto utiliza **Quarkus**, el framework Java "Supersonic Subatomic". Implementa un sistema de gestión de logística y créditos utilizando inyección de dependencias avanzada con Jakarta CDI.

## 🛠 Prerrequisitos del Software
Para garantizar el funcionamiento de la rama **Taller8**, el entorno debe cumplir con:
* **Java JDK 17+**: Requerido para las especificaciones de Jakarta EE y el runtime de Quarkus.
* **Apache Maven 3.9.12**: Gestionado a través del wrapper incluido (`./mvnw`).
* **Docker / Podman**: Necesario para la generación de imágenes nativas y ejecución de servicios de base de datos.
* **GraalVM**: (Opcional) Requerido para compilar ejecutables nativos de alto rendimiento localmente.

## 🚀 Ejecución y Empaquetado

### Modo Desarrollo
Ejecuta la aplicación en modo dev con recarga en vivo y acceso a la **Dev UI** (http://localhost:8081/q/dev/):
> **Nota:** El puerto configurado para este proyecto es el **8081**.
```shell script
./mvnw quarkus:dev


### RESTEasy JAX-RS

Easily start your RESTful Web Services

[Related guide section...](https://quarkus.io/guides/getting-started#the-jax-rs-resources)

Entendido. Aquí tienes el comando corregido y completo para actualizar tu `README.md` con los ejemplos de arquitectura de alta complejidad, integrando la información original del proyecto y los requisitos técnicos de la rama **Taller8**.

Copia y pega este bloque completo en tu terminal:

```bash
cat << 'EOF' > README.md
# Proyecto Bodega API - Rama Taller8

Este proyecto utiliza **Quarkus**, el framework Java "Supersonic Subatomic". Implementa un sistema de gestión de logística y créditos utilizando inyección de dependencias avanzada con Jakarta CDI.

## 🛠 Prerrequisitos del Software
Para garantizar el funcionamiento de la rama **Taller8**, el entorno debe cumplir con:
* **Java JDK 17+**: Requerido para las especificaciones de Jakarta EE y el runtime de Quarkus.
* **Apache Maven 3.9.12**: Gestionado a través del wrapper incluido (`./mvnw`).
* **Docker / Podman**: Necesario para la generación de imágenes nativas y ejecución de servicios de base de datos.
* **GraalVM**: (Opcional) Requerido para compilar ejecutables nativos de alto rendimiento localmente.

## 🚀 Ejecución y Empaquetado

### Modo Desarrollo
Ejecuta la aplicación en modo dev con recarga en vivo y acceso a la **Dev UI** (http://localhost:8081/q/dev/):
> **Nota:** El puerto configurado para este proyecto es el **8081**.
```shell script
./mvnw quarkus:dev
```

### Empaquetado y Ejecución (JVM)
El comando genera un archivo `quarkus-run.jar` en `target/quarkus-app/`:
```shell script
./mvnw package
java -jar target/quarkus-app/quarkus-run.jar
```

### Creación de Ejecutable Nativo
Puedes crear un binario nativo optimizado para contenedores:
```shell script
./mvnw package -Dnative -Dquarkus.native.container-build=true
```

---

TAREA 3: ApplicationScoped, Dependent y Singleton

### 1. @ApplicationScoped (Lógica Global Sin Estado)
Se instancia una vez para toda la vida de la aplicación.
* **Evaluador de Riesgo:** Algoritmos complejos para aprobar o denegar créditos en tiempo real.
* **Orquestador de Flujo de Pedidos:** Gestiona la máquina de estados de un pedido (Recibido -> Procesado -> Entregado).
* **Consolidador Contable:** Ejecuta cierres de caja y resúmenes de ventas de todas las sucursales.
* **Gestor de Plantillas Dinámicas:** Mantiene en memoria plantillas pre-compiladas de facturas y contratos.
* **Middleware de Seguridad (RBAC):** Intercepta solicitudes para validar permisos basados en roles.
* **Agregador de Métricas de Negocio:** Centraliza datos de rendimiento para tableros de control gerencial.
* **Controlador de Integración ERP:** Maneja la sincronización con sistemas externos como SAP o Dynamics.

### 2. @Dependent (Procesamiento Aislado y Utilidades)
La instancia se crea cada vez que se inyecta y muere con su padre.
* **Generador de Firma Digital:** Crea sellos criptográficos únicos para un comprobante específico.
* **Procesador de Carga de Archivos:** Maneja el flujo de datos de un archivo binario durante su subida.
* **Calculadora de Impuestos Multiregión:** Cálculos tributarios que varían según la ubicación del cliente.
* **Validador de Integridad de Carrito:** Comprueba stock y precios justo antes de confirmar el pago.
* **Conversor de Divisas:** Realiza conversiones basadas en la tasa de cambio exacta del momento.
* **Parser de Mensajería:** Transforma tramas de datos de dispositivos (scanners) a objetos Java.
* **Adaptador de Notificación:** Formatea mensajes personalizados con datos específicos del cliente.

### 3. @Singleton (Gestión de Recursos Críticos)
Instancia única absoluta sin proxies de cliente; ideal para control de hardware o recursos compartidos.
* **Manejador de Cola de Impresión:** Controla el acceso físico a impresoras térmicas de tickets.
* **Gestor de Sockets de Sensores:** Mantiene conexiones únicas con dispositivos IoT de la bodega.
* **Cache de Nivel 2:** Almacena la estructura del catálogo en RAM para acceso de latencia cero.
* **Generador de Secuencias Atómicas:** Garantiza números de factura correlativos y únicos.
* **Controlador de Tareas Programadas:** Administra la ejecución de procesos de respaldo (Cron jobs).
* **Bóveda de Claves en Memoria:** Almacena certificados SSL y llaves de cifrado de forma segura.
* **Monitor de Salud del Clúster:** Supervisa la carga y el estado de los nodos del servidor.

---

## Guías del Proyecto
- **RESTEasy Classic JSON-B:** Soporte de serialización para servicios REST.
- **Hibernate ORM con Panache:** Persistencia simplificada para la base de datos.
- **SmallRye JWT:** Seguridad basada en tokens para acceso a la API.
EOF
```
