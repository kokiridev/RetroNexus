CREATE DATABASE retronexus;

USE retronexus;

CREATE TABLE retronexus.tienda(
    rut_tienda VARCHAR(10) PRIMARY KEY,
    nombre_local VARCHAR(80) NOT NULL,
    telefono VARCHAR(9) NOT NULL
);

CREATE TABLE retronexus.consola(
    -- atributos del padre
    codigo VARCHAR(10) PRIMARY KEY,
    modelo VARCHAR(30) NOT NULL,
    region VARCHAR(10) NOT NULL,
    costo INT NOT NULL,
    estado VARCHAR(30) NOT NULL,
    tipo VARCHAR(20) NOT NULL,

    -- atributos de los hijos
    anio_lanzamiento DATE NOT NULL,
    estado_conserva VARCHAR(10) NOT NULL,
    meses_garantia INT NOT NULL,
    piezas_reemp INT NOT NULL,
    cant_juegos INT NOT NULL,
    salida_video VARCHAR(10) NOT NULL,

    -- clave foranea tienda:
    rut_tienda VARCHAR(10),

    FOREIGN KEY (rut_tienda)
    REFERENCES tienda (rut_tienda)
);