package com.revature;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.Map;

public class BasicsTest {
    /*
        To do API testing in your Java Test Suite, REST Assured is a great framework to include. It allows you to make your
        HTTP request, extract data from the body, and it has a built-in assertion system that synergizes with the reporting
        done by JUnit. REST Assured comes with the assertion library "Hamcrest", which gives us methods to make validations
        during our tests that leverage plain english to express what they are validating
     */

    private static String posts;
    private static String cookie;

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        posts = "/posts";
    }

    @BeforeEach
    public void setupEach() {
        extractCookie();
    }

    @Test
    public void happyPathStatusCode() {
        // This chain makes a get request to the placeholder API and checks the status code returned is 200
        RestAssured.given().when().get(posts).then().statusCode(200);
    }

    @Test
    public void happyPathResponseBodyContent() {
        RestAssured.given().when().get(posts).then().body("$[1].title", Matchers.equalTo("qui est esse"));

        //Response givenResponse = RestAssured.given().when().get(posts);
        //ValidatableResponse thenResponse = givenResponse.then().body("$[1].title", Matchers.equalTo("qui est esse"));

        //thenResponse.statusCode(200);
    }

    @Test
    public void happyPathSendRequestData() {
        // Jackson allows REST Assured to turn our object into JSON for us
        Post postContent = new Post(1, "Post Title", "Post Body");

        Response givenResponse = RestAssured.given().contentType(ContentType.JSON).body(postContent).when().post(posts);
        Post createdPost = givenResponse.then().statusCode(StatusCode.CREATED.code).extract().as(Post.class);

        System.out.println(createdPost);
    }

    /**
     * Chain of Method Calls:
     * <ul>
     *     <li>
     *         <code>RestAssured.given()</code> - Then is statically called and returns a <code>RequestSpecification</code> object
     *     </li>
     *     <li>
     *         <code>RestAssured.when()</code> - This returns a <code>RequestSpecification</code> again: it is useful for providing a cue to the
     *     developer that the code is transitioning from setup (arrangement) to action (act)
     *     </li>
     *     <li>
     *         <code>RestAssured.get()</code> - This is called from your <code>RequestSpecification</code>, it can be called from either "given" or "when"
     *         since both return a <code>RequestSpecification</code>. The returned value from this, whatever HTTP method you choose, is a <code>Response</code> object
     *     </li>
     *     <li>
     *         <code>Response.then()</code> - This is how you get access to the <code>ValidationResponse</code>, which is the object that allows you to validate
     *         the data of the response
     *     </li>
     *     <li>
     *         <code>Response.body().as(Class.class)</code> - With Jackson in your dependencies, this allows you to extract the body of the request and serialize
     *         it as a Java object. Do this if you want to manually perform validation (think through the Assertions class) instead of going through the <code>ValidatableResponse</code>
     *     </li>
     *     <li>
     *         <code>ValidatableResponse.statusCode()</code> - The <code>ValidateResponse</code> provides access to a myriad of validation options. You can check the various parts of the
     *         response to make sure they meet the requirements of your application
     *     </li>
     * </ul>
     */
    @Test
    public void happyPathIndividualParts() {
        Post postContent = new Post(1, "Post Title", "Post Body");

        RequestSpecification requestSpecification = RestAssured.given();
        requestSpecification.contentType(ContentType.JSON);
        requestSpecification.body(postContent);

        Response response = requestSpecification.post(posts);
        Post createdPost = response.body().as(Post.class);

        ValidatableResponse validatableResponse = response.then();
        validatableResponse.statusCode(StatusCode.CREATED.code);
        validatableResponse.body("$.title", Matchers.equalTo("Post Title"));
        validatableResponse.body("$.body", Matchers.equalTo("Post Body"));

        System.out.println(createdPost);
    }

    @Disabled("Example of how to add session cookie data for Planetarium tests")
    @Test
    public void addCookie() {
        RestAssured.baseURI = "http://localhost:8080";

        Response givenResponse = RestAssured.given().cookie("JSESSIONID", cookie).when().get("/planetarium/user/1/planet");
        String loginPage = givenResponse.then().statusCode(StatusCode.UNAUTHORIZED.code).extract().asString();

        System.out.println(loginPage);
    }

    /**
     * This helper method can be used to extract a login cookie for further reuse. Recommended to replace the hardcoded String JSON
     * with credentials or user object and let Jackson handle serialization
     */
    private static void extractCookie() {
        RestAssured.baseURI = "http://localhost:8080";

        String loginBody = "{\"username\":\"Batman\",\"password\":\"Iamthenight1939\"}";

        Map<String, String> cookies = RestAssured.given().body(loginBody).when().post("/login").cookies();

        System.out.println(cookies.get("JSESSIONID"));

        cookie = cookies.get("JSESSIONID");
    }

    private enum StatusCode {
        OK(200),
        CREATED(201),
        NO_CONTENT(204),
        BAD_REQUEST(400),
        UNAUTHORIZED(401),
        FORBIDDEN(403),
        NOT_FOUND(404),
        CONFLICT(409),
        UNPROCESSABLE_ENTITY(422),
        TOO_MANY_REQUESTS(429),
        INTERNAL_SERVER_ERROR(500),
        BAD_GATEWAY(502),
        SERVICE_UNAVAILABLE(503),
        GATEWAY_TIMEOUT(504);

        private final int code;

        StatusCode(int code) {
            this.code = code;
        }
    }
}
