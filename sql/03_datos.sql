USE gasolinera;

INSERT INTO estaciones
    (codigo, nombre_comercial, direccion, telefono, fecha_apertura)
VALUES
    ('E001', 'Gasolinera Centro', 'Calle Mayor 10, Madrid', '910000001', '2018-03-15'),
    ('E002', 'Gasolinera Norte', 'Avenida Europa 22, Madrid', '910000002', '2019-06-20'),
    ('E003', 'Gasolinera Sur', 'Calle del Sol 5, Getafe', '910000003', '2020-01-10'),
    ('E004', 'Gasolinera Este', 'Carretera de Valencia 8, Madrid', '910000004', '2021-09-01'),
    ('E005', 'Gasolinera Oeste', 'Avenida de Portugal 14, Alcorcón', '910000005', '2022-04-25');

INSERT INTO fichas_facturacion
    (codigo, codigo_estacion, serie_tickets, siguiente_numero, texto_pie)
VALUES
    ('F001', 'E001', 'C', 1001, 'Gracias por su visita'),
    ('F002', 'E002', 'N', 2001, 'Conserve su ticket'),
    ('F003', 'E003', 'S', 3001, 'Gracias por repostar'),
    ('F004', 'E004', 'E', 4001, 'Vuelva pronto'),
    ('F005', 'E005', 'O', 5001, 'Atencion al cliente 24 horas');

INSERT INTO surtidores
    (codigo_equipo, codigo_estacion, numero_visible, combustible, estado_servicio)
VALUES
    ('EQ001', 'E001', 1, 'gasolina 95', 'ACTIVO'),
    ('EQ002', 'E001', 2, 'gasoleo A', 'AVERIADO'),
    ('EQ003', 'E002', 1, 'gasolina 98', 'ACTIVO'),
    ('EQ004', 'E003', 1, 'gasoleo A', 'ACTIVO'),
    ('EQ005', 'E004', 1, 'gasolina 95', 'FUERA_DE_SERVICIO'),
    ('EQ006', 'E005', 1, 'gasolina 95', 'ACTIVO'),
    ('EQ007', 'E005', 2, 'gasoleo A', 'ACTIVO');

INSERT INTO empleados
    (numero_interno, documento_identidad, nombre, contacto,
     fecha_incorporacion, codigo_estacion, numero_supervisor)
VALUES
    (1001, '12345678A', 'Ana Torres', 'ana@example.com', '2022-01-10', 'E001', NULL),
    (1002, '23456789B', 'Bruno Diaz', 'bruno@example.com', '2022-03-15', 'E001', 1001),
    (1003, '34567890C', 'Carla Ruiz', 'carla@example.com', '2023-02-01', 'E002', 1001),
    (1004, '45678901D', 'Diego Leon', 'diego@example.com', '2023-06-20', 'E003', 1001),
    (1005, '56789012E', 'Eva Martin', 'eva@example.com', '2024-01-08', 'E004', 1002);

INSERT INTO funciones_empleado
    (id_funcion, numero_interno, tipo, fecha_inicio, fecha_fin)
VALUES
    (1, 1001, 'JEFE', '2022-01-10', NULL),
    (2, 1002, 'CAJERO', '2022-03-15', NULL),
    (3, 1002, 'EXPENDEDOR', '2022-03-15', NULL),
    (4, 1003, 'RESPONSABLE_TIENDA', '2023-02-01', NULL),
    (5, 1004, 'EXPENDEDOR', '2023-06-20', '2024-06-19'),
    (6, 1004, 'EXPENDEDOR', '2024-07-01', NULL);

INSERT INTO funciones_jefe (id_funcion, nivel_autorizacion) VALUES (1, 3);
INSERT INTO funciones_cajero (id_funcion, limite_devolucion) VALUES (2, 100.00);
INSERT INTO funciones_expendedor
    (id_funcion, numero_acreditacion, caducidad_acreditacion)
VALUES
    (3, 'ACR-1002', '2027-03-15'),
    (5, 'ACR-1004-1', '2024-06-19'),
    (6, 'ACR-1004-2', '2028-07-01');
INSERT INTO funciones_responsable_tienda
    (id_funcion, presupuesto_compras) VALUES (4, 2500.00);
