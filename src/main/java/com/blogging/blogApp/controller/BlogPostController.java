package com.blogging.blogApp.controller;

import com.blogging.blogApp.model.BlogPost;
import com.blogging.blogApp.repository.BlogPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blog")
public class BlogPostController {

    @Autowired
    private BlogPostRepository repository;

    @PostMapping
    public BlogPost createPost(@RequestBody BlogPost post) {
        return repository.save(post);
    }

    @GetMapping
    public List<BlogPost> getAllPosts() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public BlogPost getPostById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public BlogPost updatePost(@PathVariable Long id, @RequestBody BlogPost updatedPost) {
        return repository.findById(id).map(post -> {
            post.setTitle(updatedPost.getTitle());
            post.setContent(updatedPost.getContent());
            post.setAuthor(updatedPost.getAuthor());
            return repository.save(post);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deletePost(@PathVariable Long id) {
        repository.deleteById(id);
        return "Blog post deleted";
    }
}

