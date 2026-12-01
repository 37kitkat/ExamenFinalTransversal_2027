package MODELO;

public class Libro {
    private String codigo ; //Codigo es FK de Categoría
    private String titulo ;
    private int anio ;
    private int paginas ;
    private int stock ;
    private int precio ;

    public Libro() {
    }

    public Libro(String codigo, String titulo, int anio, int paginas, int stock, int precio) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.anio = anio;
        this.paginas = paginas;
        this.stock = stock;
        this.precio = precio;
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

    @Override
    public String toString() {
        return "Libro{" + "codigo=" + codigo + ", titulo=" + titulo + ", anio=" + anio + ", paginas=" + paginas + ", stock=" + stock + ", precio=" + precio + '}';
    }
    
}
