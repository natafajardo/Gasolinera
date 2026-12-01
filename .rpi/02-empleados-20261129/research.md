# Research — 02 empleados

- Estado: completado
- Modo: manual (`$rpi requirements/02-empleados.md`)
- Fecha de revisión: 2026-11-29
- Requerimiento: `requirements/02-empleados.md`

## Fuentes revisadas

- `requirements/02-empleados.md`: datos del empleado, funciones con condiciones y periodos, recuperación de funciones, supervisión y ejemplos exigidos.
- `context.md`: JDK 21, aplicación Java de consola sin paquetes ni dependencias, JSON activo, CSV heredado, límites de compatibilidad y prohibición de CRUD JDBC.
- `style.md`: nivel junior, colecciones y clases sencillas, evitar capas y abstracciones innecesarias.
- `AGENTS.md`: desarrollo incremental, actualización de entregables, scripts SQL y compilación después de cada requerimiento.
- `deliverables/SPEC.md`: entregables relacional, diccionario, Java, reglas, comprobaciones, auditoría y scripts `sql/01` a `sql/04`.
- Código actual relevante: `src/Estacion.java`, `src/EstacionGestor.java`, `src/EstacionesDatos.java`, `src/Almacenamiento.java`, `src/AlmacenamientoJSON.java`, `src/JsonTraductor.java`, `src/Main.java` y `src/Menu.java`.
- Entregables y scripts existentes: `deliverables/*.md` y `sql/*.sql`, que ya documentan estaciones, fichas y surtidores.

## Estado inicial y evidencias

- Git HEAD: `8018449b4fd9b1b9a8b763752069a7d156a835d6`.
- `git status --short`: limpio al iniciar esta ejecución.
- JDK detectado: `java 21.0.9`, `javac 21.0.9`.
- No existe `pom.xml`, `build.gradle` ni wrapper; la compilación prevista es `javac -encoding UTF-8 -d <directorio> src/*.java`.
- Compilación de línea base con todas las fuentes Java: correcta.
- No se localizaron pruebas automatizadas.
- El dominio Java actual contiene clientes, pagos y estaciones; no contiene empleados, funciones ni supervisión.
- `Almacenamiento` y `AlmacenamientoJSON` ya tienen una extensión compatible para estaciones; CSV conserva solo clientes/pagos y no debe romperse.
- La persistencia JSON actual escribe listas completas y actualiza el estado del gestor después de guardar correctamente.
- `sql/01_esquema.sql` contiene estaciones, fichas y surtidores; `sql/02_triggers.sql` contiene el trigger del último surtidor; `sql/03_datos.sql` y `sql/04_comprobaciones.sql` contienen sus datos y verificaciones.
- Existe una ejecución RPI previa para estaciones en `.rpi/01-estaciones-20261124`; se conserva y no se sobrescribe.

## Hallazgos y decisiones para el plan

1. `requirements/02-empleados.md` referencia `requirements/00-alcance.md`, pero el usuario ha confirmado que fue eliminado intencionadamente y que el alcance se define en `deliverables/SPEC.md`.
2. El empleado debe conservar identidad y antigüedad, por lo que se modelará como entidad independiente de sus funciones y de su estación actual.
3. Las funciones deben poder coexistir y repetirse en periodos separados. Se propone una abstracción Java base para el periodo/tipo y clases sencillas para las cuatro condiciones actuales, evitando campos opcionales para todas las funciones.
4. En SQL se propone una tabla común de periodos de función y tablas de condiciones por tipo. Así se pueden añadir funciones futuras sin cambiar la identidad del empleado ni convertir todas las condiciones en columnas nulas.
5. La supervisión se modelará como referencia opcional al supervisor en empleado, separada de la función de jefe. El gestor validará que no haya autosupervisión ni ciclos al asignarla.
6. Se propone un archivo `datos/empleados.json` y métodos compatibles en `Almacenamiento`, para conservar sin cambios `clientes.json`, `pagos.json`, los CSV y el formato de estaciones.
7. La unicidad, claves foráneas, fechas válidas y condiciones básicas se reflejarán en SQL; solapamientos de periodos y ciclos se comprobarán en el gestor Java y se documentará el tratamiento de inserciones SQL directas.

## Entregables afectados

- `src/`: entidades, contenedor, gestor, almacenamiento JSON/manual, integración de `Main`/`Menu` y pruebas de flujo manual.
- `sql/01_esquema.sql`: tablas de empleados, funciones, condiciones y relación de supervisión.
- `sql/02_triggers.sql`: solo las restricciones que sean necesarias y compatibles con los triggers existentes; no anticipar historial de precios de requisitos posteriores.
- `sql/03_datos.sql`: empleados, funciones simultáneas, función recuperada y supervisión, respetando estaciones existentes.
- `sql/04_comprobaciones.sql`: consultas de relaciones, cardinalidades, periodos y casos de error separados.
- `deliverables/modelo-relacional.md`, `diccionario-datos.md`, `modelo-java.md`, `reglas-negocio.md` y `comprobaciones.md`: añadir únicamente las secciones de empleados.
- `deliverables/auditoria-ia.md`: registrar la decisión de modelado y la comprobación de comportamiento de esta ejecución.
- `README.md` solo si la integración de consola requiere actualizar las instrucciones de demostración.

## Dudas y límites

- El alcance aplicable se considera definido por `deliverables/SPEC.md`, conforme a la aclaración del usuario.
- No se implementará CRUD mediante JDBC ni se modificarán requerimientos o entregables ajenos.
- La validación contra un servidor MySQL dependerá de que el servicio esté disponible; como mínimo se hará compilación y pruebas Java aisladas.
