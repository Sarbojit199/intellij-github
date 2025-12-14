package com.emailsender.Java_email.dao;



import com.emailsender.Java_email.entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoRepository extends JpaRepository<Video, Long> {
}
