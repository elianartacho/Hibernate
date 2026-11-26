import jakarta.persistence.*;

@Entity
@Table(name="productos")
public class Producto {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private double precio;
    private int  stock;

    @Column(name="id_categoria")
    private Integer id_Categoria;

    public Producto() {}

    public Producto(String nombre, double precio, int stock, Integer id_Categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.id_Categoria = id_Categoria;
    }

   public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    public Integer getId_Categoria() {
        return id_Categoria;
    }
    public void setId_Categoria(Integer id_Categoria) {
        this.id_Categoria = id_Categoria;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", id_Categoria=" + id_Categoria +
                '}';
    }
}
