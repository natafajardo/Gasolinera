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

CREATE TABLE IF NOT EXISTS empleados (
    numero_interno INT NOT NULL,
    documento_identidad VARCHAR(30) NOT NULL,
    nombre VARCHAR(120) NOT NULL,
    contacto VARCHAR(120) NOT NULL,
    fecha_incorporacion DATE NOT NULL,
    codigo_estacion VARCHAR(20) NOT NULL,
    numero_supervisor INT NULL,
    PRIMARY KEY (numero_interno),
    UNIQUE KEY uq_empleado_documento (documento_identidad),
    CONSTRAINT fk_empleado_estacion FOREIGN KEY (codigo_estacion)
        REFERENCES estaciones (codigo) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_empleado_supervisor FOREIGN KEY (numero_supervisor)
        REFERENCES empleados (numero_interno) ON UPDATE CASCADE ON DELETE SET NULL,
    CONSTRAINT chk_empleado_numero CHECK (numero_interno > 0)
);

CREATE TABLE IF NOT EXISTS funciones_empleado (
    id_funcion INT NOT NULL,
    numero_interno INT NOT NULL,
    tipo VARCHAR(30) NOT NULL,
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE NULL,
    PRIMARY KEY (id_funcion),
    CONSTRAINT fk_funcion_empleado FOREIGN KEY (numero_interno)
        REFERENCES empleados (numero_interno) ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT chk_funcion_tipo CHECK
        (tipo IN ('CAJERO', 'EXPENDEDOR', 'RESPONSABLE_TIENDA', 'JEFE')),
    CONSTRAINT chk_funcion_fechas CHECK
        (fecha_fin IS NULL OR fecha_fin >= fecha_inicio)
);

CREATE TABLE IF NOT EXISTS funciones_cajero (
    id_funcion INT NOT NULL,
    limite_devolucion DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (id_funcion),
    FOREIGN KEY (id_funcion) REFERENCES funciones_empleado (id_funcion)
        ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT chk_cajero_limite CHECK (limite_devolucion >= 0)
);

CREATE TABLE IF NOT EXISTS funciones_expendedor (
    id_funcion INT NOT NULL,
    numero_acreditacion VARCHAR(50) NOT NULL,
    caducidad_acreditacion DATE NOT NULL,
    PRIMARY KEY (id_funcion),
    UNIQUE KEY uq_expendedor_acreditacion (numero_acreditacion),
    FOREIGN KEY (id_funcion) REFERENCES funciones_empleado (id_funcion)
        ON UPDATE CASCADE ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS funciones_responsable_tienda (
    id_funcion INT NOT NULL,
    presupuesto_compras DECIMAL(12,2) NOT NULL,
    PRIMARY KEY (id_funcion),
    FOREIGN KEY (id_funcion) REFERENCES funciones_empleado (id_funcion)
        ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT chk_responsable_presupuesto CHECK (presupuesto_compras >= 0)
);

CREATE TABLE IF NOT EXISTS funciones_jefe (
    id_funcion INT NOT NULL,
    nivel_autorizacion INT NOT NULL,
    PRIMARY KEY (id_funcion),
    FOREIGN KEY (id_funcion) REFERENCES funciones_empleado (id_funcion)
        ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT chk_jefe_nivel CHECK (nivel_autorizacion > 0)
);
