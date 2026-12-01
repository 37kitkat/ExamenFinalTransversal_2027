package CONEXION;

import java.sql.Connection;
import java.sql.DriverManager;

public class conexion {
    //Crear una variable que permita Conectar con la BD
    private static Connection con ;
    //Credenciales 
    private String usuario ="xxx";
    private String contrasenia ="xxx";
    //ruta de la conexion del servidor
    private String url = "jdbc:oracle:thin:"+usuario+"/"+contrasenia+"@localhost:1521:xe";
    
    //El constructor es el que inicializa la conexion
    public conexion() {
        try {
            //Cargar la libreria de ojdbc para conectar a oracle
            Class.forName("oracle.jdbc.OracleDriver").newInstance();
            this.con = DriverManager.getConnection(url,usuario,contrasenia);
        } catch (Exception e) {
            System.out.println("Error de Conexion."+e.getMessage());
        }
    }
    //getConexion : Metodo para obtener la conexion

    public static Connection obtenerConexion() {
        return con;
    }
}
