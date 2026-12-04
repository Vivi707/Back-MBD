-- Ejecutar como postgres en mibdf, una sola vez o nuevamente sin duplicar datos.
\set ON_ERROR_STOP on
\connect mibdf
BEGIN;
SET LOCAL ROLE mibdf_owner;
-- Catalogo de referencias: solo identificadores y etiquetas de seleccion.
-- No concede SELECT sobre tablas, no expone correos, notas ni credenciales.
-- La fila de edicion es visible unicamente a su creador.
-- Colaboracion: referencia directa a un recurso ajeno; identificar una persona no implica colaboracion.
-- La quinta columna se agrega al final para conservar compatibilidad con la vista anterior.
CREATE OR REPLACE VIEW mibdf.vw_catalogo_rest WITH (security_barrier=true) AS
SELECT c.tipo, c.id_usuario, c.id, c.etiqueta, c.colaboracion
FROM (
    SELECT 'usuario'::text AS tipo, id_usuario, id_usuario AS id, nombre::text AS etiqueta, false AS colaboracion FROM mibdf.usuario
    UNION ALL SELECT 'proyecto', id_usuario, id_proyecto, titulo, false FROM mibdf.proyecto
    UNION ALL SELECT 'locacion', id_usuario, id_locacion, nombre, false FROM mibdf.locacion
    UNION ALL SELECT 'equipo', id_usuario, id_equipo, marca || ' ' || modelo, false FROM mibdf.equipo
    UNION ALL SELECT 'sesion', id_usuario, id_sesion, titulo,
        (id_usuario <> id_usuario_proyecto OR id_usuario <> id_usuario_locacion)
        FROM mibdf.sesion
    UNION ALL SELECT 'foto', f.id_usuario, f.id_foto, f.nombre_archivo,
        (f.id_usuario <> f.id_usuario_sesion OR EXISTS (
            SELECT 1 FROM mibdf.foto_equipo fe
            WHERE fe.id_usuario = f.id_usuario AND fe.id_foto = f.id_foto
              AND fe.id_usuario_equipo <> f.id_usuario
        )) FROM mibdf.foto f
    UNION ALL SELECT 'edicion', id_usuario, id_edicion, software || ' (' || minutos || ' min)',
        (id_usuario <> id_usuario_foto) FROM mibdf.edicion
       WHERE id_usuario = mibdf.fn_usuario_actual()
) c
WHERE mibdf.fn_usuario_actual() IS NOT NULL;
REVOKE ALL ON mibdf.vw_catalogo_rest FROM PUBLIC;
GRANT SELECT ON mibdf.vw_catalogo_rest TO mibdf_app;
COMMIT;
