package com.article.hub.serviceImpl;

import com.article.hub.dao.ArticleRepository;
import com.article.hub.entity.Article;
import com.article.hub.entity.Category;
import com.article.hub.service.ArticleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Objects;


@Service
public class ArticleServiceImpl implements ArticleService {


  Logger log= LoggerFactory.getLogger(ArticleServiceImpl.class);

  @Autowired
  ArticleRepository articleRepository;

  @Override
  public ResponseEntity<?> addNewArticle(Article article) {
    try{
      if(!Objects.isNull(article)){
        String errorKeyValue =   article.checkForNullValues();
        if(Objects.isNull(errorKeyValue)){
          article.setPublication_date(new Date());
          article.setCategory(new Category(article.getCategoryId()));
          articleRepository.save(article);
          return new ResponseEntity<>("{\"message\":\"Article saved successfully\"}", HttpStatus.BAD_REQUEST);

        }else{
          return new ResponseEntity<>("{\"message\":\"Invalid value for ("+errorKeyValue+" )\"}", HttpStatus.BAD_REQUEST);
        }
      }
      return new ResponseEntity<>("{\"message\":\"Invalid data\"}", HttpStatus.BAD_REQUEST);
    } catch (Exception ex) {
      log.error(" Exception in add new article: {}", ex.getMessage());
    }
    return new ResponseEntity<>("{\"message\":\"Something went wrong\"}", HttpStatus.INTERNAL_SERVER_ERROR);
  }
}
