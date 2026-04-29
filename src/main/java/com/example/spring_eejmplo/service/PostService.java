package com.example.spring_eejmplo.service;

import com.example.spring_eejmplo.model.Post;
import com.example.spring_eejmplo.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.List;

@Service
public class PostService {
    @Autowired
    private PostRepository repository;

    public List<Post> listar() {
        return repository.findAll();
    }
}