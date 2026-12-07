/**
 * Lista enlazada propia para almacenar, ordenar y buscar productos.
 */
public class ListaProductos {

    private Nodo cabeza;

    /** Crea una lista vacia. */
    public ListaProductos() {
        cabeza = null;
    }

    /** Agrega un producto al final de la lista. */
    public void agregar(Producto producto) {
        if (producto == null) {
            return;
        }

        Nodo nuevo = new Nodo(producto);

        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }

        Nodo actual = cabeza;
        while (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        }
        actual.setSiguiente(nuevo);
    }

    /**
     * Ordena la lista por fecha de caducidad, de la mas proxima a la mas lejana,
     * mediante el algoritmo de Burbuja.
     * Las fechas deben estar en formato AAAA-MM-DD para compararse correctamente.
     */
    public void ordenarPorCaducidad() {
        boolean huboCambio;

        do {
            huboCambio = false;
            Nodo actual = cabeza;

            while (actual != null && actual.getSiguiente() != null) {
                Nodo siguiente = actual.getSiguiente();

                if (actual.getDato().getFechaCaducidad()
                        .compareTo(siguiente.getDato().getFechaCaducidad()) > 0) {
                    Producto temporal = actual.getDato();
                    actual.setDato(siguiente.getDato());
                    siguiente.setDato(temporal);
                    huboCambio = true;
                }

                actual = siguiente;
            }
        } while (huboCambio);
    }

    /**
     * Busca un producto por su codigo mediante busqueda lineal.
     * Devuelve el producto encontrado o null si no existe.
     */
    public Producto buscarPorCodigo(String codigo) {
        if (codigo == null) {
            return null;
        }

        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.getDato().getCodigo().equalsIgnoreCase(codigo)) {
                return actual.getDato();
            }
            actual = actual.getSiguiente();
        }

        return null;
    }

    /** Muestra todos los productos de la lista, en su orden actual. */
    public void mostrar() {
        Nodo actual = cabeza;

        while (actual != null) {
            System.out.println(actual.getDato());
            actual = actual.getSiguiente();
        }
    }
}
