package hiber;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;


public class Main {

    public static void main(String[] args) {
        SessionFactory sf = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

          Session session =   sf.openSession();

          Transaction tx = session.beginTransaction();
          String hql = "from Mentor where id =1 ";
          Query<Mentor> query = session.createQuery(hql,  Mentor.class);
          List<Mentor> mentors = query.getResultList();

          for(Mentor mentor : mentors){
              System.out.println(mentor);
          }

          tx.commit();
          session.close();
          sf.close();
    }

}
