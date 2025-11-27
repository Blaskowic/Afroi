package Config;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    public static Connection con;
    public static String usuario = "root";
    public static String url = "jdbc:mysql://localhost/afroi_db";
    public static String passw = "";

    // Constructor que abre la conexión
    public Conexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, usuario, passw);
            System.out.println("Conexión establecida con éxito.");
        } catch (Exception e) {
            e.printStackTrace(); // muestra el error real
        }
    }

    public Connection getConexion() {
        return con;
    }

    public static void cerrar() {
        try {
            if (con != null) {
                con.close();
                System.out.println("Conexión cerrada correctamente.");
            }
        } catch (Exception e) {
            System.out.println("Error no se logró cerrar la conexion....");
        }
    }

    }
