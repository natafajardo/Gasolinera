# Plan — 04 productos

- Estado: implementado
- Modo: manual
- Fuentes: `requirements/04-productos.md`, `AGENTS.md`, `context.md`, `style.md`, `deliverables/SPEC.md` y `research.md` (alcance confirmado por el usuario)
- Fecha de revisión: 2026-12-01
- Commit de referencia: `b509d21f8b087a465ec001ba926253982c8debfb`

## Alcance

Implementar el catálogo y el cálculo de líneas de producto en Java, añadir el modelo SQL y actualizar únicamente la documentación y comprobaciones afectadas. Quedan fuera las ventas completas, pagos de tienda, devoluciones, historial de precios y CRUD JDBC.

## Diseño previsto

- `Producto.java`: estado común inmutable, referencia, descripción y precio vigente; validación común y redondeo monetario compartido.
- `ProductoEnvasado.java`: formato de envase y cantidades enteras positivas.
- `ProductoGranel.java`: precisión de pesada y cantidades decimales positivas dentro de esa precisión.
- `EstadoProducto.java`: estados `ACTIVO` y `RETIRADO`, conservando referencias retiradas.
- `ProductoGestor.java`: registro en memoria y unicidad de referencia para la demostración.
- `LineaTicket.java`: recibe cualquier `Producto`, valida la cantidad mediante polimorfismo y calcula el importe redondeado sin duplicar la lógica del ticket.
- `DemoProductos.java`: demostración ejecutable sin MySQL de un envasado, un granel, importes y rechazo de `1.5` unidades envasadas.
- SQL: tabla `productos` con modalidad estable, condiciones de formato/precisión y precio positivo.

## Pasos de implementación

1. Crear las clases Java del dominio y las validaciones comunes, con comentarios pedagógicos solo donde expliquen el polimorfismo o el redondeo.
2. Crear `LineaTicket` y la demostración aislada; mantener `Main`, `Menu`, CSV y JSON sin cambios funcionales salvo que sea necesario documentar la ejecución.
3. Añadir `productos` a `sql/01_esquema.sql`, cinco o más datos de ejemplo a `sql/03_datos.sql` y comprobaciones/casos de error separados en `sql/04_comprobaciones.sql`.
4. Actualizar incrementalmente las secciones de modelo relacional, diccionario, modelo Java, reglas de negocio, comprobaciones, README y auditoría.
5. Compilar todas las clases con JDK 21 y ejecutar `java -cp <salida> DemoProductos`.
6. Revisar que no se hayan alterado los formatos `clientes.json`, `pagos.json`, CSV ni las tablas/triggers existentes.

## Matriz de aceptación

| Criterio | Evidencia prevista |
|---|---|
| Referencia única, descripción, precio > 0 y estado | `ProductoGestor`, constructores y `UNIQUE`/`CHECK` SQL |
| Productos retirados identificables | `EstadoProducto.RETIRADO` y dato SQL retirado |
| Modalidad estable | clases concretas y `CHECK` de modalidad |
| Envasado entero positivo | validación de `ProductoEnvasado`; demostración de rechazo de `1.5` |
| Granel decimal con precisión | validación de `ProductoGranel` y dato con tres decimales |
| Importe monetario común | `LineaTicket` y `HALF_UP` a dos decimales |
| Ticket sin duplicar decisiones | `LineaTicket` depende de `Producto`, no de cada clase concreta |
| Demostración sin MySQL | ejecución de `DemoProductos` |
| Compatibilidad existente | compilación completa y revisión de CSV/JSON; no modificar sus formatos |

## Validación prevista

- `javac -encoding UTF-8 -d .rpi/04-productos-20261201/out src/*.java`
- `javac -encoding UTF-8 -d .rpi/04-productos-20261201/demo-out src/*.java`
- `java -cp .rpi/04-productos-20261201/demo-out DemoProductos`
- Revisión de `git diff --check`.
- Si MySQL está disponible, ejecución de los scripts en una base vacía y de `sql/04_comprobaciones.sql`; si no, informar de esa validación no realizada.

## Decisión requerida

Aprobar este plan para comenzar Implement. La única decisión abierta es la precisión por defecto de los datos de ejemplo de granel: se propone tres decimales, manteniendo la precisión como propiedad de cada producto.
