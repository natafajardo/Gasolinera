# Implementation — 02 empleados

- Estado: implementado; validación SQL de datos de ejemplo pendiente por volumen MySQL existente
- Fecha: 2026-12-01
- Plan aprobado mediante `$rpi implement 02-empleados-20261129`

## Cambios realizados

- Añadidas `Empleado`, `FuncionEmpleado`, `TipoFuncion`, `EmpleadosDatos` y `EmpleadoGestor`.
- Añadida persistencia compatible en `Almacenamiento`, `AlmacenamientoJSON` y `JsonTraductor` mediante `datos/empleados.json`.
- Integradas en el menú el alta/listado de empleados y la asignación o retirada de supervisión.
- Añadidas tablas SQL de empleados, periodos de función y condiciones específicas por función.
- Añadidos datos de ejemplo y comprobaciones SQL para funciones simultáneas, recuperación y supervisión.
- Actualizados modelo relacional, diccionario, modelo Java, reglas, comprobaciones y auditoría.
- No se modificaron los formatos CSV/JSON existentes de clientes, pagos o estaciones.

## Criterios cubiertos

- Empleado con número interno, documento, nombre, contacto, incorporación y estación.
- Documento y número interno únicos; funciones independientes con condiciones de cajero, expendedor, responsable y jefe.
- Funciones distintas simultáneas, cierre de periodo y recuperación con nuevo identificador.
- Rechazo de solapamiento de la misma función.
- Supervisor opcional, varios subordinados, autosupervisión y ciclos rechazados.
- Jefatura separada de la relación de supervisión.

## Comandos y resultados

- `javac -encoding UTF-8 -d <directorio-temporal> src/*.java`: correcto.
- Prueba temporal programática de altas, funciones, persistencia, solapamiento y ciclo: `PRUEBA_EMPLEADOS_OK`.
- Flujo de menú de lectura de clientes/pagos JSON: `COMPATIBILIDAD_MENU_OK`.
- `docker compose ps`: MySQL 8.4 saludable y Adminer activo.
- Aplicación idempotente de `sql/01_esquema.sql` sobre la base existente: correcta con `-D gasolinera`.
- Comprobación MySQL: existen `empleados`, `funciones_empleado` y las cuatro tablas específicas; conteos actuales 0 porque no se ejecutó `sql/03_datos.sql` sobre el volumen persistente.
- `git diff --check`: correcto.

## Pendientes y limitaciones

- No se ejecutó `sql/03_datos.sql` completo contra el volumen existente para evitar duplicar las estaciones y datos previos; los datos quedan preparados para una inicialización limpia.
- Los solapamientos y ciclos se garantizan en `EmpleadoGestor`; las inserciones SQL directas deben seguir las comprobaciones documentadas.
- No hay pruebas automatizadas permanentes configuradas; la prueba temporal fue eliminada tras ejecutarse.
