CREATE DATABASE retronexus;

USE retronexus;

CREATE TABLE retronexus.tienda(
    rut_tienda VARCHAR(10) PRIMARY KEY,
    nombre_local VARCHAR(100) NOT NULL,
    telefono VARCHAR(9) NOT NULL,
    capacidad_total INT NOT NULL
);

CREATE TABLE retronexus.consola(
    -- atributos del padre
    codigo VARCHAR(8) PRIMARY KEY,
    modelo VARCHAR(80) NOT NULL,
    region VARCHAR(6) NOT NULL,
    descripcion VARCHAR(3000) NULL,
    costo INT NOT NULL,
    estado VARCHAR(30) NOT NULL,
    tipo VARCHAR(20) NOT NULL,

    -- atributos de los hijos
    -- ORIGINAL
    fecha_lanzamiento DATE NULL,
    estado_conserva VARCHAR(10) NULL,

    -- REACONDICIONADA
    meses_garantia INT NULL,
    piezas_reemp INT NULL,

    -- REPLICA
    cant_juegos INT NULL,
    salida_video VARCHAR(10) NULL,

    -- clave foranea tienda:
    rut_tienda VARCHAR(10) NOT NULL,

    FOREIGN KEY (rut_tienda)
    REFERENCES tienda (rut_tienda)
);

INSERT INTO tienda VALUES('76049717-7','WEPLAY','224815203',5);
INSERT INTO tienda VALUES('76411180-K','MICROPLAY','227630681',4);
INSERT INTO consola VALUES('ORI-0175','NINTENDO GAMECUBE','NTSC-U',NULL,163990,'INGRESADA','ORIGINAL','2001-09-14','BUENA',NULL,NULL,NULL,NULL,'76049717-7');
INSERT INTO consola VALUES('REP-0616','SUPER NINTENDO (SNES)','NTSC-J',NULL,60990,'LISTA PARA DESPACHO','REPLICA',NULL,NULL,6,NULL,21,'AV','76049717-7');
INSERT INTO consola VALUES('REA-0327','NINTENDO 64','PAL',NULL,210000,'REVISION','REACONDICIONADA',NULL,NULL,12,10,NULL,NULL,'76411180-K');
INSERT INTO consola VALUES('ORI-0838','ATARI JAGUAR','NTSC-U','Consola retro de quinta generación lanzada en 1993, comerzializada como la primera consola de 64 bits',300000,'DESPACHADA','ORIGINAL','1993-11-23','BUENA',NULL,NULL,NULL,NULL,'76411180-K');
