package com.agung.crud.controller;

import com.agung.crud.model.Post;
import com.agung.crud.service.PostService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping("/api/post")
public class PostController {

    private PostService postService;

    @GetMapping
    public ResponseEntity<List<Post>> findAllPost(){
        List<Post> postList = postService.findAll();
        return new ResponseEntity<>(postList, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Post> saveNewPost(@RequestBody Post post){
        Post postResult = postService.createPost(post);
        return new ResponseEntity<>(postResult, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<Post> updatePost(@PathVariable("id") Long PostId, @RequestBody Post post){
        post.setId(PostId);
        Post updatedPost = postService.updatePost(post);
        return new ResponseEntity<>(updatedPost, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Map<String, String>> deletePostId(@PathVariable("id") Long PostId) {
        postService.deletePostById(PostId);
        Map<String, String> body = new HashMap<>();
        body.put("message","post sukses di delete");
        return new ResponseEntity<>(body, HttpStatus.OK);
    }


}
