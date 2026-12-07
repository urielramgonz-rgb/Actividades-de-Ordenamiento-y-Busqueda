/**
 * Nodo que almacena un producto y la referencia al siguiente nodo.
 */
public class Nodo {

    private Producto dato;
    private Nodo siguiente;

    /** Crea un nodo que contiene el producto indicado. */
    public Nodo(Producto dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    /** Obtiene el producto almacenado en el nodo. */
    public Producto getDato() {
        return dato;
    }

    /** Cambia el producto almacenado en el nodo. */
    public void setDato(Producto dato) {
        this.dato = dato;
    }

    /** Obtiene la referencia al siguiente nodo. */
    public Nodo getSiguiente() {
        return siguiente;
    }

    /** Cambia la referencia al siguiente nodo. */
    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}
