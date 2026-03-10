package library.pack;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection conn = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/LibraryCentral",
                    "root",
                    "MySql@2026!"
            );

            System.out.println("Conexion exitosa a MySQL");

        } catch (Exception e) {
            System.out.println("Error de conexion:");
            e.printStackTrace();
        }

        return conn;
    }
}