# Postman & REST Assured

## Table of Contents

* [1. High-Level Overview](#1-high-level-overview)
* [2. Integration Testing & API Testing](#2-integration-testing--api-testing)
    * [2.1 What Integration Testing Is](#21-what-integration-testing-is)
    * [2.2 API Testing](#22-api-testing)
    * [2.3 Typical Defects](#23-typical-defects)
* [3. Postman: The API Platform](#3-postman-the-api-platform)
    * [3.1 Postman Overview](#31-postman-overview)
    * [3.2 Test Requests](#32-test-requests)
    * [3.3 Pre-Test Scripts](#33-pre-test-scripts)
    * [3.4 Post-Test Scripts](#34-post-test-scripts)
    * [3.5 Environments](#35-environments)
    * [3.6 Data Sets](#36-data-sets)
* [4. REST Assured](#4-rest-assured)
    * [4.1 REST Assured Overview](#41-rest-assured-overview)
    * [4.2 Test Requests](#42-test-requests)
    * [4.3 Setup & Teardown](#43-setup--teardown)
    * [4.4 Serializing Data](#44-serializing-data)

***

## 1. High-Level Overview

**API testing** validates that HTTP requests and responses behave as expected, and sits inside the broader **integration testing** strategy. Two tools dominate this work, and they live in different modes:

| Aspect | Postman | REST Assured |
| :--- | :--- | :--- |
| **What it is** | A GUI-based **API platform** (with a collection runner). | A **Java DSL** framework for REST services. |
| **Where tests live** | In the Postman UI / `newman` CLI. | Inside your Java test code. |
| **Setup** | Visual request builder. | Code (`given/when/then`). |
| **Typical use** | Manual/interactive testing, quick probes, shared collections. | Automated tests in a build (pairs with JUnit). |

> [!IMPORTANT]
> **Postman and REST Assured are complementary, not interchangeable.** Postman automates through its *UI and collection runner*; REST Assured tests live *in code* and integrate with your framework and build. Teams commonly explore with Postman, then encode the same scenarios as REST Assured tests.

This guide covers the integration-testing foundation, then Postman, then REST Assured.

[↑ Back to Table of Contents](#table-of-contents)

***

*Before any tool, it helps to be precise about what integration and API testing validate — that's the foundation both tools automate.*

## 2. Integration Testing & API Testing

### 2.1 What Integration Testing Is

**Integration Testing** is the process of testing how **different modules or components** of software work together. It confirms that modules built by different developers — with different understandings and programming logic — function together seamlessly, and it surfaces defects that arise from **combining** modules.

Its key objectives:

* Create **confidence in the interfaces** of the application.
* Ensure the **join points** other programs will interact with are sound.
* **Find defects** before they escape into higher levels of the software.

### 2.2 API Testing

**API testing** is a type of **integration testing** that validates that **HTTP requests and responses** function as expected. There is a large pool of resources to validate:

| Question | Validates |
| :--- | :--- |
| Is the **HTTP status** in the response correct? | The status line is as expected. |
| Is the **structure of the JSON** in the response correct? | The shape/schema of the payload. |
| Are the correct **headers** returned? | The response header set. |
| Is an **incorrectly formatted JSON** rejected? | Input validation behavior. |
| Is the **correct data** returned in the response JSON? | The payload content. |

The tools in this guide exist to answer exactly these questions.

### 2.3 Typical Defects

Integration testing can reveal defects with **incorrect data input or output**, which can cause significant problems if they go unaccounted for:

* **Missing fields** in the data, causing errors and disrupting functionality.
* **Data encoded differently than expected**, creating compatibility issues.
* **Incompatible data types**, resulting in processing errors.
* **Unhandled communication errors**, interrupting the flow of information between components.
* **Failed security measures**, exposing the system to vulnerabilities.
* **Unenforced business requirements**, leaving the system short of its intended goals.

[↑ Back to Table of Contents](#table-of-contents)

***

*With the what settled, the first tool: Postman — where you explore an API visually and package those explorations into repeatable collections.*

## 3. Postman: The API Platform

### 3.1 Postman Overview

**Postman** is an API platform well suited to performing **API testing**. It provides tools to create **workspaces** with environment data, **collections** of tests, and a UI that streamlines creating tests for a web API. Three concepts organize everything:

| Concept | Purpose |
| :--- | :--- |
| **Workspaces** | Environments that hold shared resources — test requests, environment data, and test collections — used solo or collaboratively. |
| **Collections** | A grouping of similar test requests, for tracking work, sharing in bulk, and keeping a workspace organized. |
| **Environments** | Saved common values reusable across collections and tests. |

> [!NOTE]
> Postman's free tier allows up to **three collaborators** per workspace; paid versions allow unlimited users.

### 3.2 Test Requests

An HTTP test request in Postman has **two core components**:

| Core Component | Purpose |
| :--- | :--- |
| **Method Type** | The request type (POST, GET, etc.). |
| **URL** | The request URL; supports **variables** for reused data. |

Requests also have **multiple optional components** that augment them:

| Optional Section | Purpose |
| :--- | :--- |
| **Params** | Query parameters, appended to the route. |
| **Authorization** | Selected/configured authorization header presets. |
| **Headers** | Header key/value pairs. |
| **Body** | The request body, in multiple supported formats. |
| **Scripts** | Pre/post request actions. |
| **Settings** | General request configuration. |

### 3.3 Pre-Test Scripts

Postman can execute JavaScript **setup scripts** to initialize test-environment requirements. It ships a collection of pre-made scripts to help teams get started, and supports custom packages for **reusable scripts across routes**.

> [!TIP]
> **Scripts are for what the request builder can't do.** Postman offers many setup solutions inside the request builder UI; pre-test scripts should handle setup tasks that go **beyond** the resources or capabilities of the builder itself.

### 3.4 Post-Test Scripts

Postman provides a **post-test scripting** section to validate responses — the home of the **automation**. Like pre-test scripting, it includes pre-made solutions for common validations, such as the **status code**, **response body**, and **headers**. This is where Postman tests are automated for efficient, consistent validation of results.

### 3.5 Environments

Testers often work on multiple **workspaces** and projects through a single interface — but not all projects need the same data. Postman lets you create **Environments** that store reusable data in **variables**. Choose the environment for the project you're working on and you have access to all its stored variables, streamlining testing and ensuring the correct data is used per project.

### 3.6 Data Sets

Postman test collections run through the software's **test runner**. By default, each route runs **once**. For routes that need different sets of data across multiple runs, Postman supports uploading **Data Sets** in **JSON or CSV** format. For each data set, **all routes** in the collection run — so a data set with three records runs each test route three times, once per record.

Data Sets work together with **Environments** through a fixed loading order:

| Step | Loads |
| :--- | :--- |
| 1 | **Environment** variables are loaded. |
| 2 | **Data Set** information is loaded. |
| **Result** | Data Set values **override** Environment values for that run. |

> [!TIP]
> **Data Sets override Environments.** Because the environment loads first and the data set second, a data set value wins where both define the same variable — handy for swapping one run's values without editing stored variables.

> [!NOTE]
> **For unlimited automation, use `newman`.** Postman's free tier limits large-scale automation. To run test collections without limits you need a paid subscription, or **newman** — a CLI tool that runs Postman tests via Node.js.

[↑ Back to Table of Contents](#table-of-contents)

***

*Postman explores the API from outside; REST Assured automates it from inside your code, pairing with JUnit for full build integration.*

## 4. REST Assured

### 4.1 REST Assured Overview

**REST Assured** is a Java framework designed to simplify testing REST services directly within a Java application. It follows a **given/when/then** pattern for setup, execution, and validation. Its key features:

* **Serialization** of Java data, so payloads are easily processed and validated.
* Validation of **status codes**, the **structure and content** of the response body, and **headers**.
* **Seamless integration** with JUnit and TestNG for automated API testing.
* Support for both **JSON** and **XML**.
* Powerful **matching** techniques using Hamcrest matchers (e.g. `equalTo`) for complex assertions on response data.

### 4.2 Test Requests

A REST Assured test request involves the initial request setup (if needed), executing the request, and then validating the response. Three primary objects do the work:

| Object | Handles |
| :--- | :--- |
| **RequestSpecification** | Request setup and making the actual request. |
| **Response** | The details of the response. |
| **ResponseValidation** | Access to the validation features. |

A complete worked example:

```java
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

@Test
void testAuthentication() {
    // Set the base URI
    RestAssured.baseURI = "https://example.com/api";

    // Create the JSON body, or Java object to be serialized as a JSON
    String requestBody = "{ \"username\": \"testuser\", \"password\": \"testpassword\" }";

    // Execute the request with an authentication cookie and JSON body
    Response response = given()                                  // Start building the request
            .contentType(ContentType.JSON)                       // Set the request content type to JSON
            .cookie("authCookie", "your_auth_cookie_value")      // Add an authentication cookie
            .body(requestBody)                                   // Attach the JSON body
            .when()                                              // Specify the request execution follows
            .post("/login")                                      // Send a POST to the "/login" endpoint
            .then()                                              // Start the response validation
            .statusCode(200)                                     // Validate the status code is 200
            .body("message", equalTo("credentials accepted"))    // Validate the response body message
            .extract().response();                               // Extract the response for further use
}
```

If the response does not return a `200` status or a `"credentials accepted"` body, an exception is thrown and the test fails. The same request can be **broken down** into its three stages:

```java
// Create the RequestSpecification object
RequestSpecification request = given()
        .contentType(ContentType.JSON)
        .cookie("authCookie", "your_auth_cookie_value")
        .body("{ \"username\": \"testuser\", \"password\": \"testpassword\" }");

// Execute the request and get the Response object
Response response = request.when()
        .post("/login");

// Create the ValidatableResponse object and perform validations
response.then()
        .statusCode(200)
        .body("message", equalTo("credentials accepted"));
```

```mermaid
graph LR
    SPEC[given: build request] --> EXEC[when: execute]
    EXEC --> VAL[then: validate]
    VAL --> RESP[use/extract response]
```

| Stage | Keyword | Produces/Does |
| :--- | :--- | :--- |
| **Setup** | `given()` | A `RequestSpecification` with content type, headers, cookies, body. |
| **Execute** | `when()` | Sends the request; yields the `Response`. |
| **Validate** | `then()` | `ValidatableResponse` assertions on status, body, headers. |

> [!NOTE]
> The three named objects map cleanly onto these stages: `given()` builds a **RequestSpecification**, the request produces a **Response**, and `then()` exposes the **ResponseValidation** (`ValidatableResponse`) features.

### 4.3 Setup & Teardown

Because REST Assured integrates with other test frameworks, it can leverage the **setup and teardown** solutions those frameworks provide. In a shared setup method (JUnit 5's `@BeforeEach`), you can set authorization information, headers, base URI, and path resources; in teardown (`@AfterEach`) you can reset databases or release resources:

```java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

@BeforeEach
void setup() {
    RestAssured.baseURI = "https://example.com/api";
    // authorization, headers, base URI, path resources
}

@AfterEach
void tearDown() {
    // reset databases, release resources
}
```

### 4.4 Serializing Data

If **JacksonDatabind** is on the project's classpath, Java objects can be **serialized into JSON** automatically, eliminating the need to hand-write JSON strings:

* If the class being serialized is a **Java Bean**, no extra steps are needed.
* If it is **not** a bean, **Jackson annotations** are required to guide serialization.

> [!TIP]
> **Bean or not, Jackson has your back.** A properly shaped Java bean serializes with zero extra configuration; anything else needs Jackson annotations to map fields to JSON. Include JacksonDatabind and convert your payloads from strings to objects.

[↑ Back to Table of Contents](#table-of-contents)
