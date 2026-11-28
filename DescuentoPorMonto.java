/** Regla: si el total es > $10 aplica 15 %; si no, 0 %. Usa una expresión lambda. */
public class DescuentoPorMonto implements ReglaDescuento {

    private final CalculadoraDescuento calculadora =
            total -> total > 10 ? total * 0.15 : 0.0;   // <-- LAMBDA

    @Override
    public String getNombre() { return "15% si el total es mayor a $10"; }

    @Override
    public double aplicar(double total) {
        return total - calculadora.calcular(total);
    }
}
