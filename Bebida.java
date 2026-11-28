public class Bebida extends Producto {
    private final String tamano;

    public Bebida(String nombre, double precio, String tamano) {
        super(nombre, precio);
        this.tamano = tamano;
    }

    @Override
    public String descripcion() {
        return "Bebida: " + getNombre() + " (" + tamano + ") - $" + getPrecio();
    }
}
