/**
 * Abstracción de una regla de descuento.
 * Principio abierto/cerrado: se agregan reglas nuevas creando
 * nuevas clases que la implementen, sin modificar el código existente.
 */
public interface ReglaDescuento {
    String getNombre();
    double aplicar(double total); // devuelve el total ya con descuento
}
