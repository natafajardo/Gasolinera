# Modelo relacional

## Estaciones

`estaciones` representa cada punto de venta de la red. Su clave primaria es `codigo`.

## Fichas de facturación

`fichas_facturacion` representa la configuración de tickets de una estación. `codigo` es su clave primaria y `codigo_estacion` es una clave foránea obligatoria hacia `estaciones`. La restricción `UNIQUE` sobre `codigo_estacion` establece una ficha como máximo por estación.

La ficha es una entidad separada de los datos fiscales comunes. Los requisitos posteriores podrán relacionar esos datos sin mezclarlos con la serie y numeración de tickets.

## Surtidores

`surtidores` representa los equipos adscritos a una estación. `codigo_equipo` es único globalmente y `codigo_estacion` es una clave foránea obligatoria. La restricción `UNIQUE(codigo_estacion, numero_visible)` permite reutilizar un número visible en otra estación, pero no dentro de la misma.

Las eliminaciones de estaciones están restringidas mientras existan fichas o surtidores. El trigger `impedir_ultimo_surtidor` impide retirar el último equipo de una estación. La alta conjunta y la comprobación de que toda estación confirmada tiene un surtidor se garantizan en `EstacionGestor`.
