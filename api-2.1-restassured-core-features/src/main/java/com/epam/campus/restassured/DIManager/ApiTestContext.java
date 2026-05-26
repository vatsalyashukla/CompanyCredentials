package com.epam.campus.restassured.DIManager;

import com.epam.campus.restassured.client.PostClient;
import com.epam.campus.restassured.config.ConfigManager;
import com.epam.campus.restassured.core.request.DefaultRequestSpecFactory;
import com.epam.campus.restassured.core.request.RequestSpecProvider;
import com.epam.campus.restassured.core.response.DefaultResponseSpecProvider;
import com.epam.campus.restassured.core.response.ResponseSpecProvider;
import com.epam.campus.restassured.service.PostService;

public final class ApiTestContext {
    private final PostService postService;
    private final ResponseSpecProvider responseSpecProvider;
    public ApiTestContext(){
        ConfigManager configManager = new ConfigManager();
        RequestSpecProvider requestSpecProvider = new DefaultRequestSpecFactory(configManager);
         responseSpecProvider = new DefaultResponseSpecProvider();
        PostClient postClient = new PostClient(requestSpecProvider, responseSpecProvider);
        this.postService=new PostService(postClient);
    }
    public PostService getPostService(){
        return this.postService;
    }
    public ResponseSpecProvider getResponseSpecProvider(){
        return this.responseSpecProvider;
    }
}
