# 💳 Payment System API

## 🚀 Descripción

Sistema backend para gestión de pagos que simula el flujo real de procesamiento (tipo Stripe / MercadoPago).

Permite crear pagos, procesarlos y manejar estados de forma consistente.

---

## 🧠 Funcionalidades

* Crear pagos (`PENDING`)
* Confirmar pagos (`PAID` / `FAILED`)
* Consultar estado de pago
* Validación de reglas de negocio
* Manejo global de errores
* Documentación con Swagger

---

## 🔄 Flujo de negocio

```
Order → Payment → PENDING → PAID / FAILED
```

---

## ⚙️ Tecnologías

* Java 17
* Spring Boot 3
* Spring Data JPA
* PostgreSQL
* SpringDoc OpenAPI (Swagger)

---

## 📡 Endpoints principales

### Crear pago

POST /payments

```json
{
  "orderId": 1,
  "amount": 100.0
}
```

---

### Confirmar pago

POST /payments/{id}/confirm

---

### Obtener pago

GET /payments/{id}

---

## ⚠️ Reglas de negocio

* Un pago siempre inicia en `PENDING`
* Solo pagos `PENDING` pueden procesarse
* `PAID` y `FAILED` son estados finales
* No se permite reprocesar pagos

---

## ❗ Manejo de errores

Respuestas claras y consistentes:

```json
{
  "message": "Payment already processed",
  "timestamp": "2026-04-21T12:00:00"
}
```

---

## 📚 Documentación

Swagger disponible en:

http://localhost:8080/swagger-ui.html

---

## 🧪 Testing manual

Puedes probar todos los endpoints directamente desde Swagger.

---

## 🎯 Objetivo del proyecto

Demostrar:

* Diseño de APIs REST profesionales
* Manejo de lógica de negocio real
* Buenas prácticas en Spring Boot
* Preparación para entornos productivos

---

## 👨‍💻 Autor

Backend Developer con foco en Java + Spring Boot
