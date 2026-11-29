# Modelo Java

## Clases nuevas

- `Estacion`: entidad inmutable con código, nombre comercial, dirección, teléfono y fecha de apertura.
- `FichaFacturacion`: entidad inmutable independiente, vinculada a una estación mediante su código, con serie, siguiente número y texto al pie.
- `Surtidor`: entidad inmutable con código de equipo global, estación, número visible, combustible y estado.
- `EstacionesDatos`: contenedor de las tres colecciones para guardar el alta conjunta.
- `EstacionGestor`: valida unicidades, relaciones, alta conjunta, estados y retirada de surtidores.

`AlmacenamientoJSON` guarda estas colecciones en `datos/estaciones.json`. Los JSON existentes de clientes y pagos no se modifican, y `Almacenamiento` conserva métodos por defecto para no romper `AlmacenamientoCSV`.

## Relaciones y reglas

Una ficha contiene el código de su única estación. Cada surtidor contiene el código de su única estación. El gestor exige al menos un surtidor al registrar la estación. Cambiar un surtidor a `AVERIADO` solo cambia su estado: no se elimina su adscripción. La retirada del último surtidor se rechaza.

El menú demuestra la operación conjunta mediante la opción de alta de estación, ficha y surtidores, y permite listar estaciones, cambiar estados y retirar equipos.

Clientes y pagos siguen utilizando sus clases y almacenamiento actuales. No se implementa CRUD mediante JDBC.
