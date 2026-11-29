# Research — 01 estaciones

- Estado: completado
- Modo: manual (`$rpi requirements/01-estaciones.md`)
- Fecha de revisión: 2026-11-24
- Requerimiento: `requirements/01-estaciones.md`

## Fuentes revisadas

- `requirements/01-estaciones.md`: altas de estaciones, fichas de facturación y surtidores; unicidades, relación obligatoria 1:1 y reglas de pertenencia/último surtidor.
- `context.md`: Java de consola sin paquetes, JDK 21, almacenamiento JSON activo, CSV heredado, responsabilidades actuales y restricciones de no introducir dependencias ni JDBC CRUD.
- `style.md`: nivel junior, clases y colecciones sencillas, evitar capas y abstracciones innecesarias.
- `deliverables/SPEC.md`: documentación incremental, scripts `sql/01_esquema.sql` a `sql/04_comprobaciones.sql`, modelo Java y comprobaciones.
- `AGENTS.md`: consulta incremental de requisitos, actualización de entregables y compilación después de cada implementación.
- `src/Main.java`, `src/Menu.java`, `src/Cliente*.java`, `src/Pago*.java`, `src/Almacenamiento*.java`, `src/JsonTraductor.java` y `src/MigraCSVToJson.java`: arquitectura y flujo actuales.
- `README.md` y `docker-compose.yml`: infraestructura MySQL separada del flujo Java actual.

## Estado inicial y evidencias

- Git HEAD: `97ed46c17ef003db2dfbb76e604eca4cbdf7f267`.
- Cambios locales previos: `.env` añadido al índice y `deliverables/SPEC.md` modificado; no se deben sobrescribir.
- El proyecto contiene 15 fuentes Java, todas en el paquete por defecto.
- `java -version` y `javac -version`: 21.0.9.
- No existe `pom.xml`, `build.gradle` ni wrapper de build.
- No se localizaron pruebas automatizadas.
- Compilación de línea base: `javac -d <directorio-temporal> src/*.java`, resultado correcto.
- `sql/` existe en el árbol de trabajo, pero no contiene scripts versionados (`git ls-files sql` no devuelve archivos).
- `deliverables/` solo contiene actualmente `SPEC.md`.

## Hallazgos relevantes

1. No existe `requirements/00-alcance.md`, aunque el requerimiento 01 indica que debe aplicarse. Es una incertidumbre documental; no se inferirá contenido ni se modificará ese requisito.
2. El dominio actual solo contiene `Cliente` y `Pago`; no hay estación, ficha de facturación, surtidor, gestores ni persistencia para estas entidades.
3. `Almacenamiento` solo carga y guarda clientes y pagos. Para conservar compatibilidad CSV/JSON, la ampliación deberá ser explícita y no romper los métodos existentes.
4. `Main` y `Menu` solo inicializan y operan clientes/pagos, por lo que el alta conjunta estación-ficha y el alta/baja de surtidores requieren integrar el flujo de consola.
5. Las entidades actuales son inmutables y los gestores guardan una copia de la lista antes de actualizar memoria; es una convención reutilizable.
6. Las reglas de unicidad y cardinalidad deben comprobarse en la lógica Java y reflejarse también en SQL. Una estación no podrá confirmarse sin ficha y al menos un surtidor; un surtidor averiado seguirá teniendo estación.
7. La documentación SQL y de dominio exigida por `deliverables/SPEC.md` aún no existe; para este requerimiento resultan afectados el esquema, diccionario, modelo Java, reglas de negocio y comprobaciones, además de los scripts SQL y el registro de auditoría.

## Decisiones para el plan

- Mantener clases sencillas en el paquete por defecto y JDK 21.
- Modelar el alta conjunta como una operación del gestor de estaciones que valide y persista estación, ficha y surtidores como una unidad lógica antes de actualizar el estado en memoria.
- Representar las restricciones SQL con claves primarias, claves foráneas, `UNIQUE` y comprobaciones/triggers solo donde sea necesario para impedir estados incompletos.
- Mantener separadas las funcionalidades existentes de clientes/pagos y no implementar JDBC CRUD.
- Añadir datos de ejemplo de varias estaciones, incluyendo una con varios surtidores, y comprobaciones deliberadamente separadas de las inserciones válidas.

## Dudas y límites

- El contenido ausente de `requirements/00-alcance.md` podría imponer reglas adicionales; antes de implementar se deberá confirmar si aparece o si se autoriza continuar con el alcance visible de 01.
- No hay una decisión previa sobre si la persistencia JSON debe incorporar nuevas colecciones en archivos existentes o archivos nuevos. El plan propone archivos JSON separados para no alterar el formato vigente de clientes/pagos, sujeto a aprobación.
