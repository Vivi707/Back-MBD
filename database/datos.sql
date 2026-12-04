-- MiBDF | Stephanie Villegas Chaves | 2024124204
-- Carga de datos de demostracion
\set ON_ERROR_STOP on
BEGIN;
DO $destino$
BEGIN
    IF current_database()<>'mibdf' THEN
        RAISE EXCEPTION 'Esta carga debe ejecutarse en la base mibdf';
    END IF;
END;
$destino$;
SET LOCAL TIME ZONE 'America/Costa_Rica';
INSERT INTO mibdf.usuario (id_usuario,nombre,correo,fecha_registro) VALUES
    (1, 'Stephanie Villegas Chaves', 'stephanie@example.com', '2025-01-01 09:00:00-06'),
    (2, 'Lucía Pamela', 'lucia@example.com', '2025-01-02 09:00:00-06');

INSERT INTO mibdf.acceso_usuario (login_bd,id_usuario) VALUES
    ('stephanie',1), ('fotografo_demo',2);

INSERT INTO mibdf.proyecto (id_usuario,id_proyecto,titulo,descripcion,fecha_inicio,fecha_fin) VALUES
    (1, 1, 'Retratitos', 'Retratos', '2025-01-01', NULL),
    (1, 2, 'Paisajitos', 'Paisajes', '2025-01-01', NULL),
    (2, 1, 'Nochecitas', 'Nocturnas', '2025-01-01', NULL),
    (2, 99, 'Macrocitas', 'Macros', '2026-01-01', NULL);

INSERT INTO mibdf.locacion (id_usuario,id_locacion,nombre,pais,provincia,descripcion) VALUES
    (1, 1, 'Parque Alajuela', 'Costa Rica', 'Alajuela', 'Exterior'),
    (1, 2, 'Parque Cartago', 'Costa Rica', 'Cartago', 'Exterior'),
    (1, 3, 'Estudio Heredia', 'Costa Rica', 'Heredia', 'Interior; sesion de practica sin fotos'),
    (2, 1, 'Parque San José', 'Costa Rica', 'San José', 'Exterior'),
    (2, 2, 'Parque Heredia', 'Costa Rica', 'Heredia', 'Exterior'),
    (2, 99, 'Otro Alajuela', 'Costa Rica', 'Alajuela', 'Sesion de practica sin fotos');

INSERT INTO mibdf.equipo (id_usuario,id_equipo,tipo,marca,modelo,numero_serie) VALUES
    (1, 1, 'camara', 'Canon', 'AC', 'CAM-01'),
    (1, 2, 'lente', 'Canon', 'AL', 'LEN-01'),
    (1, 3, 'lente', 'Canon', 'BL', 'LEN-02'),
    (1, 4, 'tripode', 'nose', 'AT', NULL),
    (2, 1, 'camara', 'Nikon', 'CC', 'CAM-01'),
    (2, 2, 'lente', 'Nikon', 'CL', 'LEN-01'),
    (2, 3, 'tripode', 'nose2', 'BT', NULL),
    (2, 99, 'flash', 'lol', 'AF', 'FLA-01');

INSERT INTO mibdf.sesion (id_usuario,id_sesion,id_usuario_proyecto,id_proyecto,id_usuario_locacion,id_locacion,titulo,tipo,inicio,notas) VALUES
    (1, 1, 1, 1, 1, 1, 'Retrato1', 'retrato', '2025-10-12 15:00:00-06', 'Luz natural'),
    (1, 2, 1, 2, 1, 2, 'Paisaje1', 'paisaje', '2026-02-14 05:30:00-06', NULL),
    (1, 3, 1, 1, 1, 1, 'Retrato2', 'retrato', '2026-05-10 14:00:00-06', NULL),
    (1, 4, 1, 2, 1, 1, 'Noche1', 'nocturna', '2026-08-08 18:00:00-06', NULL),
    (1, 5, 1, 1, 1, 3, 'Retrato3', 'retrato', '2026-10-01 09:00:00-06', 'Sesion registrada; todavia sin fotos'),
    (2, 1, 2, 1, 2, 1, 'Noche2', 'nocturna', '2025-12-20 18:30:00-06', NULL),
    (2, 2, 2, 99, 2, 2, 'Macro1', 'macro', '2026-03-07 07:00:00-06', NULL),
    (2, 3, 2, 1, 2, 1, 'Noche3', 'nocturna', '2026-06-06 18:00:00-06', NULL),
    (2, 99, 2, 99, 2, 2, 'Paisaje2', 'paisaje', '2026-09-05 16:00:00-06', NULL),
    (2, 100, 2, 99, 2, 99, 'Paisaje3', 'paisaje', '2026-10-02 06:00:00-06', 'Sesion registrada; todavia sin fotos');

INSERT INTO mibdf.foto (id_usuario,id_foto,id_usuario_sesion,id_sesion,id_usuario_identificado,nombre_archivo,fecha_toma,calificacion,notas) VALUES
    (1, 1, 1, 1, NULL, 'demo_u1_01.jpg', '2025-10-12 15:10:00-06', 2, NULL),
    (1, 2, 1, 1, NULL, 'demo_u1_02.jpg', '2025-10-12 15:20:00-06', 3, NULL),
    (1, 3, 1, 2, NULL, 'demo_u1_03.jpg', '2026-02-14 05:40:00-06', 4, NULL),
    (1, 4, 1, 2, NULL, 'demo_u1_04.jpg', '2026-02-14 05:40:00-06', 5, NULL),
    (1, 5, 1, 3, NULL, 'demo_u1_05.jpg', '2026-05-10 14:10:00-06', 1, NULL),
    (1, 6, 1, 3, NULL, 'demo_u1_06.jpg', '2026-05-10 14:20:00-06', 2, NULL),
    (1, 7, 1, 4, NULL, 'demo_u1_07.jpg', '2026-08-08 18:10:00-06', 3, NULL),
    (1, 8, 1, 4, NULL, 'demo_u1_08.jpg', '2026-08-08 18:20:00-06', NULL, NULL),
    (2, 1, 2, 1, NULL, 'demo_u2_01.jpg', '2025-12-20 18:40:00-06', 2, NULL),
    (2, 2, 2, 1, NULL, 'demo_u2_02.jpg', '2025-12-20 18:40:00-06', 3, NULL),
    (2, 3, 2, 2, NULL, 'demo_u2_03.jpg', '2026-03-07 07:10:00-06', 4, NULL),
    (2, 4, 2, 2, NULL, 'demo_u2_04.jpg', '2026-03-07 07:20:00-06', 5, NULL),
    (2, 5, 2, 3, NULL, 'demo_u2_05.jpg', '2026-06-06 18:10:00-06', 1, NULL),
    (2, 6, 2, 3, NULL, 'demo_u2_06.jpg', '2026-06-06 18:20:00-06', 2, NULL),
    (2, 7, 2, 99, NULL, 'demo_u2_07.jpg', '2026-09-05 16:10:00-06', 3, NULL),
    (2, 8, 2, 99, NULL, 'demo_u2_08.jpg', '2026-09-05 16:20:00-06', NULL, NULL);

INSERT INTO mibdf.foto_equipo (id_usuario,id_foto,id_usuario_equipo,id_equipo) VALUES
    (1, 1, 1, 1),
    (1, 1, 1, 2),
    (1, 2, 1, 1),
    (1, 2, 1, 2),
    (1, 3, 1, 1),
    (1, 3, 1, 2),
    (1, 4, 1, 1),
    (1, 4, 1, 2),
    (1, 5, 1, 1),
    (1, 5, 1, 3),
    (1, 6, 1, 1),
    (1, 6, 1, 3),
    (1, 7, 1, 1),
    (1, 7, 1, 3),
    (1, 7, 1, 4),
    (2, 1, 2, 1),
    (2, 1, 2, 2),
    (2, 2, 2, 1),
    (2, 2, 2, 2),
    (2, 3, 2, 1),
    (2, 3, 2, 2),
    (2, 4, 2, 1),
    (2, 4, 2, 2),
    (2, 5, 2, 1),
    (2, 5, 2, 2),
    (2, 6, 2, 1),
    (2, 6, 2, 2),
    (2, 7, 2, 1),
    (2, 7, 2, 2),
    (2, 7, 2, 3);

INSERT INTO mibdf.edicion (id_usuario,id_edicion,id_usuario_foto,id_foto,inicio,minutos,software,notas) VALUES
    (1, 1, 1, 1, '2025-10-13 09:00:00-06', 30, 'soft1', 'Exposicion'),
    (1, 2, 1, 1, '2026-01-05 09:00:00-06', 15, 'wtv2', 'Retoque adicional'),
    (1, 3, 1, 2, '2025-10-14 10:00:00-06', 20, 'soft1', NULL),
    (1, 4, 1, 3, '2026-02-15 10:00:00-06', 40, 'soft1', NULL),
    (1, 5, 1, 5, '2026-05-11 09:00:00-06', 25, 'wtv2', NULL),
    (1, 6, 1, 7, '2026-08-09 09:00:00-06', 50, 'soft1', NULL),
    (2, 1, 2, 1, '2025-12-21 09:00:00-06', 35, 'soft1', NULL),
    (2, 2, 2, 1, '2026-01-04 10:00:00-06', 10, 'wtv2', NULL),
    (2, 3, 2, 2, '2025-12-22 09:00:00-06', 25, 'soft1', NULL),
    (2, 4, 2, 3, '2026-03-08 09:00:00-06', 30, 'wtv2', NULL),
    (2, 5, 2, 5, '2026-06-07 09:00:00-06', 45, 'soft1', NULL),
    (2, 6, 2, 7, '2026-09-06 09:00:00-06', 20, 'wtv2', NULL);

-- Casos adicionales: propietarios distintos y claves parciales repetidas.
INSERT INTO mibdf.sesion (id_usuario,id_sesion,id_usuario_proyecto,id_proyecto,id_usuario_locacion,id_locacion,titulo,tipo,inicio,notas) VALUES
    (1,101,2,1,2,1,'Sesion colaborativa 1','retrato','2026-10-03 09:00:00-06',NULL),
    (2,101,1,1,1,1,'Sesion colaborativa 2','retrato','2026-10-03 10:00:00-06',NULL);
INSERT INTO mibdf.foto (id_usuario,id_foto,id_usuario_sesion,id_sesion,id_usuario_identificado,nombre_archivo,fecha_toma,calificacion,notas) VALUES
    (1,101,2,101,2,'colaboracion_u1.jpg','2026-10-03 10:10:00-06',5,NULL),
    (2,101,1,101,NULL,'colaboracion_u2.jpg','2026-10-03 09:10:00-06',NULL,NULL),
    (1,102,1,101,1,'autorretrato.jpg','2026-10-03 09:15:00-06',NULL,NULL);
INSERT INTO mibdf.foto_equipo (id_usuario,id_foto,id_usuario_equipo,id_equipo) VALUES
    (1,101,1,1), (1,101,2,1), (2,101,1,1), (2,101,2,1);
INSERT INTO mibdf.edicion (id_usuario,id_edicion,id_usuario_foto,id_foto,inicio,minutos,software,notas) VALUES
    (1,101,2,101,'2026-10-04 09:00:00-06',20,'soft1',NULL),
    (2,101,1,101,'2026-10-04 10:00:00-06',25,'wtv2',NULL);

SELECT pg_catalog.setval(pg_catalog.pg_get_serial_sequence('mibdf.usuario','id_usuario'), (SELECT MAX(id_usuario) FROM mibdf.usuario),true);
SELECT pg_catalog.setval(pg_catalog.pg_get_serial_sequence('mibdf.proyecto','id_proyecto'), (SELECT MAX(id_proyecto) FROM mibdf.proyecto),true);
SELECT pg_catalog.setval(pg_catalog.pg_get_serial_sequence('mibdf.locacion','id_locacion'), (SELECT MAX(id_locacion) FROM mibdf.locacion),true);
SELECT pg_catalog.setval(pg_catalog.pg_get_serial_sequence('mibdf.equipo','id_equipo'), (SELECT MAX(id_equipo) FROM mibdf.equipo),true);
SELECT pg_catalog.setval(pg_catalog.pg_get_serial_sequence('mibdf.sesion','id_sesion'), (SELECT MAX(id_sesion) FROM mibdf.sesion),true);
SELECT pg_catalog.setval(pg_catalog.pg_get_serial_sequence('mibdf.foto','id_foto'), (SELECT MAX(id_foto) FROM mibdf.foto),true);
SELECT pg_catalog.setval(pg_catalog.pg_get_serial_sequence('mibdf.edicion','id_edicion'), (SELECT MAX(id_edicion) FROM mibdf.edicion),true);
COMMIT;

-- Credenciales de practica: stephanie / Foto; fotografo_demo / Fotofoto. 
