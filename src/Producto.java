/**
 * Representa un producto del inventario del almacen.
 */
public class Producto {

    private String codigo;
    private String nombre;
    private String fechaCaducidad;

    /**
     * Crea un producto con su codigo, nombre y fecha de caducidad.
     * La fecha debe escribirse en formato AAAA-MM-DD.
     */
    public Producto(String codigo, String nombre, String fechaCaducidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.fechaCaducidad = fechaCaducidad;
    }

    /** Obtiene el codigo del producto. */
    public String getCodigo() {
        return codigo;
    }

    /** Modifica el codigo del producto. */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /** Obtiene el nombre del producto. */
    public String getNombre() {
        return nombre;
    }

    /** Modifica el nombre del producto. */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** Obtiene la fecha de caducidad. */
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    /** Modifica la fecha de caducidad. */
    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    /** Devuelve los datos del producto en forma de texto. */
    @Override
    public String toString() {
        return codigo + " - " + nombre + " - Caducidad: " + fechaCaducidad;
    }
}
