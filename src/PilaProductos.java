/**
 * Pila de productos construida con nodos enlazados.
 * Sigue el principio LIFO: el ultimo producto en entrar es el primero en salir.
 */
public class PilaProductos {

    private Nodo cima;

    /** Crea una pila vacia. */
    public PilaProductos() {
        cima = null;
    }

    /** Agrega un producto en la cima de la pila. */
    public void agregar(Producto producto) {
        if (producto == null) {
            return;
        }

        Nodo nuevo = new Nodo(producto);
        nuevo.setSiguiente(cima);
        cima = nuevo;
    }

    /**
     * Elimina y devuelve el producto que esta en la cima.
     * Devuelve null cuando la pila esta vacia.
     */
    public Producto despachar() {
        if (cima == null) {
            return null;
        }

        Producto producto = cima.getDato();
        cima = cima.getSiguiente();
        return producto;
    }
    /** Muestra los productos desde la cima hasta la base sin modificar la pila. */
    public void mostrar() {
        Nodo actual = cima;

        if (actual == null) {
            System.out.println("La pila esta vacia.");
            return;
        }

        while (actual != null) {
        System.out.println(actual.getDato());
        actual = actual.getSiguiente();
        }
}
}
