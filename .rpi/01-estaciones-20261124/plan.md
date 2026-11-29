# Plan — 01 estaciones

- Estado: aprobado y en implementación
- Modo: manual
- Fecha de revisión: 2026-11-24
- Fuentes: `research.md`, `requirements/01-estaciones.md`, `context.md`, `style.md`, `deliverables/SPEC.md`
- Git HEAD revisado: `97ed46c17ef003db2dfbb76e604eca4cbdf7f267`
- Cambios locales a preservar: `.env` añadido al índice y modificación previa de `deliverables/SPEC.md`

## Alcance previsto

Implementar únicamente el requerimiento 01: estaciones, fichas de facturación y surtidores. No se implementarán empleados, productos, proveedores, ventas ni CRUD mediante JDBC.

## Pasos

1. **Definir el modelo Java**
   - Crear entidades inmutables sencillas para estación, ficha de facturación y surtidor.
   - Añadir gestores y validaciones para códigos globales, número visible por estación, campos obligatorios, alta conjunta y mínimo de un surtidor.
   - Relación con aceptación: cubre registro de estaciones/fichas/surtidores, 1:1 obligatorio, pertenencia única y estados de servicio.

2. **Integrar persistencia local sin romper clientes ni pagos**
   - Extender la abstracción de almacenamiento de forma compatible o añadir un almacenamiento separado para las nuevas colecciones, manteniendo intactos los formatos y métodos actuales de clientes/pagos.
   - Garantizar que una operación no actualice el estado en memoria hasta guardar correctamente.
   - Relación con aceptación: conserva datos existentes y permite altas confirmadas completas.

3. **Integrar el menú de consola**
   - Incorporar opciones mínimas para alta conjunta de estación con ficha y surtidores, consulta/listado y gestión necesaria para demostrar la regla de no retirar el último surtidor.
   - Explicar en mensajes y documentación que la estación se confirma junto con su ficha y al menos un surtidor.
   - Relación con aceptación: demuestra altas conjuntas, varias estaciones y una estación con varios equipos.

4. **Crear/actualizar scripts SQL incrementales**
   - Crear `sql/01_esquema.sql` con tablas, claves, cardinalidades y unicidades del requerimiento 01.
   - Crear o actualizar `sql/02_triggers.sql` solo para restricciones que no puedan expresarse directamente con claves/`UNIQUE`/`CHECK`, evitando anticipar reglas de requisitos futuros.
   - Añadir datos válidos en `sql/03_datos.sql` y comprobaciones válidas/erróneas separadas en `sql/04_comprobaciones.sql`.
   - Relación con aceptación: evidencia varias estaciones, fichas y surtidores; impide equipos sin destino y duplicidades SQL.

5. **Actualizar entregables afectados**
   - Crear o actualizar únicamente las secciones de `deliverables/modelo-relacional.md`, `diccionario-datos.md`, `modelo-java.md`, `reglas-negocio.md` y `comprobaciones.md` relativas a estaciones, fichas y surtidores.
   - Registrar la decisión y la verificación en `deliverables/auditoria-ia.md` si ese entregable se incorpora en esta fase.
   - No modificar `deliverables/SPEC.md`, porque ya tiene cambios locales previos y solo define el formato de entregables.

6. **Validar**
   - Compilar todas las clases con `javac -d out src/*.java` o un directorio temporal equivalente.
   - Ejecutar el flujo Java afectado con datos aislados y verificar persistencia/validaciones, además de comprobar que no se rompe la lectura CSV/JSON existente.
   - Revisar sintaxis y orden de ejecución de los scripts SQL si hay cliente MySQL disponible; si no, documentar la validación no realizada.
   - Actualizar `.rpi/01-estaciones-20261124/implementation.md` durante la implementación con comandos, resultados y criterios cumplidos.

## Matriz de aceptación

| Criterio | Evidencia prevista |
|---|---|
| Estación con código único, nombre, dirección, teléfono y apertura | Entidad/gestor, menú, tabla y datos de ejemplo |
| Ficha con código, serie, siguiente número y pie; separada de datos fiscales comunes | Entidad independiente, relación 1:1, documentación y SQL |
| Alta obligatoria estación-ficha | Operación conjunta y validación de persistencia |
| Surtidor con código global, número visible, combustible y estado | Entidad/gestor, tabla y comprobaciones |
| Pertenencia única y número visible local | Clave foránea y unicidad compuesta estación+número |
| Averiado permanece adscrito | Estado de servicio sin borrar relación; caso documentado |
| Al menos un surtidor por estación | Validación de alta/baja y procedimiento documentado |
| Varias estaciones y una con varios equipos | Datos SQL y demostración aislada |

## Bloqueo/decisión requerida

El plan está listo para aprobación, pero queda registrada la ausencia de `requirements/00-alcance.md`. La implementación debería comenzar solo tras aprobar este plan y confirmar que se continúa con el alcance visible de 01 pese a ese archivo ausente.
