# Implementation — 01 estaciones

- Estado: implementado; validación SQL contra servidor pendiente
- Fecha: 2026-11-29
- Plan aprobado mediante `$rpi implement 01-estaciones-20261124`

## Cambios realizados

- Añadidas las entidades inmutables `Estacion`, `FichaFacturacion`, `Surtidor` y el contenedor `EstacionesDatos`.
- Añadido `EstacionGestor` con alta conjunta, unicidades, mínimo de un surtidor, cambio de estado y retirada segura.
- Añadida persistencia JSON independiente en `datos/estaciones.json`, sin cambiar los formatos existentes.
- Integrado el menú de consola con alta, listado, cambio de estado y retirada.
- Añadidos `sql/01_esquema.sql` a `sql/04_comprobaciones.sql`.
- Añadidos los entregables incrementales de modelo, reglas, comprobaciones y auditoría.

## Criterios cubiertos

- Estaciones con código, datos comerciales, contacto y apertura.
- Ficha obligatoria, independiente y uno a uno con la estación.
- Surtidores con código global, número local, combustible y estado.
- Equipos averiados conservan su estación.
- No se confirma una estación sin ficha o sin surtidores.
- No se permite retirar el último surtidor.
- Datos SQL con cinco estaciones, cinco fichas y siete surtidores; E001 y E005 tienen varios equipos.

## Comandos y resultados

- `javac -encoding UTF-8 -d <directorio-temporal> src/*.java`: correcto.
- Demostración interactiva aislada de `Main`: correcta para alta conjunta, listado, retirada de un equipo y rechazo de retirar el último.
- `docker compose config --quiet`: correcto.
- `git diff --check`: correcto.
- `docker compose ps`: no había contenedores activos.

## Pendientes y limitaciones

- No se ejecutaron los scripts SQL contra un servidor MySQL; las comprobaciones están documentadas en `deliverables/comprobaciones.md`.
- No existe `requirements/00-alcance.md`, referido por el requisito 01.
- No hay pruebas automatizadas configuradas.
