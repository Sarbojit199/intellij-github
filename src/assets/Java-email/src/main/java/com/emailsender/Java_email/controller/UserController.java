package com.emailsender.Java_email.controller;


import com.emailsender.Java_email.dto.request.UserRequest;
import com.emailsender.Java_email.dto.response.MessageResponse;
import com.emailsender.Java_email.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@PreAuthorize("hasRole('ADMIN')")
public class UserController {

  @Autowired
  private UserService userService;


  @PostMapping
  public ResponseEntity<MessageResponse>  createUser(@RequestBody UserRequest userRequest){
    return  ResponseEntity.ok(userService.createUser(userRequest));
  }


}
