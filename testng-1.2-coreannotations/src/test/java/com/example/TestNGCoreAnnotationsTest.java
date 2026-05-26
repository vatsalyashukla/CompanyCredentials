package com.example;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * This class contains the test methods
 */
public class TestNGCoreAnnotationsTest extends TestNGConfigurations {
    @Test(enabled = false, priority = 2)
    public void testNGCoreAnnotationsTest1() {
        System.out.println("TestNGCoreAnnotationsTest1");
    }

    @Test(priority = 1, dependsOnMethods = "testNGCoreAnnotationsTest3")
    public void testNGCoreAnnotationsTest2() {
        System.out.println("TestNGCoreAnnotationsTest2");
    }

    @Test(priority = 1)
    public void testNGCoreAnnotationsTest3() {
       // Assert.assertEquals(3,4);
        System.out.println("TestNGCoreAnnotationsTest3");
    }
}
