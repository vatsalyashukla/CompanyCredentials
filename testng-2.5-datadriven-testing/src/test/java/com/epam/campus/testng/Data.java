package com.epam.campus.testng;

import org.testng.annotations.DataProvider;


public class Data {

    @DataProvider
    public Object[][] subtractionDataProvider() {
        return new Object[][]{
                {10, 5, 5},
                {5, 10, -5},
                {-10, -5, -5},
                {-5, -10, 5},
                {10, -5, 15},
                {-10, 5, -15},
                {0, 5, -5},
                {5, 0, 5}
        };
    }

}
