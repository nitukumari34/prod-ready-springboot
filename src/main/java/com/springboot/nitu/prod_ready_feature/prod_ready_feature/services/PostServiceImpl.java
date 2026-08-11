package com.springboot.nitu.prod_ready_feature.prod_ready_feature.services;

import com.springboot.nitu.prod_ready_feature.prod_ready_feature.dto.PostDto;
import com.springboot.nitu.prod_ready_feature.prod_ready_feature.entities.PostEntity;
import com.springboot.nitu.prod_ready_feature.prod_ready_feature.exceptions.ResourceNotFoundException;
import com.springboot.nitu.prod_ready_feature.prod_ready_feature.repositories.PostRepository;
import lombok.RequiredArgsConstructor;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements  PostService{
    
    private static final Log log = LogFactory.getLog(PostServiceImpl.class);
    
    @Autowired
    private final PostRepository postRepository;

    @Autowired
    private final ModelMapper modelMapper;
    @Override
    public List<PostDto> getAllPosts() {
        log.info("Getting all posts");
        log.debug("Fetching posts from repository");
        
        List<PostEntity> postEntities = postRepository.findAll();
        log.debug("Found " + postEntities.size() + " post entities in database");
        
        List<PostDto> posts = postEntities
                .stream()
                .map(postEntity -> {
                    log.debug("Mapping post entity with id: " + postEntity.getId());
                    return modelMapper.map(postEntity, PostDto.class);
                })
                .toList();
        
        log.info("Retrieved " + posts.size() + " posts");
        return posts;
    }
    @Override
    public PostDto createNewPost(PostDto inputPost) {
        log.info("Creating new post with title: " + inputPost.getTitle());
        log.debug("Input post details - Title: " + inputPost.getTitle() + ", Description: " + inputPost.getDescription());
        
        PostEntity postEntity = modelMapper.map(inputPost, PostEntity.class);
        log.debug("Mapped PostDto to PostEntity");
        
        PostEntity savedEntity = postRepository.save(postEntity);
        log.debug("Post entity saved to database with id: " + savedEntity.getId());
        
        PostDto savedPost = modelMapper.map(savedEntity, PostDto.class);
        log.debug("Mapped saved PostEntity back to PostDto");
        
        log.info("Post created successfully with id: " + savedPost.getId());
        return savedPost;
    }

    @Override
    public PostDto getPostById(Long postId) {
        log.info("Fetching post with id: " + postId);
        log.debug("Searching for post in repository with id: " + postId);
        
        PostEntity postEntity = postRepository.
         findById(postId).orElseThrow(() -> {
             log.error("Post not found with id: " + postId);
             log.debug("Available post count in database: " + postRepository.count());
             return new ResourceNotFoundException("Post not found with id " + postId);
         });
        
        log.debug("Post entity found - Title: " + postEntity.getTitle());
        log.info("Post found with id: " + postId);
        
        PostDto postDto = modelMapper.map(postEntity, PostDto.class);
        log.debug("Mapped PostEntity to PostDto");
        
        return postDto;
    }

    @Override
    public PostDto updatePost(PostDto postDto, Long postId) {
        log.info("Updating post with id: " + postId);
        log.debug("Update request - New Title: " + postDto.getTitle() + ", New Description: " + postDto.getDescription());
        
        PostEntity olderPost = postRepository.findById(postId).orElseThrow(() -> {
            log.error("Post not found for update with id: " + postId);
            return new ResourceNotFoundException("Post not found with id " + postId);
        });
        
        log.debug("Found existing post - Old Title: " + olderPost.getTitle());
        
        postDto.setId(postId);
        modelMapper.map(postDto, olderPost);
        log.debug("Mapped updated values to existing PostEntity");
        
        PostEntity savePostEntity = postRepository.save(olderPost);
        log.debug("Updated post saved to database");
        
        PostDto updatedPostDto = modelMapper.map(savePostEntity, PostDto.class);
        log.debug("Mapped updated PostEntity back to PostDto");
        
        log.info("Post updated successfully with id: " + postId);
        return updatedPostDto;
    }
}
