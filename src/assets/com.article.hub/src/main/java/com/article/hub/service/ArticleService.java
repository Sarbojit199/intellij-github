package com.article.hub.service;

import com.article.hub.entity.Article;
import org.springframework.http.ResponseEntity;

public interface ArticleService {
  ResponseEntity<?> addNewArticle(Article article);
}
