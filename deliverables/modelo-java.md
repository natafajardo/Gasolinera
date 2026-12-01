# Modelo Java

## Productos y lineas de ticket

`Producto` contiene la referencia, descripcion, precio vigente y estado comun. `ProductoEnvasado` y `ProductoGranel` son modalidades concretas y estables: la primera acepta unidades enteras y conserva el formato del envase; la segunda acepta cantidades decimales hasta su precision de pesada.

`ProductoGestor` comprueba la referencia comercial unica durante la demostracion. `LineaTicket` recibe un `Producto` sin preguntar por su clase concreta, valida la cantidad mediante polimorfismo y calcula el importe con `BigDecimal`, redondeado a dos decimales mediante `HALF_UP`. Asi la preparacion de una linea no duplica las decisiones de cada modalidad.

La demostracion se ejecuta en `DemoProductos` sin MySQL. Los productos no se anaden al almacenamiento CSV/JSON actual; su persistencia SQL se prepara en `productos` para las operaciones de catalogo y ventas posteriores.

## Empleados, funciones y supervisión

`Empleado` es inmutable y conserva identidad, incorporación, estación y supervisor actual. `FuncionEmpleado` es también inmutable y conserva el periodo y las condiciones de su tipo. `TipoFuncion` enumera las cuatro funciones actuales; los campos de condición que no corresponden al tipo quedan vacíos y el gestor valida los que sí corresponden.

`EmpleadoGestor` mantiene separadas las listas de empleados y funciones, valida documentos y estaciones, evita solapamientos de la misma función y cierra un periodo creando una nueva instancia. Recuperar una función crea otro registro con nuevo identificador, por lo que no altera el historial anterior. La supervisión se guarda en `Empleado.numeroSupervisor` y se valida recorriendo la cadena; no depende de la función `JEFE`.

La persistencia se realiza en `datos/empleados.json` mediante `EmpleadosDatos` y métodos por defecto de `Almacenamiento`. Los formatos de clientes, pagos, estaciones, CSV y sus migraciones permanecen independientes.

## Clases nuevas

- `Estacion`: entidad inmutable con código, nombre comercial, dirección, teléfono y fecha de apertura.
- `FichaFacturacion`: entidad inmutable independiente, vinculada a una estación mediante su código, con serie, siguiente número y texto al pie.
- `Surtidor`: entidad inmutable con código de equipo global, estación, número visible, combustible y estado.
- `EstacionesDatos`: contenedor de las tres colecciones para guardar el alta conjunta.
- `EstacionGestor`: valida unicidades, relaciones, alta conjunta, estados y retirada de surtidores.

`AlmacenamientoJSON` guarda estas colecciones en `datos/estaciones.json`. Los JSON existentes de clientes y pagos no se modifican, y `Almacenamiento` conserva métodos por defecto para no romper `AlmacenamientoCSV`.

## Clientes, tarjetas y pagos

`Cliente` conserva el `id` técnico y añade un código de negocio independiente, junto con teléfono, correo y matrícula. `TarjetaFidelizacion` es una entidad separada para poder emitir tarjetas sin asignarlas inmediatamente. `TarjetaGestor` valida unicidad y la relación uno a uno. `Pago` usa un `Integer` opcional para permitir compras anónimas sin crear clientes ficticios.

## Relaciones y reglas

Una ficha contiene el código de su única estación. Cada surtidor contiene el código de su única estación. El gestor exige al menos un surtidor al registrar la estación. Cambiar un surtidor a `AVERIADO` solo cambia su estado: no se elimina su adscripción. La retirada del último surtidor se rechaza.

El menú demuestra la operación conjunta mediante la opción de alta de estación, ficha y surtidores, y permite listar estaciones, cambiar estados y retirar equipos.

Clientes y pagos siguen utilizando sus clases y almacenamiento actuales. No se implementa CRUD mediante JDBC.
