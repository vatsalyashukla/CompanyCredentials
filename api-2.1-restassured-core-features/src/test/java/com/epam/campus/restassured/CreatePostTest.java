package com.epam.campus.restassured;

import com.epam.campus.restassured.DIManager.ApiTestContext;
import com.epam.campus.restassured.model.Post;
import io.restassured.response.Response;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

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

        response.prettyPrint();

        response.then()
                .spec(context.getResponseSpecProvider().getResponseSpecification(201));

        Post createdPost = response.getBody().as(Post.class);

        assertThat(createdPost.getUserID(),is(post.getUserID()));
        assertThat(createdPost.getNumber(),is(post.getNumber()));
        assertThat(createdPost.getContent(),is(post.getContent()));
        assertThat(createdPost.getHeading(),is(post.getHeading()));
    }
}
