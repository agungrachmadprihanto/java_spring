package com.agung.crud.service;

import com.agung.crud.model.Post;

import java.util.List;

public interface PostService {
    List<Post> findAll();
    Post createPost(Post post);
    Post updatePost(Post post);

    void deletePostById(Long id);
}
