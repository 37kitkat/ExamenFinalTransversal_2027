package CONTROLADOR;

import java.sql.Connection;
import CONEXION.conexion;
import MODELO.*;
import java.sql.SQLException;
import java.sql.CallableStatement;
import java.util.ArrayList;
import java.sql.ResultSet;

public class DaoBiblioteca {
    private Connection con;

    public DaoBiblioteca() {
    }
    
    //Agregar Libro
    public boolean agregarLibro(Libro l) throws SQLException{
        boolean centinela = false; //Variable que verifica si se guarda o no Persona 
        try {
            //abrir la conexion
            this.con = conexion.obtenerConexion();
            //Crear llamada a la query para agregar a la base de datos 
            String query = "insert into LIBRO values (?,?,?,?,?,?,?,?)";
            //Creamos el CallableStatement que permite ejecutar querys en el servidor 
            CallableStatement cstmt = this.con.prepareCall(query);
            //Entregar los atributos que queremos guardar
            cstmt.setString(1,l.getCodigo());
            cstmt.setString(2,l.getTitulo());
            cstmt.setString(3,l.getAutor());
            cstmt.setInt(4,l.getAnio());
            cstmt.setInt(5,l.getPaginas());
            cstmt.setInt(6,l.getStock());
            cstmt.setInt(7,l.getPrecio());
            cstmt.setString(8, l.getFkCategoria());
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
    
    //Eliminar Libro
    public boolean eliminarLibro (String codigo) throws SQLException{
        boolean centinela = false ;
        try {
            this.con = new CONEXION.conexion().obtenerConexion();
            String query = "delete from LIBRO where codigo = ?";
            CallableStatement cstmt = this.con.prepareCall(query);
            cstmt.setString(1, codigo);
            
            if(cstmt.executeUpdate()>0){
                centinela = true;
            }
        } catch (Exception e) {
            System.out.println("Error al Libro "+e.getMessage());
        }finally{
            this.con.close();
        }
        return centinela ; 
    }
    
    //Listar Libro
    public ArrayList<Libro> listarLibro() throws SQLException{
        ArrayList<Libro> listado = new ArrayList<>();
        try {
            this.con = new CONEXION.conexion().obtenerConexion();
            String query = "select * from LIBRO";
            CallableStatement cstmt = this.con.prepareCall(query);
            //Creamos un resultset para capturar la informacion en bruto
            ResultSet rs = cstmt.executeQuery();
            //Formatear la informacion en bruto a tipo Arraylist De Persona 
            while(rs.next()){
                Libro l = new Libro();
                l.setCodigo(rs.getString("CODIGO"));
                l.setTitulo(rs.getString("TITULO"));
                l.setAutor(rs.getString("AUTOR"));
                l.setAnio(rs.getInt("ANIO"));
                l.setPaginas(rs.getInt("PAGINAS"));
                l.setStock(rs.getInt("STOCK"));
                l.setPrecio(rs.getInt("PRECIO"));
                l.setFkCategoria(rs.getString("FK_CATEGORIA"));
                //Agregamos al ArrayList cada persona que encontremos 
                listado.add(l);
            }
            
        } catch (Exception e) {
            System.out.println("Error al listar Libro "+e.getMessage());
        }finally{
            this.con.close();
        }
        return listado;
    }
    
    public boolean actualizarLibro(Libro l) {
        boolean centinela = false;
        try {
            this.con = new CONEXION.conexion().obtenerConexion();
            String sql = "UPDATE LIBRO SET TITULO = ?, AUTOR = ?, ANIO = ?, PAGINAS = ?, STOCK = ?, PRECIO = ?, FK_CATEGORIA = ? WHERE CODIGO = ?";
            java.sql.CallableStatement cstmt = this.con.prepareCall(sql);
            cstmt.setString(1, l.getTitulo());
            cstmt.setString(2, l.getAutor());
            cstmt.setInt(3, l.getAnio());
            cstmt.setInt(4, l.getPaginas());
            cstmt.setInt(5, l.getStock());
            cstmt.setInt(6, l.getPrecio());
            cstmt.setString(7, l.getFkCategoria());
            cstmt.setString(8, l.getCodigo());
            if (cstmt.executeUpdate() > 0) {
                centinela = true;
            }
        } catch (Exception e) {
            System.out.println("Error al actualizar Libro " + e.getMessage());
        } finally {
            try {
                if (this.con != null) {
                    this.con.close();
                }
            } catch (Exception e) {
            }
        }
        return centinela;
    }
}
