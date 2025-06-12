package com.example.newsapp.service;

import com.example.newsapp.model.News;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class NewsService {

  private final Map<Long, News> newsStorage = new ConcurrentHashMap<>();
  private final AtomicLong idGenerator = new AtomicLong(1);

  public News getById(Long id) {
    return newsStorage.get(id);
  }

  public List<News> getAll() {
    return new ArrayList<>(newsStorage.values());
  }

  public News create(News news) {
    Long id = idGenerator.getAndIncrement();
    news.setId(id);
    news.setDate(Instant.now());
    newsStorage.put(id, news);
    return news;
  }

  public News update(News news) {
    if (news.getId() == null || !newsStorage.containsKey(news.getId())) {
      return null;
    }
    news.setDate(Instant.now());
    newsStorage.put(news.getId(), news);
    return news;
  }

  public boolean deleteById(Long id) {
    return newsStorage.remove(id) != null;
  }
}
