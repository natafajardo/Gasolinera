# Research — 04 productos

- Estado: completado
- Modo: manual (`$rpi requirements/04-productos.md`)
- Fecha de revisión: 2026-12-01
- Requerimiento: `requirements/04-productos.md`
- Commit inicial: `b509d21f8b087a465ec001ba926253982c8debfb`

## Fuentes revisadas

- `requirements/04-productos.md`: referencia única del alcance funcional.
- `AGENTS.md`, `context.md`, `style.md`: Java 21, paquete por defecto, solución sencilla, sin dependencias y sin CRUD JDBC.
- `deliverables/SPEC.md`: entregables afectados y demostración Java exigida.
- `src/Main.java`, `src/Menu.java`: punto de entrada y menú actuales.
- `src/Pago.java`, `src/PagoGestor.java`: uso existente de `BigDecimal`, validación positiva y escala monetaria.
- `src/Almacenamiento.java`, `src/AlmacenamientoJSON.java`, `src/AlmacenamientoCSV.java`, `src/JsonTraductor.java`: contratos y formatos que deben conservarse.
- `sql/01_esquema.sql`, `sql/03_datos.sql`, `sql/04_comprobaciones.sql`: esquema y carga incremental actuales.
- `deliverables/modelo-relacional.md`, `diccionario-datos.md`, `modelo-java.md`, `reglas-negocio.md`, `comprobaciones.md`, `README.md`: documentación que debe ampliarse de forma incremental.

## Estado inicial y evidencias

- No existen clases Java de producto, línea de ticket ni catálogo.
- No existe tabla `productos` ni ninguna tabla de líneas de venta en `sql/01_esquema.sql`.
- El menú actual no tiene una operación de demostración de productos.
- `Almacenamiento` solo expone persistencia para clientes, pagos, tarjetas, estaciones y empleados; añadir productos al JSON no está exigido por este requerimiento.
- La compilación de línea base fue correcta con `javac -encoding UTF-8 -d <directorio-temporal> src/*.java` usando JDK 21.0.9.
- `git status --short` no mostró cambios locales al comenzar.

## Hallazgos y decisiones para el plan

1. Usar `BigDecimal` para precios, cantidades e importes. El importe común se redondeará a dos decimales con `RoundingMode.HALF_UP`.
2. Representar las modalidades estables mediante una clase base `Producto` y dos clases concretas: `ProductoEnvasado` y `ProductoGranel`. La línea de ticket dependerá de `Producto`, de modo que no duplique decisiones por modalidad.
3. Envasado validará cantidades enteras positivas; granel validará cantidades positivas con una precisión configurable en el producto. El formato de envase será obligatorio solo para envasados.
4. Una clase `ProductoGestor` mantendrá referencias únicas durante la demostración Java y validará altas de productos retirados sin perder su identidad. No se añadirá persistencia JSON porque el requerimiento pide una demostración sin MySQL y el contrato de almacenamiento actual no contempla productos.
5. SQL tendrá una tabla `productos` con referencia única, modalidad, descripción, precio vigente, estado, formato y precisión de pesada, incluyendo `CHECK` coherentes. No se implementarán ventas, tickets completos, pagos de tienda ni historial de precios: pertenecen a requerimientos posteriores.

## Entregables afectados

- `sql/01_esquema.sql`: tabla `productos`.
- `sql/03_datos.sql`: productos de ejemplo, incluyendo envasados, granel y retirado.
- `sql/04_comprobaciones.sql`: consultas y casos de validación del catálogo.
- `deliverables/modelo-relacional.md`: entidad y restricciones de productos.
- `deliverables/diccionario-datos.md`: columnas de `productos`.
- `deliverables/modelo-java.md`: modalidades, `LineaTicket` y cálculo común.
- `deliverables/reglas-negocio.md`: reglas de referencias, estado, cantidades y redondeo.
- `deliverables/comprobaciones.md`: compilación y demostración de ambas modalidades.
- `README.md`: instrucciones de la demostración Java.
- `deliverables/auditoria-ia.md`: intervención de diseño y comprobación de esta ejecución.

## Dudas y límites

- Aunque `requirements/04-productos.md` menciona `requirements/00-alcance.md`, el alcance vigente se considera definido por `AGENTS.md`, `context.md`, `style.md` y `deliverables/SPEC.md`, según la aclaración del usuario. No se requiere ese archivo para esta ejecución.
- El requerimiento no fija una precisión concreta para granel. El plan propone almacenarla por producto y usar tres decimales en los datos de demostración; la decisión podrá ajustarse antes de implementar si se proporciona una regla común distinta.
- La preparación de tickets se limita a una línea reutilizable y su cálculo. La entidad venta/ticket completa queda expresamente fuera para no anticipar `requirements/07-ventas-pagos.md`.
