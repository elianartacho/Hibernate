import org.hibernate.QueryException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.util.List;

public class PruebaHibernate {
    public static void main(String[] args) {
        // Obtiene la SessionFactory
        SessionFactory sessionFactory =HibernateUtil.getSessionFactory();
        // Abre una sesión con la
        Session session = sessionFactory.openSession();
        System.out.println("Conexión establecida correctamente.");
        Producto producto= session.get(Producto.class,1);
        // // Cierra la sesión
        session.close();
        // // Libera la SessionFactory
        sessionFactory.close();
    }
}
