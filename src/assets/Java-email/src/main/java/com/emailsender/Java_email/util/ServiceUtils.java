package com.emailsender.Java_email.util;


import com.emailsender.Java_email.dao.UserRepository;
import com.emailsender.Java_email.dao.VideoRepository;
import com.emailsender.Java_email.entity.User;
import com.emailsender.Java_email.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class ServiceUtils {


    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VideoRepository videoRepository;

    public User getUserByEmailOrThrow(String email){
        return userRepository.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("user not found" +email));
    }

    public User getUserByIdOrThrow(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("user id not found" + id));
    }


    }
