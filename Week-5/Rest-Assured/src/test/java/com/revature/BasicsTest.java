package com.revature;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

public class BasicsTest {
    /*
        To do API testing in your Java Test Suite, REST Assured is a great framework to include. It allows you to make your
        HTTP request, extract data from the body, and it has a built-in assertion system that synergizes with the reporting
        done by JUnit. REST Assured comes with the assertion library "Hamcrest", which gives us methods to make validations
        during our tests that leverage plain english to express what they are validating
     */

    @Test
    public void happyPathStatusCode() {
        // This chain makes a get request to the placeholder API and checks the status code returned is 200
        RestAssured.given().when().get("https://jsonplaceholder.typicode.com/posts").then().statusCode(200);
    }

    @Test
    public void happyPathResponseBodyContent() {
        RestAssured.given().when().get("https://jsonplaceholder.typicode.com/posts").then().body("$[1].title", Matchers.equalTo("qui est esse"));

        //Response givenResponse = RestAssured.given().when().get("https://jsonplaceholder.typicode.com/posts");
        //ValidatableResponse thenResponse = givenResponse.then().body("$[1].title", Matchers.equalTo("qui est esse"));

        //thenResponse.statusCode(200);
    }
}
