package model;
import jakarta.persistence.*;
import java.util.Date;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
class SubscriptionKey implements Serializable {
  @Column(name = "student_id")
  private int studentId;

  @Column(name = "course_id")
  private int courseId;

  // equals() и hashCode()
  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    SubscriptionKey that = (SubscriptionKey) o;
    return studentId == that.studentId && courseId == that.courseId;
  }

  @Override
  public int hashCode() {
    return Objects.hash(studentId, courseId);
  }


  public int getStudentId() { return studentId; }
  public void setStudentId(int studentId) { this.studentId = studentId; }
  public int getCourseId() { return courseId; }
  public void setCourseId(int courseId) { this.courseId = courseId; }
}
