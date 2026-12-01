# Implementación — 03 clientes

- Estado: implementado con validación local
- Modo: manual; aprobación recibida mediante `$rpi implement 03-clientes-20261201`
- Fecha: 2026-12-01
- Plan aplicado: `plan.md`

## Cambios realizados

- `Cliente` conserva el ID técnico y añade código de negocio y correo.
- `TarjetaFidelizacion` y `TarjetaGestor` permiten emitir tarjetas sin titular y asignarlas una sola vez por cliente.
- `Almacenamiento`, `AlmacenamientoJSON` y `JsonTraductor` persisten tarjetas en `datos/tarjetas.json` y leen clientes JSON antiguos usando valores compatibles.
- `Pago` y `PagoGestor` aceptan `idCliente` nulo para compras anónimas.
- `Menu` incorpora alta, asignación y listado de tarjetas, y una opción de compra sin cliente.
- `sql/01_esquema.sql`, `sql/03_datos.sql` y `sql/04_comprobaciones.sql` incluyen clientes, tarjetas y pagos anónimos.
- Se actualizaron los entregables afectados con el modelo, reglas, diccionario, comprobaciones y auditoría.
- Se añadieron comentarios pedagógicos en las validaciones nuevas, explicando su funcionamiento y la decisión de diseño.

## Criterios verificados

- Código de cliente separado del ID técnico: correcto.
- Contacto por teléfono o correo: correcto en `ClienteGestor` y SQL.
- Compra sin cliente: correcto en Java, JSON y SQL.
- Tarjeta sin titular y cliente sin tarjeta: cubierto por el modelo y los datos SQL.
- Relación uno a uno: rechazo verificado en la prueba aislada y restricción `UNIQUE` en SQL.
- Compatibilidad CSV/JSON: lectura CSV existente y lectura del JSON actual verificadas mediante arranque de `Main`.

## Validaciones ejecutadas

- `javac -encoding UTF-8 -d <directorio-temporal> src/*.java`: correcto.
- Prueba aislada temporal de persistencia, tarjeta, compra anónima y compatibilidad CSV: `RPI03_OK`.
- Arranque de `Main` con opción `0`: correcto; se cargaron los datos existentes y el menú terminó normalmente.
- `git diff --check`: correcto.
- MySQL: no ejecutado; no se inició ningún servicio externo durante esta ejecución.

## Pendientes o limitaciones

- Las comprobaciones SQL deben ejecutarse contra MySQL cuando el servicio esté disponible.
- Los CSV heredados mantienen su formato original de cuatro campos; los nuevos campos de cliente se conservan en JSON y en el modelo SQL.
