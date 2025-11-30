package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static Connection connection;

    public static Connection getConnection(){
        if (connection==null)
            createConnection();
        return connection;
    }

    private static void createConnection(){
        String user = "root";
        String pass = "";
        String url = "jdbc:mysql://localhost:3306/almacen";
        try{
            connection = DriverManager.getConnection(url,user,pass);
        } catch (Exception e) {
            System.out.println("Fallo en la conexión");
            System.out.println(e.getMessage());
        }
    }
}
