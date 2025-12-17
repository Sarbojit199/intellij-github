package com.article.hub.entity;


import lombok.AllArgsConstructor;
import lombok.Data;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;


import java.io.Serial;
import java.io.Serializable;

@NamedQuery(name = "UserInfo.getAllAppuser", query ="select new com.article.hub.entity.UserInfo(id,name,email,status) from appuser where isDeletable='true' and email not in (:email)")



@NamedQuery(name= "UserInfo.updateUserStatus",  query= "update appuser set status=:status where id=:id and isDeletable='true'")


@Entity(name= "appuser")
@Table(name= "appuser")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserInfo  implements Serializable {

  @Serial
  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private int id;
  private String name;
  private String email;
  private String password;
  private String isDeletable;
  private String status;

  public UserInfo(int id, String name, String email,  String status) {
    this.id = id;
    this.name = name;
    this.email = email;

    this.status = status;
  }
}
