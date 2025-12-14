package com.emailsender.Java_email.service;

import com.emailsender.Java_email.dto.request.UserRequest;
import com.emailsender.Java_email.dto.response.MessageResponse;


public interface UserService {
  MessageResponse createUser(UserRequest userRequest);

}
