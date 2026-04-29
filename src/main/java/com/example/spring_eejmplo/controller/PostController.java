package com.example.spring_eejmplo.controller;

import com.example.spring_eejmplo.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/posts")
public class PostController {

    @Autowired
    PostService postService;

    public String listar(Model model) {
        model.addAttribute("posts", postService.listar());
        return "posts";
    }

}