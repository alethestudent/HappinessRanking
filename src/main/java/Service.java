import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;


public class Service {

    public static void saveAll(List<Country> entities)
    {
        Session session = SessionFactoryUtil.getSessionFactory().openSession();
        Transaction ts = session.beginTransaction();
        for(Country Country: entities)
        {
            session.persist(Country);
        }
        ts.commit();
        session.close();
    }

    public static List<Country> findAll()
    {
        Session session = SessionFactoryUtil.getSessionFactory().openSession();
        return session.createQuery("from Country", Country.class).getResultList();
    }

    public Country findById(Long id)
    {
        return SessionFactoryUtil.getSessionFactory().openSession().find(Country.class, id);
    }

    public void deleteById(Long id)
    {
        Session session = SessionFactoryUtil.getSessionFactory().openSession();
        Transaction ts = session.beginTransaction();
        Country Country = findById(id);
        session.remove(Country);
        ts.commit();
        session.close();
    }

    public void deleteAll()
    {
        Session session = SessionFactoryUtil.getSessionFactory().openSession();
        Transaction ts = session.beginTransaction();
        session.createNativeMutationQuery("TRUNCATE TABLE country_happiness").executeUpdate();
        ts.commit();
        session.close();
    }
}
