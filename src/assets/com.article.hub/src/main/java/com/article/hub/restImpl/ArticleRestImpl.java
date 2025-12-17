package com.article.hub.restImpl;


import com.article.hub.entity.Article;
import com.article.hub.rest.ArticleRest;
import com.article.hub.service.ArticleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ArticleRestImpl  implements ArticleRest {


  Logger log = LoggerFactory.getLogger(ArticleRestImpl.class);

  @Autowired
  ArticleService articleService;

  @Override
  public ResponseEntity<?> addNewArticle(Article article) {
    try{
      return  articleService.addNewArticle(article);
    } catch (Exception ex) {
     log.error("Exception in addNewArticle : {}", ex.getMessage());
    }
    return new ResponseEntity<>("{\"message\":\"Something went wrong\"}", HttpStatus.INTERNAL_SERVER_ERROR);
  }
}
