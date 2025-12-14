package com.emailsender.Java_email.serviceImpl;

import com.emailsender.Java_email.dao.UserRepository;
import com.emailsender.Java_email.dto.request.UserRequest;
import com.emailsender.Java_email.dto.response.MessageResponse;
import com.emailsender.Java_email.entity.User;
import com.emailsender.Java_email.enums.Role;
import com.emailsender.Java_email.exception.EmailAlreadyExistsException;
import com.emailsender.Java_email.exception.InvalidRoleException;
import com.emailsender.Java_email.service.EmailService;
import com.emailsender.Java_email.service.UserService;
import com.emailsender.Java_email.util.ServiceUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Arrays;
import java.util.UUID;


@Service
public class UserServiceImpl implements UserService {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @Autowired
  private ServiceUtils serviceUtils;

  @Autowired
  private EmailService emailService;

  @Override
  public MessageResponse createUser(UserRequest userRequest) {
    if(userRepository.findByEmail(userRequest.getEmail()).isPresent()){
      throw new EmailAlreadyExistsException(("Email Already Exists"));
    }

    validateRole(userRequest.getRole());

    User user = new User();

    user.setEmail(userRequest.getEmail());
    user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
    user.setFullName(userRequest.getFullName());
    user.setRole(Role.valueOf(userRequest.getRole().toUpperCase()));
    user.setActive(true);
    String  verificationToken = UUID.randomUUID().toString();
    user.setVerificationToken(verificationToken);
    user.setVerificationTokenExpiry(Instant.now().plusSeconds(86400));
    userRepository.save(user);

    emailService.sendVerificationEmail(userRequest.getEmail(), verificationToken);
    return new MessageResponse(("User created successfully"));
  }

  private void validateRole(String role) {
    if(Arrays.stream(Role.values()).noneMatch( r -> r.name().equalsIgnoreCase(role))) {
    throw new InvalidRoleException("Invalid role" +role);


    }
    }

  }



