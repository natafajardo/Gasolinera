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
