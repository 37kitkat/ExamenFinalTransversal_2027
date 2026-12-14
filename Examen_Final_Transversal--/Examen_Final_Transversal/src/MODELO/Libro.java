package MODELO;

public class Libro {
    private String codigo ; //Codigo es FK de Categoría
    private String titulo ;
    private String autor;
    private int anio ;
    private int paginas ;
    private int stock ;
    private int precio ;
    private String fkCategoria;
    

    public Libro() {
    }

    public Libro(String codigo, String titulo, String autor , int anio, int paginas, int stock, int precio,String fkCategoria) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.paginas = paginas;
        this.stock = stock;
        this.precio = precio;
        this.fkCategoria = fkCategoria;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }
    
    public String getAutor() {
        return autor;
    }
    
    public void setAutor(String autor) {
     this.autor = autor;
    }
    
    public String getFkCategoria() {
        return fkCategoria;
    }

    public void setFkCategoria(String fkCategoria) {
        this.fkCategoria = fkCategoria;
    }


    @Override
    public String toString() {
        return "Libro{" + "codigo=" + codigo + ", titulo=" + titulo + ", autor=" + autor +", anio=" + anio + ", paginas=" + paginas + ", stock=" + stock + ", precio=" + precio + ", fkCategoria=" + fkCategoria +'}';
    }
    
}
