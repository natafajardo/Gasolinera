# Diccionario de datos

## `estaciones`

| Columna | Tipo | Obligatoria | Clave/restricción |
|---|---|---|---|
| `codigo` | `VARCHAR(20)` | Sí | PK, único |
| `nombre_comercial` | `VARCHAR(120)` | Sí | — |
| `direccion` | `VARCHAR(200)` | Sí | — |
| `telefono` | `VARCHAR(30)` | Sí | — |
| `fecha_apertura` | `DATE` | Sí | — |

## `fichas_facturacion`

| Columna | Tipo | Obligatoria | Clave/restricción |
|---|---|---|---|
| `codigo` | `VARCHAR(20)` | Sí | PK, único |
| `codigo_estacion` | `VARCHAR(20)` | Sí | FK y único |
| `serie_tickets` | `VARCHAR(20)` | Sí | — |
| `siguiente_numero` | `INT` | Sí | `CHECK > 0` |
| `texto_pie` | `VARCHAR(255)` | Sí | — |

## `surtidores`

| Columna | Tipo | Obligatoria | Clave/restricción |
|---|---|---|---|
| `codigo_equipo` | `VARCHAR(30)` | Sí | PK, único global |
| `codigo_estacion` | `VARCHAR(20)` | Sí | FK |
| `numero_visible` | `INT` | Sí | Único por estación, mayor que cero |
| `combustible` | `VARCHAR(40)` | Sí | — |
| `estado_servicio` | `VARCHAR(25)` | Sí | `ACTIVO`, `AVERIADO` o `FUERA_DE_SERVICIO` |
