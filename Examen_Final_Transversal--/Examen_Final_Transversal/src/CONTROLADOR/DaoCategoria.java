package CONTROLADOR;

import java.sql.Connection;
import CONEXION.conexion;
import MODELO.*;
import java.sql.SQLException;
import java.sql.CallableStatement;
import java.util.ArrayList;
import java.sql.ResultSet;

public class DaoCategoria {
    private Connection con;
    
    public DaoCategoria() {
    }
    
    //Agregar Categoria
    public boolean agregarCategoria(Categoria c) throws SQLException{
        boolean centinela = false; //Variable que verifica si se guarda o no Persona 
        try {
            //abrir la conexion
            this.con = conexion.obtenerConexion();
            //Crear llamada a la query para agregar a la base de datos 
            String query = "insert into CATEGORIA values (?,?)";
            //Creamos el CallableStatement que permite ejecutar querys en el servidor 
            CallableStatement cstmt = this.con.prepareCall(query);
            //Entregar los atributos que queremos guardar
            cstmt.setString(1,c.getCodigo());
            cstmt.setString(2,c.getNombre());
            //Ejecutar y verificar si guardo el objeto
            if(cstmt.executeUpdate()>0){
                centinela = true; 
            }
        } catch (Exception e) {
            System.out.println("Error al agregar Libro "+e.getMessage());
        }finally{
            //Cerrar conexion
            if (this.con != null) this.con.close();
        }
        return centinela;
    }
    
    //Eliminar Categoria
    public boolean eliminarCategoria (String codigo) throws SQLException{
        boolean centinela = false ;
        try {
            this.con = conexion.obtenerConexion();
            String query = "delete from CATEGORIA where codigo = ?";
            CallableStatement cstmt = this.con.prepareCall(query);
            cstmt.setString(1, codigo);
            
            if(cstmt.executeUpdate()>0){
                centinela = true;
            }
        } catch (Exception e) {
            System.out.println("Error al eliminar "+e.getMessage());
        }finally{
            if (this.con != null) this.con.close();
        }
        return centinela ; 
    }
    
    //Listar Categoria
    public ArrayList<Categoria> listarCategoria() throws SQLException{
        ArrayList<Categoria> listado = new ArrayList<>();
        try {
            this.con = conexion.obtenerConexion();
            String query = "select * from CATEGORIA";
            CallableStatement cstmt = this.con.prepareCall(query);
            //Creamos un resultset para capturar la informacion en bruto
            ResultSet rs = cstmt.executeQuery();
            //Formatear la informacion en bruto a tipo Arraylist De Persona 
            while(rs.next()){
                Categoria c = new Categoria();
                c.setCodigo(rs.getString("CODIGO"));
                c.setNombre(rs.getString("NOMBRE"));
                //Agregamos al ArrayList cada persona que encontremos 
                listado.add(c);
            }
            
        } catch (Exception e) {
            System.out.println("Error al listar Categoria "+e.getMessage());
        }finally{
            if (this.con != null) this.con.close();
        }
        return listado;
    }
}
