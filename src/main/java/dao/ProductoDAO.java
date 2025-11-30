package dao;

import model.Producto;

import java.util.ArrayList;

public interface ProductoDAO {
    void mostrarTodosLosProductos();
    void mostrarProductosFav();
    void mostrarProductosConPrecioMenorA600();
    void insertarFavoritosMayoresA1000();
    ArrayList<Producto> listarProductos();
}
