package com.emailsender.Java_email.serviceImpl;



import com.emailsender.Java_email.service.EmailService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EmailServiceImpl implements EmailService {



    private static final Logger logger = LoggerFactory.getLogger(EmailServiceImpl.class);



    @Autowired
    private JavaMailSender mailSender;


    @Value("${app.frontend.url:http://localhost:4200}")
    private String frontendUrl;


    @Value("${spring.mail.username}")
    private String fromEmail;


    @Override
    public void sendVerificationEmail(String toEmail, String token) {




            SimpleMailMessage message = new SimpleMailMessage();

            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Netflix Clone = Verify Your Email");

            String verificationLink = frontendUrl + "/verify-email?token=" + token;

           String emailBody = "Welcome to Netflix Clone \n\n"
             + "Thank you for registering. Please verify your email address by clicking the link below:\n\n"
             +verificationLink
             + "\n\n"
             + "This lonk will expire in 24 hours \n\n"
             + "Best regards \n"
             + " netflix clone team";

            message.setText(emailBody);
            mailSender.send(message);
            logger.info("Verification email is sent to {}", toEmail);




    }

    @Override
    public void sendPasswordResetEmail(String toEmail, String token) {
        try{
            SimpleMailMessage message=new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Netflix clone-password reset");

            String resetLink = frontendUrl + "/reset-password?Token="+token;

            String emailBody =
              "Hi, \n\n"
              + "We received a request to reset you7r password. Click the link below to reset it \n\n"
              +resetLink
              + "\n\n"
              + "thjis ;ink will expire in 1 hour \n\n"
              + "Best regards, \n"
              + "Netflix clone team";

      message.setText(emailBody);
            mailSender.send(message);
            logger.info("password reset email  sent to  {}", toEmail);
        } catch (Exception ex) {
            logger.error("Failed to sent password reset email  to {}: {}", toEmail, ex.getMessage(),ex);
            throw new RuntimeException("failed to send password reset email");
        }
    }


}
