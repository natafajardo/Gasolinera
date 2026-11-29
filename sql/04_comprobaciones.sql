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
-- La última operación debe ser rechazada por el trigger.
