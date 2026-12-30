package com.shrouq.blogging_platform_api.controller;

import com.shrouq.blogging_platform_api.dtos.RequestPostDto;
import com.shrouq.blogging_platform_api.dtos.ResponsePostDto;
import com.shrouq.blogging_platform_api.entity.Post;
import com.shrouq.blogging_platform_api.service.PostService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/posts")
@AllArgsConstructor
public class PostController {
   private final PostService service;
    @PostMapping
    public ResponseEntity<ResponsePostDto>createPost(@Valid @RequestBody RequestPostDto p){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createPost(p));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ResponsePostDto>updatePost(@PathVariable Long id, @Valid @RequestBody RequestPostDto post){
return ResponseEntity.ok(service.updatePost(id,post));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deletePost(@PathVariable("id")Long ID){
        service.deletePost(ID);
        return  ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponsePostDto>getPost(@PathVariable Long id){
       Optional<ResponsePostDto>post =service.getPost(id);
        if(post.isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(post.get(),HttpStatus.OK);
    }

@GetMapping
    public ResponseEntity<List<ResponsePostDto>>getAll(){

    return new ResponseEntity<>(service.getAll(),HttpStatus.OK);
}


@GetMapping(params = "term")
    public ResponseEntity<List<ResponsePostDto>>searchPost(@RequestParam String term){
        return new ResponseEntity<>(service.searchPost(term),HttpStatus.OK);
}

}
