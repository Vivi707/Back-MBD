package teccr.mibdf.data;
// Etiqueta minima para seleccionar registros propios o ajenos por clave completa.
public record Referencia(String tipo, int idUsuario, int id, String etiqueta, boolean colaboracion) {}
