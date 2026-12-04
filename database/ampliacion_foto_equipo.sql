-- Ejecutar como postgres. No modifica datos; se puede repetir.
\set ON_ERROR_STOP on
\connect mibdf
BEGIN;
SET LOCAL ROLE mibdf_owner;
-- Solo las asociaciones de las fotografias del usuario autenticado.
CREATE OR REPLACE VIEW mibdf.vw_foto_equipo_rest WITH (security_barrier=true) AS
SELECT fe.id_usuario, fe.id_foto, f.nombre_archivo,
       fe.id_usuario_equipo, fe.id_equipo,
       (e.marca || ' ' || e.modelo) AS equipo
FROM mibdf.foto_equipo fe
JOIN mibdf.foto f ON (f.id_usuario, f.id_foto) = (fe.id_usuario, fe.id_foto)
JOIN mibdf.equipo e ON (e.id_usuario, e.id_equipo) = (fe.id_usuario_equipo, fe.id_equipo)
WHERE fe.id_usuario = mibdf.fn_usuario_actual();
REVOKE ALL ON mibdf.vw_foto_equipo_rest FROM PUBLIC;
GRANT SELECT ON mibdf.vw_foto_equipo_rest TO mibdf_app;
COMMIT;
