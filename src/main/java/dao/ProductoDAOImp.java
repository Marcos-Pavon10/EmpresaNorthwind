package dao;

import database.DBConnection;
import database.SchemeDB;
import model.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ProductoDAOImp implements ProductoDAO {
    private Connection connection;
    private PreparedStatement preparedStatement;

    public ProductoDAOImp(){
        connection = DBConnection.getConnection();
    }

    @Override
    public void mostrarTodosLosProductos() {
        System.out.println("\n--- TODOS LOS PRODUCTOS ---");

        String sql = String.format(
                "SELECT * FROM %s",
                SchemeDB.TAB_NAME
        );

        try {
            preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                System.out.println(
                        String.format("%d - %s - %s - %d uds - %.2f €",
                                rs.getInt(SchemeDB.COL_ID),
                                rs.getString(SchemeDB.COL_NAME),
                                rs.getString(SchemeDB.COL_DES),
                                rs.getInt(SchemeDB.COL_CANT),
                                rs.getDouble(SchemeDB.COL_PRECIO)
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void mostrarProductosFav() {
        System.out.println("\n--- PRODUCTOS FAVORITOS ---");

        String sql = String.format(
                "SELECT p.%s, p.%s, p.%s, p.%s, p.%s " +
                        "FROM %s pf JOIN %s p ON pf.%s = p.%s",
                SchemeDB.COL_ID,
                SchemeDB.COL_NAME,
                SchemeDB.COL_DES,
                SchemeDB.COL_CANT,
                SchemeDB.COL_PRECIO,
                SchemeDB.TAB_FAV,
                SchemeDB.TAB_NAME,
                SchemeDB.COL_ID_PRODUCTO,
                SchemeDB.COL_ID
        );

        try {
            preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                System.out.println(
                        String.format("%d - %s - %s - %d uds - %.2f €",
                                rs.getInt(SchemeDB.COL_ID),
                                rs.getString(SchemeDB.COL_NAME),
                                rs.getString(SchemeDB.COL_DES),
                                rs.getInt(SchemeDB.COL_CANT),
                                rs.getDouble(SchemeDB.COL_PRECIO)
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public void mostrarProductosConPrecioMenorA600() {
        System.out.println("\n--- PRODUCTOS CON PRECIO < 600€ ---");

        String sql = String.format(
                "SELECT * FROM %s WHERE %s < %d",
                SchemeDB.TAB_NAME,
                SchemeDB.COL_PRECIO,
                600
        );

        try {
            preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                System.out.println(
                        String.format("%d - %s - %s - %d uds - %.2f €",
                                rs.getInt(SchemeDB.COL_ID),
                                rs.getString(SchemeDB.COL_NAME),
                                rs.getString(SchemeDB.COL_DES),
                                rs.getInt(SchemeDB.COL_CANT),
                                rs.getDouble(SchemeDB.COL_PRECIO)
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void insertarFavoritosMayoresA1000() {
        System.out.println("\n--- INSERTANDO FAVORITOS > 1000€ ---");

        String sql = String.format(
                "INSERT IGNORE INTO %s (%s) " +
                        "SELECT %s FROM %s WHERE %s > %d",
                SchemeDB.TAB_FAV,
                SchemeDB.COL_ID_PRODUCTO,
                SchemeDB.COL_ID,
                SchemeDB.TAB_NAME,
                SchemeDB.COL_PRECIO,
                1000
        );

        try {
            preparedStatement = connection.prepareStatement(sql);
            int insertados = preparedStatement.executeUpdate();

            System.out.println(insertados + " productos añadidos como favoritos.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public ArrayList<Producto> listarProductos() {
        ArrayList<Producto> lista = new ArrayList<>();

        String sql = String.format(
                "SELECT * FROM %s",
                SchemeDB.TAB_NAME
        );

        try {
            preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt(SchemeDB.COL_ID),
                        rs.getString(SchemeDB.COL_NAME),
                        rs.getString(SchemeDB.COL_DES),
                        rs.getInt(SchemeDB.COL_CANT),
                        rs.getDouble(SchemeDB.COL_PRECIO)
                );

                lista.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}

