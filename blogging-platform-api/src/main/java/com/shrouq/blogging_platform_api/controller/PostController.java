package com.shrouq.blogging_platform_api.controller;

import com.shrouq.blogging_platform_api.dtos.PostDto;
import com.shrouq.blogging_platform_api.entity.Post;
import com.shrouq.blogging_platform_api.repository.PostRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {
    @Autowired
    PostRepo postRepo;
    @PostMapping
    public ResponseEntity<Post>createPost(@Valid @RequestBody PostDto p){
        Post post=new Post();
        post.setTitle(p.title());
        post.setCategory(p.category());
        post.setContent(p.content());
        post.setTags(p.tags());
        return ResponseEntity.status(HttpStatus.CREATED).body(postRepo.save(post));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Post>updatePost(@PathVariable Long id, @Valid @RequestBody PostDto post){

Post existingPost=postRepo.findById(id).orElseThrow(()->
      new ResponseStatusException(HttpStatus.NOT_FOUND,"Post not found")
        );
        existingPost.setTags(post.tags());
        existingPost.setCategory(post.category());
        existingPost.setTitle(post.title());
        existingPost.setContent(post.content());
return ResponseEntity.ok(postRepo.save(existingPost));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deletePost(@PathVariable("id")Long ID){
        Post post=postRepo.findById(ID).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND));
        postRepo.delete(post);
        return  ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Post>getPost(@PathVariable Long id){
        Post post =postRepo.findById(id).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND));
        return new ResponseEntity<>(post,HttpStatus.OK);
    }

@GetMapping
    public ResponseEntity<List<Post>>getAll(){
    List<Post>list=postRepo.findAll();
    return new ResponseEntity<>(list,HttpStatus.OK);
}


@GetMapping(params = "term")
    public ResponseEntity<List<Post>>searchPost(@RequestParam String term){
        List<Post>result=postRepo.searchPosts(term);
        return new ResponseEntity<>(result,HttpStatus.OK);
}
}
