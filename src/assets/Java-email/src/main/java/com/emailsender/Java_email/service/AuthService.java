package com.emailsender.Java_email.service;


import com.emailsender.Java_email.dto.request.UserRequest;
import com.emailsender.Java_email.dto.response.EmailValidationResponse;
import com.emailsender.Java_email.dto.response.LoginResponse;
import com.emailsender.Java_email.dto.response.MessageResponse;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.jspecify.annotations.Nullable;


public interface AuthService {

  String signup(UserRequest userRequest);

  LoginResponse login(String email, String password);

   EmailValidationResponse validateEmail(String email);

   MessageResponse verifyEmail(String token);

   MessageResponse resendVerification(  String email);

   MessageResponse forgotPassword( String email);

   MessageResponse resetPassword(String token, String newPassword);

    MessageResponse changePassword(String email,  String currentPassword,  String newPassword);
}
