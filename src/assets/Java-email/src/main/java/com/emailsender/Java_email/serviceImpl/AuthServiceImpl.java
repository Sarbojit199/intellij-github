package com.emailsender.Java_email.serviceImpl;



import com.emailsender.Java_email.dao.UserRepository;
import com.emailsender.Java_email.dto.request.UserRequest;
import com.emailsender.Java_email.dto.response.EmailValidationResponse;
import com.emailsender.Java_email.dto.response.LoginResponse;
import com.emailsender.Java_email.dto.response.MessageResponse;
import com.emailsender.Java_email.entity.User;
import com.emailsender.Java_email.enums.Role;
import com.emailsender.Java_email.exception.*;
import com.emailsender.Java_email.security.JwtUtil;
import com.emailsender.Java_email.service.AuthService;
import com.emailsender.Java_email.service.EmailService;
import com.emailsender.Java_email.util.ServiceUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

import static io.jsonwebtoken.security.Keys.password;


@Slf4j
@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;


    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
   private ServiceUtils serviceUtils;

   @Override
    public String signup(UserRequest userRequest) {
     log.info(" We are inside signup a {}", userRequest);
        if(userRepository.existsByEmail(userRequest.getEmail())){
            throw new EmailAlreadyExistsException("Email already exists");

        }

      User user = new User();
        user.setEmail(userRequest.getEmail());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        user.setFullName(userRequest.getFullName());
        user.setRole(Role.USER);
        user.setActive(true);
        user.setEmailVerified(false);
      String verificationToken = UUID.randomUUID().toString();
        user.setVerificationToken(verificationToken);
        user.setVerificationTokenExpiry(Instant.now().plusSeconds(86400));
        userRepository.save(user);
        emailService.sendVerificationEmail(userRequest.getEmail(), verificationToken);

        return   "Email sent successfully!";


    }

    @Override
    public LoginResponse login(String email, String password) {
     User user=userRepository
       .findByEmail(email)
       .filter( u -> passwordEncoder.matches(password, u.getPassword()))
       .orElseThrow(()-> new BadCredentialException("invalid email or password"));

        if(!user.isActive()){
          throw new AccountDeactivatedException("The account has been deactivated.Please contact support for assistance");
        }

        if(!user.isEmailVerified()){
          throw new EmailNotVerifiedException("please verify your email address before loggin in. Check you inbox for the verification link");
        }
        final String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        return new LoginResponse(token, user.getEmail(), user.getFullName(), user.getRole().name());
    }

  @Override
  public EmailValidationResponse validateEmail(String email) {
    boolean exists = userRepository.existsByEmail(email);
    return new EmailValidationResponse(exists, !exists);
  }

  @Override
  public MessageResponse verifyEmail(String token) {
    User user = userRepository
      .findByVerificationToken(token)
      .orElseThrow(() -> new InvalidTokenException("Invalid or expired verification token. "));

    if (user.getVerificationTokenExpiry() == null ||
    user.getVerificationTokenExpiry().isBefore(Instant.now())){
      throw new InvalidTokenException("verification link expired. Please request new one");

   }

    user.setEmailVerified(true);
    user.setVerificationToken(null);
    user.setVerificationTokenExpiry(null);
    userRepository.save(user);
    return new MessageResponse("EmailVerified successfully, you cn now login");
  }

  @Override
  public MessageResponse resendVerification(String email) {
    User user= serviceUtils.getUserByEmailOrThrow(email);

    String  verificationToken = UUID.randomUUID().toString();
    user.setVerificationToken(verificationToken);
    user.setVerificationTokenExpiry(Instant.now().plusSeconds(86400));
    userRepository.save(user);
    emailService.sendVerificationEmail(email, verificationToken);

    return new MessageResponse("verification email resent successfullly! Please check your inbox");


  }

  @Override
  public MessageResponse forgotPassword(String email) {
    User user= serviceUtils.getUserByEmailOrThrow(email);
    String resetToken = UUID.randomUUID().toString();
    user.setPasswordResetToken(resetToken);
    user.setPasswordResetTokenExpiry(Instant.now().plusSeconds(3600));
    userRepository.save(user);
    emailService.sendPasswordResetEmail(email, resetToken);
    return new MessageResponse("Password reset email sent successfully! Please check your inbox");

  }

  @Override
  public MessageResponse resetPassword(String token, String newPassword) {

     User user = userRepository.findByPasswordResetToken(token)
       .orElseThrow(()  -> new InvalidTokenException("Invalid or expired reset token"));

     if(user.getPasswordResetTokenExpiry() == null  ||  user.getPasswordResetTokenExpiry().isBefore(Instant.now())) {
       throw new InvalidTokenException("Reset token expired");


     }
     user.setPassword(passwordEncoder.encode(newPassword));
     user.setPasswordResetToken(null);
     user.setPasswordResetTokenExpiry(null);
     userRepository.save(user);

     return new MessageResponse("Password reset successfully. You can now log in with your new password");

  }

  @Override
  public MessageResponse changePassword(String email, String currentPassword, String newPassword) {
        User user= serviceUtils.getUserByEmailOrThrow(email);

        if(!passwordEncoder.matches(currentPassword, user.getPassword())){
          throw new InvalidCredentialsException("current password s incorrect");


        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        return new MessageResponse("Password changed successfully");
  }
}
