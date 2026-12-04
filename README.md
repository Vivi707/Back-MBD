# MiBDF — BackEnd, fase 5

Java 21 / Spring Boot 4.0.2 / Maven / JdbcTemplate / PostgreSQL 16+. Conserva los 12 endpoints de fase 4, incluido GET foto-equipo; corrige la distincion de colaboracion en el catalogo. Autenticacion HTTP Basic por solicitud con login real PostgreSQL. Solo uso local academico: HTTP sin TLS, no exponer en red ni usar claves reales. PostgreSQL debe exigir contrasena (scram-sha-256) a los dos roles de practica en pg_hba.conf; no usar trust para ellos. No publicar secretos. Los dos logins permitidos son stephanie y fotografo_demo. 

## Instalacion
Si la fase 3 o 4 ya funciona, ejecutar solamente database/ampliacion_rest.sql y database/ampliacion_foto_equipo.sql en psql como postgres. Ambos son repetibles y no modifican registros ni tablas. Para una instalacion nueva, ejecutar en orden database/creacion_bd.sql, database/datos.sql, database/ampliacion_rest.sql y database/ampliacion_foto_equipo.sql en psql como administrador. Los scripts de practica contienen credenciales de demostracion, no usar en produccion.

Desde PowerShell, dentro de la carpeta que contiene pom.xml:
```
mvn clean compile
mvn spring-boot:run
```
No se necesitan variables de usuario ni contrasena. El puerto es 8080, solo loopback. Configuracion de URL opcional: MIBDF_DB_URL. Cada solicitud a /api/ debe llevar Authorization: Basic <base64(usuario:clave)>. Sin credenciales o con credenciales incorrectas se espera 401; si PostgreSQL no esta disponible, 503. El navegador puede solicitar usuario y clave; para alternar usuarios usar curl.exe o clientes REST con cabecera explicita. CORS permite solamente localhost:5500 y 127.0.0.1:5500 para el futuro FrontEnd.

Ejemplo PowerShell (curl solicita la clave sin mostrarla):
```
curl.exe -i -u stephanie http://localhost:8080/api/v1/identidad
curl.exe -i -u fotografo_demo http://localhost:8080/api/v1/identidad
```

## Autenticacion y acceso a datos
AutenticacionFiltro lee la cabecera Basic, admite solo los dos logins de practica, abre una conexion PostgreSQL real y comprueba fn_usuario_actual(). ConexionPorSolicitud la vincula al hilo actual mediante ThreadLocal; SingleConnectionDataSource evita que JdbcTemplate cierre la conexion antes de terminar la solicitud. JdbcConfig proporciona el JdbcTemplate a los repositorios existentes. Finalmente el filtro elimina la referencia y cierra la conexion real. No hay sesion HTTP ni pool compartido; cada solicitud vuelve a autenticarse. Este diseno es sencillo para la demostracion local, no es una arquitectura de produccion. La fase 5 conserva la autenticacion de fase 3 y el GET foto-equipo de fase 4. CORS no es autenticacion.

## Endpoints GET (200)
- `/api/v1/proyectos`: resumen de proyectos propios, con minutos de edicion.
- `/api/v1/catalogo`: lista de `{tipo,idUsuario,id,etiqueta,colaboracion}`. Seleccionar ambas partes de la clave para referencias a entidades debiles. Para tipo usuario, idUsuario e id coinciden. No muestra detalles privados. `colaboracion` es booleano: sesion con proyecto o locacion ajenos, foto con sesion o equipo ajenos, edicion de foto ajena; se calcula respecto al creador del registro. No implica permisos de invitacion ni colaboracion transitiva. Identificar una persona no equivale a colaborar.
- `/api/v1/identidad`: `{idUsuario,login}` de la solicitud autenticada.
- `/api/v1/reportes/edicion-anual`: `{anio,minutosEdicion}` de ediciones propias.

- `/api/v1/foto-equipo`: asociaciones existentes de las fotografias propias (equipos propios o ajenos). Retorna una lista de `{idUsuario,idFoto,nombreArchivo,idUsuarioEquipo,idEquipo,equipo}`; lista vacia si no hay asociaciones. La vista filtra por `fn_usuario_actual()` y une ambas claves completas. No otorga SELECT directo sobre las tablas.

## Endpoints POST (201 sin cuerpo)
Todos reciben JSON (`Content-Type: application/json`). 400 por datos invalidos o integridad; 409 por duplicados. Identificadores de ejemplo deben existir en el catalogo de la instalacion. Cada POST modifica realmente la BD. Las fechas con hora usan formato ISO 8601 con desplazamiento -06:00.

### POST `/api/v1/proyectos`
```json
{"titulo": "Proyecto nuevo", "descripcion": null, "fechaInicio": "2026-12-04", "fechaFin": null}
```

### POST `/api/v1/locaciones`
```json
{"nombre": "Estudio REST", "pais": "Costa Rica", "provincia": "Alajuela", "descripcion": null}
```

### POST `/api/v1/equipos`
```json
{"tipo": "camara", "marca": "Marca", "modelo": "Modelo", "numeroSerie": null}
```

### POST `/api/v1/sesiones`
```json
{"idUsuarioProyecto": 2, "idProyecto": 1, "idUsuarioLocacion": 2, "idLocacion": 1, "titulo": "Sesion REST", "tipo": "retrato", "inicio": "2026-12-04T12:00:00-06:00", "notas": null}
```

### POST `/api/v1/fotos`
```json
{"idUsuarioSesion": 2, "idSesion": 1, "idUsuarioIdentificado": 2, "nombreArchivo": "prueba-rest.jpg", "fechaToma": "2026-12-04T12:30:00-06:00", "calificacion": 5, "notas": null}
```

### POST `/api/v1/foto-equipo`
```json
{"idFoto": 102, "idUsuarioEquipo": 2, "idEquipo": 1}
```

### POST `/api/v1/ediciones`
```json
{"idUsuarioFoto": 2, "idFoto": 1, "inicio": "2026-12-04T13:00:00-06:00", "minutos": 20, "software": "GIMP", "notas": null}
```

Para foto-equipo se debe seleccionar una foto propia (la base solo permite insertar asociaciones de fotos propias) y un equipo propio o ajeno. Para sesion, foto y edicion, la clave de referencia puede pertenecer a otro usuario. `idUsuarioIdentificado` es opcional y puede ser null. No se ofrecen UPDATE ni DELETE porque los roles existentes no los autorizan y la funcionalidad solicitada es creacion y consulta.

## Defensa
Controller recibe HTTP y valida el record de entrada; Service coordina; Repository define el contrato; JdbcRepository ejecuta SQL parametrizado. RowMapper convierte las filas del catalogo y reportes a records Java. Los signos ? son parametros, las FK compuestas validan el propietario y el id de referencia, y RLS impide insertar como otro creador. El catalogo no sustituye las vistas privadas. En fase 3 se autentica cada solicitud sin cambiar SESSION_USER ni los permisos RLS.

## Validacion
La fase 2 fue ejecutada en Windows: 11 endpoints positivos y tres pruebas negativas (400, 400, 409). Fase 3 fue comprobada por la estudiante: autenticacion de ambos usuarios, rechazo de credenciales invalidas y ausentes, proyectos separados e insercion colaborativa. Fase 5 requiere compilar y probar el catalogo y el GET foto-equipo con ambos usuarios. Los scripts de creacion y datos permanecen intactos; solo se agrega una columna calculada a la vista de catalogo. No ejecutar nuevamente los scripts de creacion y datos sobre una instalacion existente.
