package com.springboot.nitu.prod_ready_feature.prod_ready_feature.controller;

import com.springboot.nitu.prod_ready_feature.prod_ready_feature.dto.PostDto;
import com.springboot.nitu.prod_ready_feature.prod_ready_feature.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping
    public List<PostDto> getAllPosts() {
        return postService.getAllPosts();
    }

    @GetMapping("/{postId}")
    public  PostDto getPostById(@PathVariable Long postId){
        return postService.getPostById(postId);
    }
    @PostMapping
    public PostDto createNewPosts(@RequestBody PostDto postDto) {
        return postService.createNewPost(postDto);
    }
    @PutMapping("/{postId}")
    public PostDto updatePost(
            @RequestBody PostDto postDto,
            @PathVariable Long postId) {

        return postService.updatePost(postDto, postId);
    }
}