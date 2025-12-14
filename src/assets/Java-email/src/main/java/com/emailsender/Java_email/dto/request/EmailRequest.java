package com.emailsender.Java_email.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class EmailRequest {

    @NotBlank(message = "Email is required")
    @Email(message="Invalid email format") //internally verify type of the email
    private String email;


}
