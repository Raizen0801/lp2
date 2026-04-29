package com.example.spring_eejmplo.repository;

import com.example.spring_eejmplo.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {

}