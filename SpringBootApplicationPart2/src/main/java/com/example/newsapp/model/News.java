
package com.example.newsapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class News {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String title;

  @Column(name = "content")
  private String text;

  @Column(name = "created_at")
  private LocalDateTime date;

  @ManyToOne
  @JoinColumn(name = "category_id")
  private Category category;


  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }

  public String getText() { return text; }
  public void setText(String text) { this.text = text; }

  public LocalDateTime getDate() { return date; }
  public void setDate(LocalDateTime date) { this.date = date; }

  public Category getCategory() { return category; }
  public void setCategory(Category category) { this.category = category; }
}
