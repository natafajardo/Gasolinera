# Diccionario de datos

## `productos`

| Columna | Tipo | Obligatoria | Clave/restriccion |
|---|---|---|---|
| `referencia` | `VARCHAR(30)` | Si | PK y referencia comercial unica |
| `descripcion` | `VARCHAR(150)` | Si | Descripcion del producto |
| `precio_vigente` | `DECIMAL(10,2)` | Si | Mayor que cero |
| `estado_comercializacion` | `VARCHAR(15)` | Si | `ACTIVO` o `RETIRADO` |
| `modalidad` | `VARCHAR(12)` | Si | `ENVASADO` o `GRANEL`, estable |
| `formato_envase` | `VARCHAR(50)` | No | Obligatorio para envasados |
| `precision_pesada` | `TINYINT` | No | Entre 1 y 6 para granel |

## `empleados`

| Columna | Tipo | Obligatoria | Clave/restricción |
|---|---|---|---|
| `numero_interno` | `INT` | Sí | PK, mayor que cero |
| `documento_identidad` | `VARCHAR(30)` | Sí | Único |
| `nombre` | `VARCHAR(120)` | Sí | — |
| `contacto` | `VARCHAR(120)` | Sí | — |
| `fecha_incorporacion` | `DATE` | Sí | — |
| `codigo_estacion` | `VARCHAR(20)` | Sí | FK a `estaciones` |
| `numero_supervisor` | `INT` | No | FK autorreferente, opcional |

## `funciones_empleado`

| Columna | Tipo | Obligatoria | Clave/restricción |
|---|---|---|---|
| `id_funcion` | `INT` | Sí | PK |
| `numero_interno` | `INT` | Sí | FK a `empleados` |
| `tipo` | `VARCHAR(30)` | Sí | Cajero, expendedor, responsable o jefe |
| `fecha_inicio` | `DATE` | Sí | No anterior a la incorporación |
| `fecha_fin` | `DATE` | No | Igual o posterior al inicio |

Las tablas específicas contienen respectivamente `limite_devolucion`, `numero_acreditacion` y `caducidad_acreditacion`, `presupuesto_compras` y `nivel_autorizacion`.

## `clientes`

| Columna | Tipo | Obligatoria | Clave/restricción |
|---|---|---|---|
| `id` | `INT` | Sí | PK técnica |
| `codigo` | `VARCHAR(20)` | Sí | Único, referencia de negocio |
| `nombre` | `VARCHAR(120)` | Sí | No vacío |
| `telefono` | `VARCHAR(30)` | No | Teléfono opcional |
| `correo` | `VARCHAR(150)` | No | Correo opcional |
| `matricula` | `VARCHAR(20)` | Sí | Única |

Debe existir al menos uno de `telefono` y `correo`.

## `tarjetas_fidelizacion`

| Columna | Tipo | Obligatoria | Clave/restricción |
|---|---|---|---|
| `numero` | `VARCHAR(30)` | Sí | PK y referencia de negocio |
| `fecha_emision` | `DATE` | Sí | Fecha de emisión |
| `fecha_asignacion` | `DATE` | No | Obligatoria si hay titular |
| `id_cliente` | `INT` | No | FK y único cuando no es nulo |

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
