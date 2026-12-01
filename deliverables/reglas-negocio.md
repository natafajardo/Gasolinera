# Reglas de negocio

## Productos

| Regla | Requerimiento | Mecanismo | Estado |
|---|---|---|---|
| La referencia comercial es unica | 04 | `ProductoGestor` y PK SQL | Implementada |
| La descripcion es obligatoria y el precio es mayor que cero | 04 | Constructores Java y `CHECK` SQL | Implementada |
| Un producto conserva su identidad al retirarse | 04 | `EstadoProducto.RETIRADO` y estado SQL | Implementada |
| La modalidad no cambia | 04 | Clases Java separadas y `CHECK` SQL | Implementada |
| Un envasado usa cantidades enteras positivas | 04 | `ProductoEnvasado.validarCantidad` | Implementada |
| Un granel respeta su precision de pesada | 04 | `ProductoGranel.validarCantidad` y columna SQL | Implementada |
| El importe usa dos decimales y `HALF_UP` | 04 | `Producto.calcularImporte` y `LineaTicket` | Implementada |
| No se vende un producto retirado | 04 | Validacion de `LineaTicket` | Implementada |

El historial de cambios de precio y las ventas completas quedan pendientes de sus requerimientos especificos.

## Clientes y tarjetas

| Regla | Requerimiento | Mecanismo | Estado |
|---|---|---|---|
| Código de cliente único y distinto del ID técnico | 03 | `ClienteGestor`, `UNIQUE` SQL | Implementada |
| Debe existir teléfono o correo | 03 | Validación Java y `CHECK` SQL | Implementada |
| Una tarjeta puede estar sin titular | 03 | `id_cliente` y fecha de asignación opcionales | Implementada |
| Un cliente no tiene dos tarjetas simultáneas | 03 | `TarjetaGestor` y `UNIQUE(id_cliente)` | Implementada |
| Una compra puede no tener cliente | 03 | `Pago.idCliente` nullable y FK SQL nullable | Implementada |

## Empleados

| Regla | Requerimiento | Mecanismo | Estado |
|---|---|---|---|
| Número interno y documento únicos | 02 | Validación de `EmpleadoGestor`, PK y `UNIQUE` SQL | Implementada |
| Empleado adscrito a una estación | 02 | Validación Java y FK SQL | Implementada |
| Funciones distintas simultáneas | 02 | Lista de `FuncionEmpleado` y tabla de periodos | Implementada |
| Condición específica por función | 02 | Validación Java y tablas específicas SQL | Implementada |
| No solapar la misma función por persona | 02 | Comprobación de intervalos en `EmpleadoGestor` | Implementada en Java |
| Recuperar función sin modificar historial | 02 | Nuevo periodo y nuevo identificador | Implementada |
| Supervisor opcional y varios subordinados | 02 | FK autorreferente y relación en `Empleado` | Implementada |
| Prohibir autosupervisión y ciclos | 02 | Recorrido de la cadena en `EmpleadoGestor` | Implementada en Java |
| Jefatura distinta de supervisión | 02 | `TipoFuncion.JEFE` separado de `numeroSupervisor` | Implementada |

Los ciclos futuros deben seguir rechazándose al asignar o cambiar un supervisor; no se exige historial de cambios de supervisión en este requerimiento.

| Regla | Requerimiento | Mecanismo | Estado |
|---|---|---|---|
| El código de estación es único | 01 | Validación de `EstacionGestor` y PK SQL | Implementada |
| La ficha es obligatoria y pertenece a una sola estación | 01 | Alta conjunta, validación Java, FK y `UNIQUE` SQL | Implementada |
| El código de ficha es único | 01 | Validación Java y PK SQL | Implementada |
| La ficha conserva serie, siguiente número y texto al pie separados | 01 | `FichaFacturacion` y tabla propia | Implementada |
| El código de equipo es único globalmente | 01 | Validación Java y PK SQL | Implementada |
| El número visible solo es único dentro de su estación | 01 | Validación Java y `UNIQUE(codigo_estacion, numero_visible)` | Implementada |
| Un surtidor pertenece a una estación | 01 | Validación Java y FK SQL | Implementada |
| Un surtidor averiado conserva su adscripción | 01 | Cambio de estado sin borrar la relación | Implementada |
| Una estación confirmada tiene al menos un surtidor | 01 | Alta conjunta en `EstacionGestor`; consulta de comprobación SQL | Implementada en Java; SQL directo requiere el procedimiento de alta |
| No se retira el último surtidor | 01 | Validación Java y trigger `impedir_ultimo_surtidor` | Implementada |

La fase actual no usa JDBC para estas operaciones. Las restricciones SQL se apoyan en claves, unicidades, `CHECK`, claves foráneas y el trigger indicado; las reglas de alta conjunta y consistencia del conjunto se controlan adicionalmente en Java.
