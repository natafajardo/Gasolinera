# Modelo relacional

## Productos

`productos` representa el catalogo de referencias comerciales de la tienda. `referencia` es la clave primaria y mantiene una referencia unica aunque el producto pase a estado `RETIRADO`. `modalidad` es estable y solo puede ser `ENVASADO` o `GRANEL`.

Los productos envasados deben tener formato de envase y no tienen precision de pesada. Los productos a granel deben tener una precision entre uno y seis decimales y no tienen formato de envase. Estas condiciones se mantienen mediante `CHECK`; las cantidades concretas de una venta se validaran en Java y en las lineas de venta de requerimientos posteriores.

## Empleados y funciones

`empleados` representa al personal. Su clave primaria es `numero_interno`, el documento es único y cada empleado mantiene su fecha de incorporación y su estación actual. `numero_supervisor` es una autorrelación opcional: un empleado puede tener como máximo un supervisor y un supervisor puede aparecer en muchos empleados.

`funciones_empleado` conserva cada periodo de una función como registro independiente, con tipo, inicio y fin opcional. Las tablas `funciones_cajero`, `funciones_expendedor`, `funciones_responsable_tienda` y `funciones_jefe` almacenan las condiciones propias de cada tipo mediante una relación uno a uno con el periodo común. Así una persona puede tener varias funciones distintas simultáneas y recuperar una función en otro periodo sin modificar el anterior.

Las claves foráneas mantienen la pertenencia a estación y empleado. Los solapamientos de una misma función y los ciclos de supervisión se validan en `EmpleadoGestor`; las inserciones SQL directas deben seguir esas comprobaciones.

## Clientes, tarjetas y compras

`clientes` separa el identificador técnico `id` del código de negocio `codigo`. El teléfono y el correo son contactos opcionales, pero al menos uno debe existir. `tarjetas_fidelizacion` conserva tarjetas emitidas aunque todavía no tengan titular; `UNIQUE(id_cliente)` garantiza como máximo una tarjeta por cliente cuando está asignada. `pagos.id_cliente` es opcional para representar compras anónimas.

## Estaciones

`estaciones` representa cada punto de venta de la red. Su clave primaria es `codigo`.

## Fichas de facturación

`fichas_facturacion` representa la configuración de tickets de una estación. `codigo` es su clave primaria y `codigo_estacion` es una clave foránea obligatoria hacia `estaciones`. La restricción `UNIQUE` sobre `codigo_estacion` establece una ficha como máximo por estación.

La ficha es una entidad separada de los datos fiscales comunes. Los requisitos posteriores podrán relacionar esos datos sin mezclarlos con la serie y numeración de tickets.

## Surtidores

`surtidores` representa los equipos adscritos a una estación. `codigo_equipo` es único globalmente y `codigo_estacion` es una clave foránea obligatoria. La restricción `UNIQUE(codigo_estacion, numero_visible)` permite reutilizar un número visible en otra estación, pero no dentro de la misma.

Las eliminaciones de estaciones están restringidas mientras existan fichas o surtidores. El trigger `impedir_ultimo_surtidor` impide retirar el último equipo de una estación. La alta conjunta y la comprobación de que toda estación confirmada tiene un surtidor se garantizan en `EstacionGestor`.
