# notifications-library – Backend Challenge

Librería Java para el envío de notificaciones **Email, SMS y Push**,  
diseñada bajo principios de **arquitectura hexagonal**, **desacoplamiento** y **extensibilidad**.

El proyecto se distribuye como un **jar ejecutable** con un ejemplo CLI incluido y soporte Docker para facilitar su validación.

---

## Objetivo del proyecto

El foco principal fue construir un motor de notificaciones:

- Extensible a nuevos canales
- Independiente de proveedores externos
- Preparado para ejecución síncrona y asíncrona
- Robusto ante fallos en envíos batch
- Diseñado priorizando claridad sobre complejidad innecesaria

---

## Arquitectura utilizada

Se implementó **Arquitectura Hexagonal (Ports & Adapters)** para separar claramente responsabilidades.

src/main/java
├── domain
├── application
├── infrastructure
└── start


### Domain
Contiene:
- `Notification` (sealed interface)
- `EmailNotification`, `SmsNotification`, `PushNotification`
- `NotificationResult`

Define el modelo y reglas de negocio.

---

### Application
Contiene:
- `NotificationSender`
- `AsyncNotificationSender`
- `NotificationChannel<T>`
- `ChannelsRegistry`
- `NotificationConfig` (Builder)

Orquesta el flujo de envío y resuelve dinámicamente el canal correspondiente.

---

### Infrastructure
Contiene:
- Implementaciones concretas de providers (Mailgun, Twilio, FCM simulados)
- Validadores específicos por canal

Infraestructura implementa detalles técnicos externos sin afectar el core.

---

## Decisiones de diseño

- Se utilizó **arquitectura hexagonal** para mantener el core desacoplado de detalles externos.
- Se implementó un **ChannelsRegistry** para resolver dinámicamente el canal según el tipo de notificación.
- Se utilizó una **sealed interface (`Notification`)** para limitar explícitamente los tipos soportados.
- Se creó un objeto `NotificationResult` para evitar el uso de excepciones como flujo normal de control.
- Se implementó soporte **asíncrono con CompletableFuture** mediante un wrapper (`AsyncNotificationSender`).
- Se incluyó soporte Docker con build multi-stage para facilitar ejecución sin depender de Maven local.

---

## Decisión arquitectónica importante

### ¿Por qué `NotificationChannel` está en `application` y no en `infrastructure`?

`NotificationChannel` representa la **orquestación del caso de uso de envío**, no la integración externa.

Un canal:

- Ejecuta validaciones
- Invoca el provider correspondiente
- Maneja el resultado
- Encapsula la lógica del flujo de envío

El provider (infraestructura) solo ejecuta la comunicación externa.

Si `NotificationChannel` viviera en infraestructura:

- La lógica de aplicación dependería de detalles técnicos
- Se rompería el principio de inversión de dependencias
- El core dejaría de ser independiente

Por eso:

- `NotificationChannel` pertenece a la capa de **application**
- `EmailProvider`, `SmsProvider`, etc., pertenecen a **infrastructure**

Esto mantiene el core desacoplado y extensible.

---

## Patrones de diseño utilizados

### Creacionales
- **Builder** → `NotificationConfig` para construir el sender configurado

### Estructurales
- **Registry Pattern** → `ChannelsRegistry`
- **Adapter** → Providers externos simulados

### Comportamiento
- **Strategy** → Cada `NotificationChannel` encapsula su lógica
- **Decorator** → `AsyncNotificationSender` envuelve al sender síncrono
- **Fail-fast Validation** → Validadores específicos por canal

---

Ejemplo de uso
```java
NotificationSender sender = NotificationConfig.builder()
        .withEmail(notification ->
                NotificationResult.sent("EMAIL", "id-123"))
        .withSms(notification ->
                NotificationResult.sent("SMS", "id-456"))
        .withPush(notification ->
                NotificationResult.sent("PUSH", "id-789"))
        .buildSender();

sender.send(new EmailNotification(
        "user@mail.com",
        "Welcome",
        "Hello from notifications-library"
));
```

## Soporte Asíncrono

La ejecución asíncrona se implementa mediante `CompletableFuture`, utilizando un wrapper que encapsula el sender síncrono.

```java
NotificationAsyncSender asyncSender =
        new AsyncNotificationSender(sender);

asyncSender.sendAsync(notification);
```
---

También se soporta envío batch sin interrupción ante fallos individuales:

```java
List<NotificationResult> results =
asyncSender.sendAllAsync(notifications).join();
```
En caso de que una notificación falle, el resto del batch continúa ejecutándose.
---

## Testing

El proyecto incluye pruebas unitarias utilizando:

- **JUnit 5**

Las pruebas están enfocadas en:

- Validación por canal (`EmailValidator`, `SmsValidator`, `PushValidator`)
- Resolución dinámica de canales mediante `ChannelsRegistry`
- Manejo correcto de `NotificationResult`
- Comportamiento asíncrono con `CompletableFuture`
- Aislamiento de fallos en envíos batch

El objetivo de los tests es garantizar que la lógica de aplicación permanezca desacoplada de infraestructura y que el flujo de envío sea predecible y robusto.

---

## Build local

Para compilar y generar el jar ejecutable:

```bash
mvn clean package
```
Para ejecutar la aplicación:

java -jar target/notifications-library-1.0.0.jar

---

## Docker

El proyecto incluye un **Dockerfile multi-stage** que compila el proyecto dentro del contenedor.

Construir la imagen

```bash
docker run notifications-demo

```
No es necesario tener Maven instalado localmente para ejecutar el contenedor.

## Seguridad y credenciales 
- No se hardcodean credenciales dentro del core.
- La configuración de providers debe realizarse externamente
- En un entorno productivo se recomienda:
- Variables de entorno
- Secret managers (AWS Secrets Manager, Azure Key Vault, HashiCorp Vault, etc.)
- Configuración externalizada

---

## Extensibilidad 

Para agregar un nuevo canal de notificacion:
1. Crear un nuevo tipo que implemente **Notificacion**
2. Implementar **NotificationChannel<T>** con su lógica y estrategia correspondiente
3. Registrar el canal **NotificationConfig**
No es necesario modificar el core existente. 

---
## Tecnologías

- Java 21
- Maven
- Docker
- JUnit 5

---

## Autor
**Mariano Amigo**
Java Backend Developer
