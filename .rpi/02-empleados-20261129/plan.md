# Plan — 02 empleados

- Estado: implementado
- Modo: manual
- Fecha de revisión: 2026-11-29
- Fuentes: `research.md`, `requirements/02-empleados.md`, `context.md`, `style.md`, `AGENTS.md`, `deliverables/SPEC.md`
- Git HEAD revisado: `8018449b4fd9b1b9a8b763752069a7d156a835d6`
- Cambios locales relevantes: ninguno al iniciar; se preservará la ejecución RPI previa de estaciones.

## Alcance

Implementar únicamente empleados, funciones y supervisión del requerimiento 02. No implementar productos, proveedores, campañas, ventas, devoluciones, incidencias, historial de precios ni CRUD JDBC.

## Diseño previsto

- `Empleado`: entidad inmutable con número interno, documento único, nombre, contacto, fecha de incorporación, estación actual y supervisor opcional.
- `FuncionEmpleado` como base sencilla para tipo, inicio y fin; clases concretas para cajero, expendedor, responsable de tienda y jefe con sus condiciones propias. Un empleado mantendrá una lista de periodos de función independientes.
- `EmpleadosDatos`: contenedor de empleados y funciones si la separación facilita la persistencia; conservar la relación de supervisor por número interno.
- `EmpleadoGestor`: altas, búsquedas, asignación/retirada/recuperación de funciones, validación de solapamientos de la misma función, adscripción a estación y asignación de supervisores sin autosupervisión ni ciclos.
- `Almacenamiento`/`AlmacenamientoJSON`: añadir operaciones compatibles y `JsonTraductor` para `datos/empleados.json`; no cambiar formatos de clientes, pagos, estaciones ni CSV.
- `Menu`/`Main`: añadir demostraciones mínimas de alta, listado, funciones y supervisión sin refactorizar los flujos existentes.

## Pasos de implementación

1. **Añadir el modelo Java**
   - Crear las entidades y clases de funciones con fechas y condiciones tipadas.
   - Relación con aceptación: registra todos los datos, permite empleado sin funciones, varias funciones simultáneas y recuperación sin reescribir periodos anteriores.

2. **Implementar el gestor y validaciones**
   - Validar número/documento únicos, campos obligatorios, estación existente, fechas y fin no anterior al inicio.
   - Rechazar solapamientos del mismo tipo para una persona; permitir funciones distintas simultáneas y una nueva instancia posterior con otras condiciones.
   - Validar supervisor existente, distinto del empleado y ausencia de ciclos siguiendo la cadena de supervisores.
   - Relación con aceptación: cubre independencia de funciones, autoría histórica y supervisión actual.

3. **Persistir sin regresiones**
   - Integrar carga/guardado JSON independiente y actualizar memoria solo tras guardar.
   - Mantener implementaciones CSV operativas mediante métodos por defecto o extensión compatible, sin añadir columnas a los CSV existentes.
   - Relación con aceptación: conserva empleados entre ejecuciones y mantiene compatibilidad CSV/JSON existente.

4. **Integrar la consola**
   - Añadir opciones sencillas para registrar/listar empleados, asignar o retirar funciones y asignar supervisor.
   - Mostrar casos de empleado sin funciones, varias funciones y supervisión de varias personas.
   - Actualizar `README.md` únicamente si cambian las instrucciones de ejecución o demostración.

5. **Actualizar SQL incremental**
   - En `sql/01_esquema.sql`, añadir `empleados`, una tabla común de periodos de función, tablas de condiciones por función y la FK de estación/supervisor.
   - Usar PK, `UNIQUE`, FK, `CHECK` y `ON UPDATE/DELETE` coherentes; documentar que los solapamientos y ciclos requieren validación de aplicación o comprobación específica.
   - En `sql/03_datos.sql`, añadir al menos cinco empleados si no existe una excepción justificada, funciones simultáneas, una función recuperada y supervisores válidos.
   - En `sql/04_comprobaciones.sql`, añadir consultas válidas y operaciones de error comentadas separadamente.
   - No alterar el trigger existente del último surtidor salvo que sea imprescindible para mantener la sintaxis conjunta.

6. **Actualizar entregables afectados**
   - Añadir secciones de empleados únicamente en `modelo-relacional.md`, `diccionario-datos.md`, `modelo-java.md`, `reglas-negocio.md` y `comprobaciones.md`.
   - Registrar la decisión de diseño extensible y una verificación en `auditoria-ia.md`.
   - No modificar `deliverables/SPEC.md` ni documentar funcionalidades de requisitos posteriores.

7. **Validar**
   - Compilar todas las clases con `javac -encoding UTF-8 -d <directorio-temporal> src/*.java`.
   - Ejecutar una prueba Java aislada que cubra: empleado sin funciones, varias funciones distintas, función finalizada y recuperada, solapamiento rechazado, asignación/retiro independiente, supervisor múltiple, autosupervisión y ciclos rechazados, y persistencia.
   - Verificar que clientes/pagos JSON y CSV siguen cargando sin cambios.
   - Ejecutar comprobaciones SQL contra MySQL si el servicio está disponible; si no, dejar evidencia de la validación no realizada.
   - Revisar `git diff --check` y actualizar el informe de implementación con resultados reales.

## Matriz de aceptación

| Criterio | Evidencia prevista |
|---|---|
| Alta con número, identidad, nombre, contacto, incorporación y estación | Entidad, gestor, menú, tabla y datos SQL |
| Identidad/antigüedad independientes de estación y funciones | Entidad inmutable, funciones separadas y reglas documentadas |
| Cuatro funciones con condiciones específicas | Clases Java, tablas de condiciones y comprobaciones |
| Ninguna, varias simultáneas y recuperación sin solapamiento | Gestor, JSON, datos de ejemplo y prueba aislada |
| Historial de inicio/fin y condiciones | Periodos inmutables y consultas SQL |
| Supervisor opcional, subordinados múltiples, sin autosupervisión/ciclos | Validación del gestor, FK y casos de error |
| No confundir jefe con supervisor | Función `JEFE` separada de la relación `supervisor` |
| Compatibilidad y entregables actualizados | Compilación, carga CSV/JSON y documentación incremental |

## Decisión requerida

El alcance se considera definido por `deliverables/SPEC.md`; la ausencia de `requirements/00-alcance.md` no constituye un bloqueo. El plan queda detenido únicamente para aprobación, conforme al modo manual.
