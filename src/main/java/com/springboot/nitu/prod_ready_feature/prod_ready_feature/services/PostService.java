package com.springboot.nitu.prod_ready_feature.prod_ready_feature.services;

import com.springboot.nitu.prod_ready_feature.prod_ready_feature.dto.PostDto;

import java.util.List;

public interface PostService {
    List<PostDto> getAllPosts();
    PostDto createNewPost(PostDto inputPost);

    PostDto getPostById(Long postId);

    PostDto updatePost(PostDto postDto, Long postId);
}
