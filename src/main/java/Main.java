import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.Scanner;

public class Main {
    private  static Scanner sc = new Scanner(System.in);
    private static GestorProductosHibernate gestor = new GestorProductosHibernate();
    private static SessionFactory factory=null;
    private static Session session=null;
    public static void main(String[] args) {
        try{
            factory = HibernateUtil.getSessionFactory();
            session = factory.openSession();

            System.out.println("Elije una opcion\n" +
                    "1.Insertar productos\n" +
                    "2.Consultar productos\n" +
                    "3.Modificar productos\n" +
                    "4.Eliminar productos");
            int opcion = Integer.parseInt(sc.nextLine());
            switch (opcion){
                case 1:
                    gestor.insertarProducto(session,sc);
                    break;
                case 2:
                    gestor.buscarPorId(session,sc);
                    break;
                case 3:
                    gestor.modificarProducto(session,sc);
                    break;
                case 4:
                    gestor.borrarProducto(session,sc);
                    break;
                default:
                    System.out.println("Opcion no valida selecione una opcion correcta");
                    break;
            }
        }catch(Exception e){

        }finally {
            session.close();
            factory.close();
            sc.close();
        }


    }


}
