package example.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class PurchaseListKey implements Serializable {

  private String studentName;
  private String courseName;
  private Date subscriptionDate;

  public PurchaseListKey() {}

  public PurchaseListKey(String studentName, String courseName, Date subscriptionDate) {
    this.studentName = studentName;
    this.courseName = courseName;
    this.subscriptionDate = subscriptionDate;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof PurchaseListKey)) return false;
    PurchaseListKey that = (PurchaseListKey) o;
    return Objects.equals(studentName, that.studentName) &&
        Objects.equals(courseName, that.courseName) &&
        Objects.equals(subscriptionDate, that.subscriptionDate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(studentName, courseName, subscriptionDate);
  }
}
