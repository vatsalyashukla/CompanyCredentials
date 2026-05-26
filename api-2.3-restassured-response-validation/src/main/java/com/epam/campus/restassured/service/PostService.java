package com.epam.campus.restassured.service;

import com.epam.campus.restassured.client.PostClient;
import com.epam.campus.restassured.model.Post;
import io.restassured.response.Response;

public class PostService {
    private final PostClient postClient;
    private final String POSTS = "/posts";
    private final String POST_BY_ID = "/posts/%s";

    public PostService(PostClient postClient) {
        this.postClient = postClient;
    }
    public Response getPostById(String id) {
        return postClient.getPostById(String.format(POST_BY_ID, id));
    }
    public Response createPost(Post post) {
        return postClient.createPost(POSTS,post);
    }
}
