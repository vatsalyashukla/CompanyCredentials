package com.epam.campus.selenium;

import com.epam.campus.selenium.DIManager.ApiTestContext;
import com.epam.campus.selenium.model.Post;
import io.restassured.response.Response;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class CreatePostTest {
    private ApiTestContext context;

    @BeforeMethod
    public void beforeMethod() {
        context = new ApiTestContext();
    }
    @AfterMethod
    public void afterMethod() {
        context= null;
    }
    @Test
    public void createUserTest(){
        Post post = new Post(12,101,"body","hello");

        Response response = context.getPostService().createPost(post);
        //System.getProperty();
        response.prettyPrint();

        response.then()
                .header("Content-Type", containsString("application/json"))
                .spec(context.getResponseSpecProvider().getResponseSpecification(202))
                .log().ifValidationFails();


        Post createdPost = response.getBody().as(Post.class);

        assertThat(createdPost.getUserId(),equalTo(post.getUserId()));
        assertThat(createdPost.getId(),equalTo(post.getId()));
        assertThat(createdPost.getBody(),equalTo(post.getBody()));
        assertThat(createdPost.getTitle(),equalTo(post.getTitle()));

    }
}
