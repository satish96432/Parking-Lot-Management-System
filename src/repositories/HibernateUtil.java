package repositories;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.function.Function;

public final class HibernateUtil {
    private static final SessionFactory FACTORY = new Configuration().configure().buildSessionFactory();
    private HibernateUtil() {}
    public static <T> T inTransaction(Function<Session,T> work) {
        try (Session session = FACTORY.openSession()) {
            var tx = session.beginTransaction();
            try { T result = work.apply(session); tx.commit(); return result; }
            catch (RuntimeException ex) { if (tx.isActive()) tx.rollback(); throw ex; }
        }
    }
    public static void shutdown() { FACTORY.close(); }
}
