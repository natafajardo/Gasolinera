# Implementation — 04 productos

- Estado: completado con limitaciones documentadas
- Modo: implement
- Fecha: 2026-12-01
- Plan aplicado: `.rpi/04-productos-20261201/plan.md`

## Cambios realizados

- Añadidos `Producto`, `ProductoEnvasado`, `ProductoGranel`, `EstadoProducto` y `ProductoGestor`.
- Añadida `LineaTicket`, que reutiliza el cálculo común y delega la validación de cantidad en cada modalidad.
- Añadida `DemoProductos` sin dependencia de MySQL.
- Añadida la tabla `productos`, cinco datos de ejemplo y comprobaciones SQL.
- Actualizados los entregables de modelo relacional, diccionario, modelo Java, reglas, comprobaciones, README y auditoría.
- No se modificaron CSV, JSON, `Main`, `Menu`, almacenamiento existente ni operaciones JDBC.

## Criterios verificados

- Referencias comerciales únicas mediante `ProductoGestor` y clave primaria SQL.
- Precio positivo, descripción obligatoria y estado `ACTIVO`/`RETIRADO`.
- Modalidades estables y diferenciadas.
- Rechazo de `1.5` unidades envasadas.
- Aceptación de `0.375` para granel con precisión de tres decimales.
- Cálculo monetario común a dos decimales con `RoundingMode.HALF_UP`.
- Rechazo de venta de productos retirados.

## Comandos y resultados

- `javac -encoding UTF-8 -d .rpi/04-productos-20261201/demo-out src/*.java`: correcto.
- `java -cp .rpi/04-productos-20261201/demo-out DemoProductos`: correcto; mostró `6.50`, `4.69` y el rechazo esperado de `1.5`.
- `git diff --check`: correcto.
- `git diff --name-only -- data datos`: sin cambios en CSV ni JSON.

## Pendientes y limitaciones

- No se ejecutó MySQL ni `sql/04_comprobaciones.sql` contra un servidor; no había cliente `mysql`/`mariadb` disponible. La validación SQL queda documentada como pendiente.
- No se implementaron ventas completas, pagos de tienda, devoluciones ni historial de precios, porque pertenecen a requerimientos posteriores.
- No existe suite automatizada en el proyecto.
