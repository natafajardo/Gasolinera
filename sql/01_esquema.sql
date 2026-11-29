USE gasolinera;

CREATE TABLE IF NOT EXISTS estaciones (
    codigo VARCHAR(20) NOT NULL,
    nombre_comercial VARCHAR(120) NOT NULL,
    direccion VARCHAR(200) NOT NULL,
    telefono VARCHAR(30) NOT NULL,
    fecha_apertura DATE NOT NULL,
    PRIMARY KEY (codigo)
);

CREATE TABLE IF NOT EXISTS fichas_facturacion (
    codigo VARCHAR(20) NOT NULL,
    codigo_estacion VARCHAR(20) NOT NULL,
    serie_tickets VARCHAR(20) NOT NULL,
    siguiente_numero INT NOT NULL,
    texto_pie VARCHAR(255) NOT NULL,
    PRIMARY KEY (codigo),
    UNIQUE KEY uq_ficha_estacion (codigo_estacion),
    CONSTRAINT fk_ficha_estacion
        FOREIGN KEY (codigo_estacion)
        REFERENCES estaciones (codigo)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT chk_ficha_siguiente_numero
        CHECK (siguiente_numero > 0)
);

CREATE TABLE IF NOT EXISTS surtidores (
    codigo_equipo VARCHAR(30) NOT NULL,
    codigo_estacion VARCHAR(20) NOT NULL,
    numero_visible INT NOT NULL,
    combustible VARCHAR(40) NOT NULL,
    estado_servicio VARCHAR(25) NOT NULL,
    PRIMARY KEY (codigo_equipo),
    UNIQUE KEY uq_surtidor_estacion_numero
        (codigo_estacion, numero_visible),
    CONSTRAINT fk_surtidor_estacion
        FOREIGN KEY (codigo_estacion)
        REFERENCES estaciones (codigo)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT chk_surtidor_numero
        CHECK (numero_visible > 0),
    CONSTRAINT chk_surtidor_estado
        CHECK (estado_servicio IN
               ('ACTIVO', 'AVERIADO', 'FUERA_DE_SERVICIO'))
);
