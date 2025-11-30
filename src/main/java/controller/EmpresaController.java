package controller;

import dao.ProductoDAOImp;

public class EmpresaController {

    private ProductoDAOImp productoDAOImp;

    public EmpresaController() {

        this.productoDAOImp = new ProductoDAOImp();
    }

    public void mostrarTodosLosProductos() {
        productoDAOImp.mostrarTodosLosProductos();
    }

    public void mostrarProductosFav() {
        productoDAOImp.mostrarProductosFav();
    }

    public void mostrarProductosConPrecioMenorA600() {
        productoDAOImp.mostrarProductosConPrecioMenorA600();
    }

    public void insertarFavoritosMayoresA1000() {
        productoDAOImp.insertarFavoritosMayoresA1000();
    }
}
