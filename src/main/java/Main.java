import controller.EmpresaController;

public class Main {
    public static void main(String[] args) {
        // Crear el controlador principal de la empresa
        EmpresaController controller = new EmpresaController();

        System.out.println("\n-----------------------------");
        controller.mostrarTodosLosProductos();

        System.out.println("\n-----------------------------");
        controller.mostrarProductosFav();

        System.out.println("\n-----------------------------");
        controller.mostrarProductosConPrecioMenorA600();

        System.out.println("\n-----------------------------");
        controller.insertarFavoritosMayoresA1000();

        System.out.println("\n-----------------------------");
        controller.mostrarProductosFav();
    }
}
