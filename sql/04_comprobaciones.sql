USE gasolinera;

-- Debe devolver 5 estaciones, 5 fichas y 7 surtidores.
SELECT COUNT(*) AS total_estaciones FROM estaciones;
SELECT COUNT(*) AS total_fichas FROM fichas_facturacion;
SELECT COUNT(*) AS total_surtidores FROM surtidores;

-- Debe devolver cero: cada estación tiene una ficha.
SELECT e.codigo
FROM estaciones e
LEFT JOIN fichas_facturacion f
    ON f.codigo_estacion = e.codigo
WHERE f.codigo IS NULL;

-- Debe devolver cero: cada estación tiene al menos un surtidor.
SELECT e.codigo
FROM estaciones e
LEFT JOIN surtidores s
    ON s.codigo_estacion = e.codigo
GROUP BY e.codigo
HAVING COUNT(s.codigo_equipo) = 0;

-- Debe devolver cero: no se repite el número visible dentro de una estación.
SELECT codigo_estacion, numero_visible, COUNT(*) AS repeticiones
FROM surtidores
GROUP BY codigo_estacion, numero_visible
HAVING COUNT(*) > 1;

-- Debe devolver EQ002 adscrito a E001 aunque esté averiado.
SELECT codigo_equipo, codigo_estacion, estado_servicio
FROM surtidores
WHERE codigo_equipo = 'EQ002';

-- Comprobaciones de error manuales (no ejecutar junto con las anteriores):
-- INSERT INTO fichas_facturacion
--     VALUES ('F999', 'E001', 'X', 1, 'Duplicaría la ficha de E001');
-- INSERT INTO surtidores
--     VALUES ('EQ999', 'E001', 2, 'gasolina 95', 'ACTIVO');
-- DELETE FROM surtidores WHERE codigo_equipo = 'EQ003';
-- Empleados: deben devolver 5 empleados y 6 periodos de función.
SELECT COUNT(*) AS total_empleados FROM empleados;
SELECT COUNT(*) AS total_funciones FROM funciones_empleado;

-- Debe mostrar los subordinados directos de cada supervisor.
SELECT numero_supervisor, COUNT(*) AS subordinados
FROM empleados
WHERE numero_supervisor IS NOT NULL
GROUP BY numero_supervisor;

-- Debe mostrar que 1004 recuperó EXPENDEDOR sin solapar periodos.
SELECT numero_interno, tipo, fecha_inicio, fecha_fin
FROM funciones_empleado
WHERE numero_interno = 1004 AND tipo = 'EXPENDEDOR'
ORDER BY fecha_inicio;

-- Comprobaciones de error manuales (ejecutar por separado):
-- INSERT INTO empleados VALUES
-- (1006, '12345678A', 'Documento repetido', 'x', '2024-01-01', 'E001', NULL);
-- UPDATE empleados SET numero_supervisor = 1003 WHERE numero_interno = 1001;
-- El documento duplicado debe fallar por UNIQUE; el ciclo debe rechazarse desde la aplicación.
-- La última operación debe ser rechazada por el trigger.

-- Clientes: cinco clientes, tarjetas asignadas y tarjetas sin titular.
SELECT COUNT(*) AS total_clientes FROM clientes;
SELECT COUNT(*) AS total_tarjetas FROM tarjetas_fidelizacion;
SELECT COUNT(*) AS clientes_con_tarjeta
FROM tarjetas_fidelizacion WHERE id_cliente IS NOT NULL;
SELECT COUNT(*) AS tarjetas_sin_titular
FROM tarjetas_fidelizacion WHERE id_cliente IS NULL;

-- Debe devolver una fila: el pago 2 es una compra anónima.
SELECT id, id_cliente, importe
FROM pagos
WHERE id_cliente IS NULL;

-- Productos: debe devolver 5, con cuatro activos y uno retirado.
SELECT COUNT(*) AS total_productos FROM productos;
SELECT estado_comercializacion, COUNT(*) AS total
FROM productos
GROUP BY estado_comercializacion
ORDER BY estado_comercializacion;

-- Debe devolver cero: cada referencia comercial es única.
SELECT referencia, COUNT(*) AS repeticiones
FROM productos
GROUP BY referencia
HAVING COUNT(*) > 1;

-- Debe mostrar las dos modalidades y conservar identificable el retirado.
SELECT referencia, modalidad, precio_vigente, estado_comercializacion,
       formato_envase, precision_pesada
FROM productos
ORDER BY referencia;

-- Comprobaciones de error manuales (ejecutar por separado):
-- Precio no positivo:
-- INSERT INTO productos
-- VALUES ('ERR-001', 'Precio inválido', 0, 'ACTIVO', 'ENVASADO', '1 ud', NULL);
-- Envasado sin formato:
-- INSERT INTO productos
-- VALUES ('ERR-002', 'Formato ausente', 1.00, 'ACTIVO', 'ENVASADO', NULL, NULL);
-- Granel sin precisión:
-- INSERT INTO productos
-- VALUES ('ERR-003', 'Precisión ausente', 1.00, 'ACTIVO', 'GRANEL', NULL, NULL);
-- Referencia duplicada:
-- INSERT INTO productos
-- VALUES ('CAF-250', 'Otra descripción', 4.00, 'ACTIVO', 'ENVASADO', '250 g', NULL);

-- Comprobaciones de error manuales (ejecutar por separado):
-- INSERT INTO tarjetas_fidelizacion
-- VALUES ('CARD-006', '2026-06-01', '2026-06-02', 1);
-- La segunda tarjeta del mismo cliente debe fallar por UNIQUE.
-- INSERT INTO clientes (codigo, nombre, telefono, correo, matricula)
-- VALUES ('CLI001', 'Duplicado', '600000099', NULL, '9999ZZZ');
-- El código repetido debe fallar por UNIQUE.
