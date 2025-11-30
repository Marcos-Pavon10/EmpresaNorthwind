package database;

public interface SchemeDB {
    String TAB_NAME = "productos";
    String COL_NAME = "nombre";
    String COL_DES = "descripcion";
    String COL_CANT = "cantidad";
    String COL_PRECIO = "precio";

    String TAB_FAV = "productos_fav";
    String COL_ID = "id";
    String COL_ID_PRODUCTO = "id_producto";

}
