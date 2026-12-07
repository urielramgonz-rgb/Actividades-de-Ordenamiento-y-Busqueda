/**
 * Programa principal para demostrar la solucion del Caso A.
 */
public class Main {

    /** Ejecuta las operaciones de la pila y de la lista enlazada. */
    public static void main(String[] args) {
        Producto p1 = new Producto("P001", "Laptop", "2027-03-20");
        Producto p2 = new Producto("P002", "Monitor", "2027-02-15");
        Producto p3 = new Producto("P003", "Teclado", "2027-05-10");

        // Pregunta 4: agrega y despacha con una pila (LIFO).
        PilaProductos estanteria = new PilaProductos();
        estanteria.agregar(p1);
        estanteria.agregar(p2);
        estanteria.agregar(p3);

        System.out.println("Producto despachado:");
        Producto despachado = estanteria.despachar();
        System.out.println(despachado);

        // Preguntas 5 y 6: ordena y busca con una lista enlazada.
        ListaProductos inventario = new ListaProductos();
        inventario.agregar(p1);
        inventario.agregar(p2);
        inventario.agregar(p3);

        inventario.ordenarPorCaducidad();
        System.out.println("\nInventario ordenado por caducidad:");
        inventario.mostrar();

        System.out.println("\nBusqueda del codigo P002:");
        Producto encontrado = inventario.buscarPorCodigo("P002");
        if (encontrado != null) {
            System.out.println(encontrado);
        } else {
            System.out.println("Producto no encontrado.");
        }
    }
}
