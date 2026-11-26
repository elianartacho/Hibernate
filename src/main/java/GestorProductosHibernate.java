import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Scanner;

public class GestorProductosHibernate {

        public void  insertarProducto(Session session,Scanner sc){
            Transaction tx = session.beginTransaction();
            try{

                System.out.println("Introduce en nombre del producto");
                String nombre = sc.nextLine();
                System.out.println("Introduce precio del producto");
                double precio = Double.parseDouble(sc.nextLine());
                System.out.println("Introduce stock del producto");
                int stock = Integer.parseInt(sc.nextLine());
                System.out.println("Introduce el id_categoria del producto");
                int id_categoria = Integer.parseInt(sc.nextLine());

                Producto producto = new Producto(nombre,precio,stock,id_categoria);
                session.persist(producto);
                tx.commit();
            }catch(Exception e){
                tx.rollback();
                System.out.println("Cambios no persistidos");
            }
        }


        public void  buscarPorId(Session session,Scanner sc){
            Transaction tx = session.beginTransaction();

            System.out.println("Introduce el id del producto");
            int id= Integer.parseInt(sc.nextLine());
            Producto producto = session.get(Producto.class, id);
            if (producto != null) {
                System.out.println(producto);
            } else {
                System.out.println("Producto no encontrado.");
            }
        }


       public void  modificarProducto(Session session,Scanner sc){
           Transaction tx = session.beginTransaction();
           try {

               System.out.println("Introduce el id del producto");
               int id = Integer.parseInt(sc.nextLine());
               Producto producto = session.get(Producto.class, id);
               System.out.println("Introduce precio del producto");
               double precio = Double.parseDouble(sc.nextLine());
               producto.setPrecio(precio);
               System.out.println("Introduce stock del producto");
               int stock = Integer.parseInt(sc.nextLine());
               producto.setStock(stock);
               System.out.println(producto);
               tx.commit();
           } catch (Exception e) {
               tx.rollback();
               System.out.println("Cambios no persistidos");
           }

       }



    public void borrarProducto(Session session,Scanner sc) {
        Transaction tx = session.beginTransaction();
        try {

            System.out.println("Introduce el id del producto");
            int id = Integer.parseInt(sc.nextLine());
            Producto producto = session.get(Producto.class, id);
            session.remove(producto);
            tx.commit();

        } catch (Exception e) {
            tx.rollback();
        }
    }
}
