package example;

import example.entity.PurchaseList;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
  public static void main(String[] args) {
    try (SessionFactory factory = new Configuration()
        .configure("hibernate.cfg.xml")
        .addAnnotatedClass(PurchaseList.class)
        .buildSessionFactory();
        Session session = factory.openSession()) {

      session.beginTransaction();

      List<PurchaseList> purchases = session.createQuery(
              "FROM PurchaseList WHERE subscriptionDate BETWEEN :startDate AND :endDate", PurchaseList.class
          )
          .setParameter("startDate", java.sql.Date.valueOf(LocalDate.of(2018, 1, 1)))
          .setParameter("endDate", java.sql.Date.valueOf(LocalDate.of(2018, 12, 31)))
          .getResultList();

      session.getTransaction().commit();

      Map<String, List<LocalDate>> courseDates = purchases.stream()
          .collect(Collectors.groupingBy(
              PurchaseList::getCourseName,
              Collectors.mapping(
                  p -> p.getSubscriptionDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate(),
                  Collectors.toList()
              )
          ));

      courseDates.forEach((course, dates) -> {
        int minMonth = dates.stream().mapToInt(LocalDate::getMonthValue).min().orElse(1);
        int maxMonth = dates.stream().mapToInt(LocalDate::getMonthValue).max().orElse(12);
        int monthRange = maxMonth - minMonth + 1;
        double average = (double) dates.size() / monthRange;

        System.out.printf("Курс: %-40s Среднее покупок в месяц: %.2f%n", course, average);
      });
    }
  }
}

