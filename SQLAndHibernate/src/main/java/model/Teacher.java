package model;

import jakarta.persistence.*;
import java.util.Date;
import java.io.Serializable;
import java.util.Objects;



@Entity
@Table(name = "Teachers")
public class Teacher {
  @Id
  private int id;

  private String name;
  private int salary;
  private int age;


  public int getId() { return id; }
  public void setId(int id) { this.id = id; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public int getSalary() { return salary; }
  public void setSalary(int salary) { this.salary = salary; }

  public int getAge() { return age; }
  public void setAge(int age) { this.age = age; }
}