
package com.example.newsapp.controller;

import com.example.newsapp.model.*;
import com.example.newsapp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/news")
public class NewsController {

  @Autowired
  private NewsRepository newsRepository;

  @Autowired
  private CategoryRepository categoryRepository;

  @GetMapping
  public List<Map<String, Object>> getAllNews() {
    List<News> newsList = newsRepository.findAll();
    List<Map<String, Object>> response = new ArrayList<>();
    for (News news : newsList) {
      response.add(mapNews(news));
    }
    return response;
  }

  @GetMapping("/{id}")
  public ResponseEntity<?> getNewsById(@PathVariable Long id) {
    return newsRepository.findById(id)
        .map(news -> ResponseEntity.ok(mapNews(news)))
        .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(Map.of("message", "Новость с id " + id + " не найдена.")));
  }

  @PostMapping
  public ResponseEntity<?> createNews(@RequestBody Map<String, String> payload) {
    String title = payload.get("title");
    String text = payload.get("text");
    String categoryTitle = payload.get("category");

    Optional<Category> category = categoryRepository.findAll().stream()
        .filter(cat -> cat.getTitle().equalsIgnoreCase(categoryTitle))
        .findFirst();

    if (category.isEmpty()) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND)
          .body(Map.of("message", "Категория с названием '" + categoryTitle + "' не найдена."));
    }

    News news = new News();
    news.setTitle(title);
    news.setText(text);
    news.setDate(LocalDateTime.now());
    news.setCategory(category.get());

    return ResponseEntity.status(HttpStatus.CREATED).body(mapNews(newsRepository.save(news)));
  }

  @PutMapping
  public ResponseEntity<?> updateNews(@RequestBody Map<String, String> payload) {
    Long id = Long.parseLong(payload.get("id"));
    Optional<News> optionalNews = newsRepository.findById(id);
    if (optionalNews.isEmpty()) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Новость с id " + id + " не найдена."));
    }
    News news = optionalNews.get();
    news.setTitle(payload.get("title"));
    news.setText(payload.get("text"));
    news.setDate(LocalDateTime.now());

    Optional<Category> category = categoryRepository.findAll().stream()
        .filter(cat -> cat.getTitle().equalsIgnoreCase(payload.get("category")))
        .findFirst();
    category.ifPresent(news::setCategory);

    return ResponseEntity.ok(mapNews(newsRepository.save(news)));
  }

  @GetMapping("/category/{id}")
  public List<Map<String, Object>> getNewsByCategory(@PathVariable Long id) {
    List<News> newsList = newsRepository.findByCategoryId(id);
    List<Map<String, Object>> response = new ArrayList<>();
    for (News news : newsList) {
      response.add(mapNews(news));
    }
    return response;
  }

  private Map<String, Object> mapNews(News news) {
    return Map.of(
        "id", news.getId(),
        "title", news.getTitle(),
        "text", news.getText(),
        "date", news.getDate(),
        "category", news.getCategory().getTitle()
    );
  }
}
