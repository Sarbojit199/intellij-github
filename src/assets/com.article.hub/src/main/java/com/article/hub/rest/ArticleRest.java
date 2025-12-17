package com.article.hub.rest;


import com.article.hub.entity.Article;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping(path = "/article")
public interface ArticleRest {

  @PostMapping(path= "/addNewArticle")
  ResponseEntity<?> addNewArticle(@RequestBody Article article);
}
