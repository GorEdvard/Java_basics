package util;

import model.*;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;

import java.util.List;

public class LinkedPurchaseListFiller {
  public static void main(String[] args) {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
      Transaction tx = session.beginTransaction();

      List<PurchaseList> purchases = session.createQuery("FROM PurchaseList", PurchaseList.class).list();

      for (PurchaseList purchase : purchases) {
        Integer studentId = session.createQuery("SELECT s.id FROM Student s WHERE s.name = :name", Integer.class)
            .setParameter("name", purchase.getStudentName())
            .uniqueResult();

        Integer courseId = session.createQuery("SELECT c.id FROM Course c WHERE c.name = :name", Integer.class)
            .setParameter("name", purchase.getCourseName())
            .uniqueResult();

        if (studentId == null || courseId == null) {
          System.out.println("Пропуск: " + purchase.getStudentName() + " / " + purchase.getCourseName());
          continue;
        }

        LinkedPurchaseKey key = new LinkedPurchaseKey();
        key.setStudentId(studentId);
        key.setCourseId(courseId);

        LinkedPurchaseList entry = new LinkedPurchaseList();
        entry.setId(key);

        session.persist(entry); // важно
      }

      tx.commit(); // важно
    }
  }
}
