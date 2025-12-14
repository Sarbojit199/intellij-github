package com.emailsender.Java_email.dao;




import com.emailsender.Java_email.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Integer> {


    Optional<User> findByEmail(String email);

    Optional<User> findById(Long id);


    boolean existsByEmail(String email);


    Optional<User> findByVerificationToken(String verificationToken);

    Optional<User>  findByPasswordResetToken(String passwordResetToken);

}
