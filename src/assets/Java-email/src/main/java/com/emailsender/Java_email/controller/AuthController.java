package com.emailsender.Java_email.controller;


import com.emailsender.Java_email.dto.request.*;
import com.emailsender.Java_email.dto.response.EmailValidationResponse;
import com.emailsender.Java_email.dto.response.LoginResponse;
import com.emailsender.Java_email.dto.response.MessageResponse;
import com.emailsender.Java_email.service.AuthService;
import com.emailsender.Java_email.service.EmailService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {


    @Autowired
    private AuthService authService;

    @Autowired
    private EmailService emailService;

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);




  @PostMapping("/send")
  public String signup(@RequestBody UserRequest userRequest) {
   return authService.signup(userRequest);

  }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest){
        LoginResponse response=authService.login(loginRequest.getEmail(), loginRequest.getPassword());


        return ResponseEntity.ok(response);

    }

    @GetMapping("/validate-email")
  public  ResponseEntity<EmailValidationResponse> validateEmail(@RequestParam String email){
    return ResponseEntity.ok(authService.validateEmail(email));
    }

    @GetMapping("/verify-email")
  public ResponseEntity<MessageResponse> verifyEmail(@RequestParam String token){
    return ResponseEntity.ok(authService.verifyEmail(token));
    }
    @PostMapping("/resend-verification")
    public ResponseEntity<MessageResponse> resendVerification(@Valid @RequestBody EmailRequest emailRequest ){
    return  ResponseEntity.ok(authService.resendVerification(emailRequest.getEmail()));
    }



    @PostMapping("/forgot-password")
    public ResponseEntity<MessageResponse>  forgotPassword(@Valid @RequestBody EmailRequest emailRequest){
    return ResponseEntity.ok(authService.forgotPassword(emailRequest.getEmail()));
    }

  @PostMapping("/reset-password")
  public ResponseEntity<MessageResponse>  resetPassword(@Valid @RequestBody ResetPasswordRequest resetPasswordRequest){
    return ResponseEntity.ok(authService.resetPassword(resetPasswordRequest.getToken(), resetPasswordRequest.getNewPassword()));
  }



  @PostMapping("/authenticate")
  public String authenticate(Authentication authentication) {
    System.out.println(authentication);
    return "authenticated";
  }

  @PostMapping("/change-password")
  public ResponseEntity<?> changePassword(Authentication authentication, @Valid @RequestBody ChangePasswordRequest changePasswordRequest){
      System.out.println(authentication);


    String email = authentication.getName();

    return ResponseEntity.ok(authService.changePassword(email, changePasswordRequest.getCurrentPassword(), changePasswordRequest.getNewPassword()));

  }

}
