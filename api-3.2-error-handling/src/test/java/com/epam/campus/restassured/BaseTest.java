package com.epam.campus.restassured;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;

public class BaseTest {

    protected static WireMockServer wireMockServer;

    @BeforeClass
    public void startServer() {
        wireMockServer = new WireMockServer(8080);
        wireMockServer.start();

        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 8080;

        // Ensures RestAssured parses JSON correctly
        RestAssured.defaultParser = Parser.JSON;
    }

    @BeforeMethod
    public void setupStubs() {

        wireMockServer.resetAll();

        // 200 - Get all students
        wireMockServer.stubFor(get(urlEqualTo("/api/students"))
                .withHeader("Authorization", equalTo(TestConstants.VALID_TOKEN))
                .willReturn(jsonResponse(200, """
                        [
                          { "id": "12345", "firstName": "John", "lastName": "Doe" }
                        ]
                        """)));

        // 401 - Unauthorized
        wireMockServer.stubFor(get(urlEqualTo("/api/students"))
                .withHeader("Authorization", equalTo(TestConstants.INVALID_TOKEN))
                .willReturn(jsonResponse(401, """
                        {
                          "status": 401,
                          "error": "Unauthorized",
                          "path": "/api/students",
                          "timestamp": "2025-01-01T00:00:00"
                        }
                        """)));

        // 404 - Not Found
        wireMockServer.stubFor(get(urlEqualTo("/api/students/99999"))
                .withHeader("Authorization", equalTo(TestConstants.VALID_TOKEN))
                .willReturn(jsonResponse(404, """
                        {
                          "status": 404,
                          "error": "Not Found",
                          "path": "/api/students/99999",
                          "timestamp": "2025-01-01T00:00:00"
                        }
                        """)));

        // 500 - Internal Server Error
        wireMockServer.stubFor(get(urlEqualTo("/api/students/500"))
                .withHeader("Authorization", equalTo(TestConstants.VALID_TOKEN))
                .willReturn(jsonResponse(500, """
                        {
                          "status": 500,
                          "error": "Internal Server Error",
                          "path": "/api/students/500",
                          "timestamp": "2025-01-01T00:00:00"
                        }
                        """)));

        // 400 - Bad Request
        wireMockServer.stubFor(post(urlEqualTo("/api/students"))
                .withHeader("Authorization", equalTo(TestConstants.VALID_TOKEN))
                .willReturn(jsonResponse(400, """
                        {
                          "status": 400,
                          "error": "Bad Request",
                          "path": "/api/students",
                          "timestamp": "2025-01-01T00:00:00"
                        }
                        """)));
    }

    private com.github.tomakehurst.wiremock.client.ResponseDefinitionBuilder jsonResponse(
            int status, String body) {

        return aResponse()
                .withStatus(status)
                .withHeader("Content-Type", "application/json")
                .withBody(body);
    }

    @AfterClass
    public void stopServer() {
        wireMockServer.stop();
    }
}