package com.shrouq.blogging_platform_api.service;

import com.shrouq.blogging_platform_api.dtos.RequestPostDto;
import com.shrouq.blogging_platform_api.dtos.ResponsePostDto;
import com.shrouq.blogging_platform_api.entity.Post;
import com.shrouq.blogging_platform_api.repository.PostRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@RequiredArgsConstructor
@Service
public class PostService {
    private final PostRepo postRepo;
    public ResponsePostDto createPost(RequestPostDto postDto) {
        Post post = new Post();
        post.setTitle(postDto.title());
        post.setCategory(postDto.category());
        post.setContent(postDto.content());
        post.setTags(postDto.tags());
        Post generatedPost=postRepo.save(post);

        return new ResponsePostDto(generatedPost.getId(),postDto.title(),postDto.content(),postDto.category(),postDto.tags(),generatedPost.getCreatedAt(),generatedPost.getUpdatedAt());
    }

    public ResponsePostDto updatePost(Long id, RequestPostDto postDto) {
        Post existingPost = postRepo.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found")
        );
        existingPost.setTags(postDto.tags());
        existingPost.setCategory(postDto.category());
        existingPost.setTitle(postDto.title());
        existingPost.setContent(postDto.content());
     Post generatedPost= postRepo.save(existingPost);
        return new ResponsePostDto(generatedPost.getId(),postDto.title(),postDto.content(),postDto.category(),postDto.tags(),generatedPost.getCreatedAt(),generatedPost.getUpdatedAt());

    }


    public void deletePost(Long id){
        Post post=postRepo.findById(id).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND));
        postRepo.delete(post);
    }

    public Optional<ResponsePostDto> getPost(Long id){
       Optional<Post>post= postRepo.findById(id);
              if(!post.isEmpty()){
                 ResponsePostDto response=new ResponsePostDto(post.get().getId(),post.get().getTitle(),post.get().getContent(),post.get().getCategory()
                  ,post.get().getTags(),post.get().getCreatedAt(),post.get().getUpdatedAt());
                 return Optional.of(response);
              }
              return Optional.empty();
            }

            public List<ResponsePostDto> getAll(){
        List<ResponsePostDto>list=new ArrayList<>();
        List<Post>posts=postRepo.findAll();
        for(Post post:posts){
            list.add(new ResponsePostDto(post.getId(),post.getTitle(),post.getContent(),post.getCategory(),post.getTags(),post.getCreatedAt(),post.getUpdatedAt()));
        }
        return list;
            }

            public List<ResponsePostDto>searchPost(String term){
                List<Post>posts= postRepo.searchPosts(term);
                List<ResponsePostDto>list=new ArrayList<>();
                for(Post post:posts){
                    list.add(new ResponsePostDto(post.getId(),post.getTitle(),post.getContent(),post.getCategory(),post.getTags(),post.getCreatedAt(),post.getUpdatedAt()));
                }
                return list;

            }
}