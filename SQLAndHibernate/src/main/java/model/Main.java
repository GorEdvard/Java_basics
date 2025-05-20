package model;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
  public static void main(String[] args) {
    Configuration configuration = new Configuration().configure();
    SessionFactory sessionFactory = configuration.buildSessionFactory();
    sessionFactory.close(); // достаточно один раз, чтобы Hibernate создал таблицы
    System.out.println("Таблицы созданы!");
  }
}