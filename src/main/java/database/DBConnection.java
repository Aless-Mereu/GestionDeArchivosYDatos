package database;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    //establecemos la conexion
    public static Connection connection;

    public static Connection getConnection() {
        if (connection == null) {
            createConnection();
        }
        return connection;
    }
    private static void createConnection() {
        Properties prop = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/db.properties");
            prop.load(fis);
            String user = prop.getProperty("user");
            String pass = prop.getProperty("pass");
            String url = prop.getProperty("url");
            connection = DriverManager.getConnection(url, user, pass);
        } catch (FileNotFoundException e) {
            System.out.println("El fichero indicado no existe " + e.getMessage());
        } catch (IOException e) {
            System.out.println("No tienes permiso de acceso al fichero" + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error al conectar " + e.getMessage());
        }

    }

}
