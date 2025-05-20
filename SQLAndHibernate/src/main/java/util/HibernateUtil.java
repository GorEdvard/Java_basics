package util;

import model.*;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
  private static final SessionFactory sessionFactory = buildSessionFactory();

  private static SessionFactory buildSessionFactory() {
    try {
      Configuration configuration = new Configuration().configure();


      configuration.addAnnotatedClass(Student.class);
      configuration.addAnnotatedClass(Teacher.class);
      configuration.addAnnotatedClass(Course.class);
      configuration.addAnnotatedClass(Subscription.class);
      configuration.addAnnotatedClass(PurchaseList.class);
      configuration.addAnnotatedClass(LinkedPurchaseList.class);
      configuration.addAnnotatedClass(LinkedPurchaseKey.class);

      return configuration.buildSessionFactory();
    } catch (Exception e) {
      throw new ExceptionInInitializerError("Initial SessionFactory failed: " + e);
    }
  }

  public static SessionFactory getSessionFactory() {
    return sessionFactory;
  }
}
