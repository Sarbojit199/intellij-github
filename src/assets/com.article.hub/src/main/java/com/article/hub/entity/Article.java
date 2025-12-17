package com.article.hub.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


//article art = new article(a,b,c)
@NamedQuery(name = "Article.getAllArticle", query ="select new com.article.hub.entity.Article(id,title,content,status,publication_date,category.id, category.name) from article where (:status is null  or status=:status)")


@NamedQuery(name= "Article.updateArticle", query= "update article a SET a.title=:title , a.content=:content, a.publication_date=:publication_date, a.status=:status where a.id=:id")

@NamedQuery(name = "Article.deleteArticle", query=" delete from article where id=:id")

@Entity(name = "article")
@Table(name= "article")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Article implements Serializable {

  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy= GenerationType.IDENTITY)
  private Integer id;

  private String title;

  @Lob
  private String content;  //larger text with different format


  @ManyToOne
  @JoinColumn(name= "category_id")
  private Category category;

  private Date publication_date;

  private String status;



  @Transient
  private Integer categoryId;  // particular variable /column will excluded from the table

  @Transient
  private String categoryName;


  public Article(Integer id, String title, String content, String status, Date publication_date,  Integer categoryId, String categoryName) {
    this.id = id;
    this.title = title;
    this.content = content;

    this.publication_date = publication_date;
    this.status = status;
    this.categoryId = categoryId;
    this.categoryName = categoryName;
  }


  public String checkForNullValues(){
    if(title== null){
      return "Title";
    }
    if(content== null){
      return "Content";
    }
    if(status == null){
      return "Status";
    }
    return null;
  }

}
