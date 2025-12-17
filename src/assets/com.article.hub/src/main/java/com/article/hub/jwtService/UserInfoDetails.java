package com.article.hub.jwtService;

import com.article.hub.entity.UserInfo;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;



public class UserInfoDetails implements UserDetails {

  private String name;
  private String password;
  private String status;
  private List<GrantedAuthority> authorities;

  public UserInfoDetails(UserInfo userInfo){
    name = userInfo.getEmail();
    password=userInfo.getPassword();
   status= userInfo.getStatus();
  }


  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return authorities;
  }

  @Override
  public String getPassword() {
    return password;
  }

  @Override
  public String getUsername() {
    return name;
  }



  @Override
  public boolean isAccountNonExpired() {
    return UserDetails.super.isAccountNonExpired();
  }

  @Override
  public boolean isAccountNonLocked() {
    return UserDetails.super.isAccountNonLocked();
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return UserDetails.super.isCredentialsNonExpired();
  }

  @Override
  public boolean isEnabled() {
    return UserDetails.super.isEnabled();
  }


/*@Override
  public boolean isEnabled() {
    return status; // or status.equalsIgnoreCase("true")
  } */

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }
}
