package com.epam.campus.selenium;

import com.epam.campus.selenium.DIManager.ApiTestContext;
import com.epam.campus.selenium.model.Post;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.notNullValue;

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
                .header("Content-Type", containsString("application/json"))
               // .cookie("V", notNullValue())
                .spec(context.getResponseSpecProvider().getResponseSpecification(200));
        Assert.assertEquals(post.getUserId(), Integer.parseInt(postId));
        Assert.assertNotNull(post.getBody());
        Assert.assertNotNull(post.getTitle());
        Assert.assertFalse(post.getBody().isBlank());
        Assert.assertFalse(post.getTitle().isBlank());
    }
}
