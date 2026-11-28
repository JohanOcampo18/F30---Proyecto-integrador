/** Clase base (abstracta) de los productos de la cafetería. */
public abstract class Producto {
    private final String nombre;
    private final double precio;

    protected Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }

    /** Polimorfismo: cada subclase describe su producto a su manera. */
    public abstract String descripcion();
}
