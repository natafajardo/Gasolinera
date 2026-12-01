# Research — 03 clientes

- Estado: investigado
- Modo: manual (`$rpi requirements/03-clientes.md`)
- Fecha de revisión: 2026-12-01
- Requerimiento: `requirements/03-clientes.md`

## Fuentes revisadas

- `requirements/03-clientes.md`: clientes, compras anónimas, tarjetas, relación opcional uno a uno y datos de demostración.
- `context.md`: JDK 21, consola Java sin paquetes ni dependencias, JSON activo, CSV heredado y no usar CRUD JDBC en fase 1.
- `style.md`: solución sencilla de nivel junior, sin capas o patrones innecesarios.
- `AGENTS.md`: alcance incremental, comentarios pedagógicos con la explicación y la decisión de diseño, actualización de entregables y validación de compilación.
- `deliverables/SPEC.md`: entregables afectados y actualización incremental.
- Código relevante: `src/Cliente.java`, `src/ClienteGestor.java`, `src/Pago.java`, `src/PagoGestor.java`, `src/Almacenamiento.java`, `src/AlmacenamientoJSON.java`, `src/AlmacenamientoCSV.java`, `src/JsonTraductor.java`, `src/Main.java` y `src/Menu.java`.
- Persistencia y documentación: `data/clientes.csv`, `datos/clientes.json`, `sql/01_esquema.sql`, `sql/03_datos.sql`, `sql/04_comprobaciones.sql` y los entregables Markdown.

## Estado inicial y evidencias

- Git HEAD: `724d46a8dd556df20b28de46921bd1add2548852`.
- Cambios locales al iniciar: ninguno; se conservan las ejecuciones RPI anteriores de estaciones y empleados.
- JDK detectado: `java 21.0.9`, `javac 21.0.9`.
- No existe `pom.xml`, `build.gradle` ni wrapper. La compilación prevista es `javac -encoding UTF-8 -d <directorio> src/*.java`.
- Compilación de línea base con todas las fuentes Java: correcta (`javac` terminó con código 0).
- No se localizaron pruebas automatizadas.
- `Cliente` usa actualmente `id`, nombre, teléfono y matrícula; `id` funciona como identificador técnico y todavía no existe un código de cliente de negocio.
- `ClienteGestor` exige teléfono y matrícula, genera el `id`, persiste mediante `Almacenamiento` y busca por nombre, teléfono o matrícula.
- `Pago` y `PagoGestor` exigen un cliente existente; esto no cubre compras sin cliente registrado.
- El almacenamiento JSON manual solo persiste clientes y pagos en sus formatos actuales; el CSV heredado usa cuatro columnas y debe seguir siendo legible.
- `sql/01_esquema.sql` todavía no contiene tablas de clientes, tarjetas ni compras/pagos; `sql/03_datos.sql` contiene datos de estaciones y empleados.

## Hallazgos y decisiones para el plan

1. Se añadirá un código de cliente de negocio separado del `id` técnico. Se conservará el `id` para no romper las referencias actuales de pagos y la compatibilidad con los JSON/CSV existentes.
2. Se propone una entidad sencilla `TarjetaFidelizacion` con número único, fecha de emisión y fecha de asignación opcional. La relación se mantendrá con una referencia opcional desde la tarjeta al cliente y validación en el gestor para impedir dos tarjetas por cliente o dos titulares por tarjeta.
3. Para los medios de contacto se conservará el teléfono actual como opcional y se añadirá un contacto alternativo sencillo (correo) también opcional; al menos uno deberá estar informado para que el cliente sea localizable. Esta decisión queda reflejada en el plan y en la documentación.
4. Las compras sin cliente se representarán con `idCliente` opcional en el pago/compra. Se mantendrá la validación para clientes registrados cuando se indique un cliente y se añadirá una operación de alta anónima sin inventar un cliente.
5. Se mantendrán CSV y JSON compatibles mediante lectura tolerante de los campos antiguos y escritura del nuevo formato; antes de cambiar el formato se revisará la migración existente para no romperla.
6. La garantía de unicidad y la cardinalidad uno a uno se reflejarán en SQL con `UNIQUE` y claves foráneas, y también en el gestor Java para el flujo de consola.

## Entregables afectados

- `src/`: modelo de cliente y tarjeta, gestión, almacenamiento JSON/manual, traducción, pagos y menú.
- `sql/01_esquema.sql`: tablas y restricciones de clientes, tarjetas y relación con compras/pagos.
- `sql/03_datos.sql`: clientes con y sin tarjeta y tarjetas sin asignar.
- `sql/04_comprobaciones.sql`: unicidad, relación opcional uno a uno y compra anónima.
- `deliverables/modelo-relacional.md`, `diccionario-datos.md`, `modelo-java.md`, `reglas-negocio.md` y `comprobaciones.md`: añadir únicamente las secciones de clientes y tarjetas, y actualizar la regla de compra anónima.
- `deliverables/auditoria-ia.md`: registrar la decisión sobre identificadores, contactos y relación uno a uno.
- `README.md` o `src/README.md` solo si cambian las instrucciones de demostración.

## Dudas y límites

- `requirements/03-clientes.md` referencia `requirements/00-alcance.md`, pero ese fichero no existe. Se adopta el alcance general indicado por `context.md`, `style.md`, `AGENTS.md` y `deliverables/SPEC.md`, siguiendo el criterio de las ejecuciones RPI anteriores.
- No se implementará CRUD mediante JDBC ni funcionalidad de productos, proveedores, campañas, devoluciones, incidencias o historial de precios.
- La ejecución de SQL contra MySQL dependerá de que el servicio esté disponible; como mínimo se hará compilación Java y validación aislada del flujo afectado.
