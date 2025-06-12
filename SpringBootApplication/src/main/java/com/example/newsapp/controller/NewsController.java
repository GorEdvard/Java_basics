package com.example.newsapp.controller;

import com.example.newsapp.model.News;
import com.example.newsapp.service.NewsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/news")
public class NewsController {

  private final NewsService newsService;

  public NewsController(NewsService newsService) {
    this.newsService = newsService;
  }

  @GetMapping("/{id}")
  public ResponseEntity<?> getNewsById(@PathVariable Long id) {
    News news = newsService.getById(id);
    if (news != null) {
      return ResponseEntity.ok(news);
    }
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(Map.of("message", "Новость с ID " + id + " не найдена."));
  }

  @GetMapping
  public ResponseEntity<List<News>> getAllNews() {
    return ResponseEntity.ok(newsService.getAll());
  }

  @PostMapping
  public ResponseEntity<News> createNews(@RequestBody News news) {
    News createdNews = newsService.create(news);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdNews);
  }

  @PutMapping
  public ResponseEntity<?> updateNews(@RequestBody News news) {
    News updated = newsService.update(news);
    if (updated == null) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND)
          .body(Map.of("message", "Новость с ID " + news.getId() + " не найдена."));
    }
    return ResponseEntity.ok(updated);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<?> deleteNews(@PathVariable Long id) {
    if (newsService.deleteById(id)) {
      return ResponseEntity.noContent().build();
    }
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(Map.of("message", "Новость с ID " + id + " не найдена."));
  }
}
