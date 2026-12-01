# Comprobaciones

## Empleados

Se debe comprobar con almacenamiento JSON aislado: alta de empleado sin funciones; varias funciones distintas simultáneas; cierre y recuperación posterior; rechazo de solapamiento; supervisión múltiple; rechazo de autosupervisión y ciclos; y recarga desde `empleados.json` sin alterar clientes, pagos ni estaciones.

`sql/04_comprobaciones.sql` incluye conteos, subordinados y periodos recuperados, además de operaciones manuales de error. La validación contra MySQL queda pendiente si no hay servidor disponible.

## Línea base y compilación

- `javac -encoding UTF-8 -d <directorio-temporal> src/*.java`: correcto tras la implementación.
- No existe una suite automatizada configurada.

## Java

Se debe comprobar con un directorio `datos` temporal:

- alta conjunta válida con una estación y varios surtidores;
- rechazo de alta sin ficha;
- rechazo de alta sin surtidores;
- rechazo de código de estación, ficha o equipo duplicado;
- aceptación del mismo número visible en estaciones distintas;
- rechazo del mismo número visible dentro de una estación;
- cambio a `AVERIADO` conservando estación y número;
- rechazo de retirada del último surtidor;
- lectura de los clientes y pagos JSON existentes sin cambios.

Resultado de esta ejecución: pendiente de realizar la demostración interactiva aislada.

## SQL

`sql/04_comprobaciones.sql` contiene consultas de conteo, relaciones, unicidad y permanencia de un surtidor averiado. Los datos previstos son cinco estaciones, cinco fichas y siete surtidores. Las operaciones que deben fallar están comentadas para ejecutarse por separado.

No se ha ejecutado todavía contra un servidor MySQL en esta implementación; se debe verificar con `docker compose up -d` y Adminer/MySQL cuando el servicio esté disponible.

## Compatibilidad

La persistencia nueva utiliza `datos/estaciones.json`. Los formatos `clientes.json`, `pagos.json`, `clientes.csv` y `pagos.csv` no se han cambiado.
