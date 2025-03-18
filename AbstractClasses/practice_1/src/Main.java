import java.util.List;
import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    Company company = new Company();

    List<Employee> employees = new ArrayList<>();
    for (int i = 0; i < 180; i++) employees.add(new Operator(50000));
    for (int i = 0; i < 80; i++) employees.add(new Manager(70000));
    for (int i = 0; i < 10; i++) employees.add(new TopManager(150000, company));

    company.hireAll(employees);

    System.out.println("Топ-15 зарплат:");
    company.getTopSalaryStaff(15).forEach(e -> System.out.println((int) e.getMonthSalary() + " руб."));

    System.out.println("\nСамые низкие 30 зарплат:");
    company.getLowestSalaryStaff(30).forEach(e -> System.out.println((int) e.getMonthSalary() + " руб."));

    List<Employee> firedEmployees = new ArrayList<>(company.getTopSalaryStaff(company.getEmployees().size() / 2));


    System.out.println("\nПосле увольнения 50% сотрудников:");
    System.out.println("Топ-15 зарплат:");
    company.getTopSalaryStaff(15).forEach(e -> System.out.println((int) e.getMonthSalary() + " руб."));

    System.out.println("\nСамые низкие 30 зарплат:");
    company.getLowestSalaryStaff(30).forEach(e -> System.out.println((int) e.getMonthSalary() + " руб."));
  }
}