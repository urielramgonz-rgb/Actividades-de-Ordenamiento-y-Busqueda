public class Main {

    public static void main(String[] args) {
        Producto p1 = new Producto("P001", "Laptop", "2027-03-20");
        Producto p2 = new Producto("P002", "Monitor", "2027-02-15");
        Producto p3 = new Producto("P003", "Teclado", "2027-05-10");

        // PRUEBA 1: pila con comportamiento LIFO.
        PilaProductos estanteria = new PilaProductos();
        estanteria.agregar(p1);
        estanteria.agregar(p2);
        estanteria.agregar(p3);

        System.out.println("***** PILA (LIFO) *****");
        System.out.println("Productos en la pila:");
        estanteria.mostrar();

        System.out.println("\nProducto despachado:");
        Producto despachado = estanteria.despachar();
        System.out.println(despachado);

        // Se crea la lista enlazada.
        ListaProductos inventario = new ListaProductos();

        // Se muestra la lista antes de agregar productos.
        System.out.println("\n***** LISTA ANTES DE AGREGAR *****");
        inventario.mostrar();
        System.out.println("(La lista esta vacia.)");

        // Se agregan los productos a la lista.
        inventario.agregar(p1);
        inventario.agregar(p2);
        inventario.agregar(p3);

        // Se muestra la lista antes de ordenarla.
        System.out.println("\n***** LISTA DESPUES DE AGREGAR *****");
        inventario.mostrar();

        // PRUEBA 2: ordenamiento Burbuja por fecha de caducidad.
        System.out.println("\n***** ORDENAMIENTO BURBUJA *****");
        inventario.ordenarPorCaducidad();
        System.out.println("Lista ordenada por caducidad:");
        inventario.mostrar();

        // Se muestra la lista antes de realizar las búsquedas.
        System.out.println("\n***** LISTA *****");
        inventario.mostrar();

        // PRUEBA 3: búsqueda lineal de un código existente.
        System.out.println("\n***** BUSQUEDA LINEAL *****");
        System.out.println("Buscando el codigo P002:");
        Producto encontrado = inventario.buscarPorCodigo("P002");

        if (encontrado != null) {
            System.out.println("Producto encontrado:");
            System.out.println(encontrado);
        } else {
            System.out.println("Producto no encontrado.");
        }

        // PRUEBA 4: búsqueda lineal de un código inexistente.
        System.out.println("\n***** BUSQUEDA LINEAL, PRODUCTO INEXISTENTE *****");
        System.out.println("Buscando el codigo P999:");
        Producto noEncontrado = inventario.buscarPorCodigo("P999");

        if (noEncontrado != null) {
            System.out.println("Producto encontrado:");
            System.out.println(noEncontrado);
        } else {
            System.out.println("Producto no encontrado.");
        }
    }
}
