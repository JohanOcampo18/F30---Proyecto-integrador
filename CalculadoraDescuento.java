/** Interfaz funcional: recibe el total y devuelve el valor del descuento. */
@FunctionalInterface
public interface CalculadoraDescuento {
    double calcular(double total);
}
