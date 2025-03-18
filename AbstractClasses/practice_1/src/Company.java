import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;

public class Company {
  private List<Employee> employees = new ArrayList<>();
  private double income;

  public void hire(Employee employee) {
    employees.add(employee);
    if (employee instanceof Manager) {
      income += ((Manager) employee).getCompanyEarnings();
    }
  }

  public void hireAll(Collection<Employee> employeesList) {
    for (Employee employee : employeesList) {
      hire(employee);
    }
  }

  public void fire(Employee employee) {
    employees.remove(employee);
  }

  public double getIncome() {
    return income;
  }

  public List<Employee> getTopSalaryStaff(int count) {
    return getSortedSalaryList(count, Comparator.comparingDouble(Employee::getMonthSalary).reversed());
  }

  public List<Employee> getLowestSalaryStaff(int count) {
    return getSortedSalaryList(count, Comparator.comparingDouble(Employee::getMonthSalary));
  }

  private List<Employee> getSortedSalaryList(int count, Comparator<Employee> comparator) {
    if (count <= 0 || count > employees.size()) {
      count = employees.size();
    }
    return employees.stream()
        .sorted(comparator)
        .limit(count)
        .toList();
  }
  public List<Employee> getEmployees() {
    return new ArrayList<>(employees);
  }
}