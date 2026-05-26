package com.epam.campus.restassured;

import com.epam.campus.restassured.DIManager.ApiTestContext;
import com.epam.campus.restassured.model.Post;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;

public class GetPostTest {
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
    public void getPostTest()
    {
     String postId="1";
        Response response=context.getPostService().getPostById(postId);
        response.prettyPrint();
        Post post=response.getBody().as(Post.class);
        response.then()
                .spec(context.getResponseSpecProvider().getResponseSpecification(200));
        Assert.assertEquals(post.getUserID(), Integer.parseInt(postId));
        Assert.assertNotNull(post.getContent());
        Assert.assertNotNull(post.getHeading());
        Assert.assertFalse(post.getContent().isBlank());
        Assert.assertFalse(post.getHeading().isBlank());
    }
}
