public class Comida extends Producto {
    private final boolean caliente;

    public Comida(String nombre, double precio, boolean caliente) {
        super(nombre, precio);
        this.caliente = caliente;
    }

    @Override
    public String descripcion() {
        return "Comida: " + getNombre() + (caliente ? " (caliente)" : " (fría)") + " - $" + getPrecio();
    }
}
