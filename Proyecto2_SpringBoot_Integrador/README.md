# Proyecto 2: Spring Boot REST y Arquitectura en Capas

API REST de productos con tres capas: modelo, servicio y controlador.

## Requisitos
- JDK 17 o superior.
- Apache NetBeans con soporte Maven.
- Conexión a Internet la primera vez para descargar dependencias Maven.

## Ejecutar
Abrir esta carpeta como proyecto Maven en NetBeans y ejecutar `Proyecto2SpringBootIntegradorApplication`.

La API queda disponible en `http://localhost:8080/api/productos`.

## Probar GET
Abrir en el navegador:
`http://localhost:8080/api/productos`

## Probar POST
Enviar un POST a `http://localhost:8080/api/productos` con `Content-Type: application/json` y este cuerpo:
```json
{
  "nombre": "Monitor",
  "precio": 650000
}
```

Los productos se guardan en una lista en memoria. Al reiniciar la aplicación, los datos agregados se pierden.
