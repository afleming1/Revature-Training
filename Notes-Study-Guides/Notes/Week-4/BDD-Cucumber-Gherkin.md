# BDD - Cucumber - Gherkin

## Table of Contents

* [1. High-Level Overview](#1-high-level-overview)
* [2. BDD Foundations: User Stories & Acceptance Criteria](#2-bdd-foundations-user-stories--acceptance-criteria)
    * [2.1 BDD from the User's Perspective](#21-bdd-from-the-users-perspective)
    * [2.2 User Stories](#22-user-stories)
    * [2.3 Acceptance Criteria](#23-acceptance-criteria)
    * [2.4 Putting It Together: Story + Criteria](#24-putting-it-together-story--criteria)
* [3. Cucumber & Gherkin Core](#3-cucumber--gherkin-core)
    * [3.1 From User Stories to E2E Tests](#31-from-user-stories-to-e2e-tests)
    * [3.2 The Cucumber Framework & Gherkin](#32-the-cucumber-framework--gherkin)
    * [3.3 Feature Files](#33-feature-files)
    * [3.4 Scenarios](#34-scenarios)
    * [3.5 Step Syntax](#35-step-syntax)
    * [3.6 Parameter Types](#36-parameter-types)
    * [3.7 Cucumber Options](#37-cucumber-options)
    * [3.8 Executing Tests](#38-executing-tests)
* [4. Advanced Gherkin: Scenario Outputs & Organization](#4-advanced-gherkin-scenario-outputs--organization)
    * [4.1 Scenario Outline & Examples](#41-scenario-outline--examples)
    * [4.2 Background](#42-background)
    * [4.3 Rule](#43-rule)
    * [4.4 Scenario vs Example](#44-scenario-vs-example)
    * [4.5 Hooks](#45-hooks)
    * [4.6 Tags](#46-tags)
* [5. Cucumber Integrations](#5-cucumber-integrations)
    * [5.1 JUnit Integration](#51-junit-integration)
    * [5.2 Test Reports](#52-test-reports)
    * [5.3 Maven Integration](#53-maven-integration)

***

## 1. High-Level Overview

**Behavior Driven Development (BDD)** is the practice of building software from the perspective of the end user. Instead of optimizing for how the code is structured, BDD starts with how the user actually experiences, expects, and interacts with the application — and works backward from there. This methodology emphasizes collaboration among developers, testers, and non-technical stakeholders so that everyone shares one unambiguous understanding of the behavior the application should deliver.

In BDD, the focus is on producing **clear, concise specifications** written in a natural language everyone on the team can read. This mindset shapes how the team thinks about every part of the application, from initial design through final implementation. By framing development work in terms of **User Stories** and **Acceptance Criteria**, BDD keeps the team anchored to the core features and requirements being delivered, and forces critical thinking about the user's journey at every step.

The journey this guide follows:

```mermaid
graph LR
    US[User Story] --> AC[Acceptance Criteria]
    AC --> E2E[E2E Test Scenarios]
    E2E --> FF[Feature Files + Step Definitions]
    FF --> C[Cucumber Execution]
```

| Step | What It Produces |
| :--- | :--- |
| **User Story** | The goal, in the user's own words. |
| **Acceptance Criteria** | The concrete actions and conditions that prove the story is complete. |
| **E2E Test Scenarios** | Test cases that validate each criterion against the real system. |
| **Feature Files + Step Definitions** | The plain-language tests and the code that executes them. |
| **Cucumber Execution** | The automated run that turns the stories into passing/failing proof. |

[↑ Back to Table of Contents](#table-of-contents)

***

*Before Cucumber can turn behavior into tests, we need a precise language for describing that behavior — which is exactly what User Stories and Acceptance Criteria provide.*

## 2. BDD Foundations: User Stories & Acceptance Criteria

### 2.1 BDD from the User's Perspective

BDD treats the **user's experience** as the source of truth. Every part of the application — from the first screen a user sees to the final confirmation — exists to serve a person with a goal. Writing specifications from that point of view surfaces questions and details that technical-only descriptions miss, because it forces the team to reason about *why* a feature matters and *how* a real user will complete it.

When development tasks are framed as user journeys, the team naturally focuses on what the user cares about rather than what the developer finds convenient to build.

### 2.2 User Stories

A **User Story** captures the perspective and needs of a specific type of user — customers, employees, new users, potential users, long-time users, and so on. To keep these consistent and complete, each story follows a fixed syntax:

| Part | Purpose | Phrase |
| :--- | :--- | :--- |
| **Actor** | The type of user the story is about. | **As a** ... |
| **Action** | The specific action that user wants to take. | **I want** ... |
| **Benefit** | The reason or benefit behind the action. | **So that** ... |

The **I want** clause should be as specific as possible — "to add this item to my shopping cart" is clearer than "to shop." The **So that** clause explains the payoff, grounding the story in real motivation.

Example **User Stories**:

* **As a** long-time customer, **I want** to register an account with my local coffee shop, **so that** I can earn rewards on my coffee purchases.
* **As a** manager, **I want** to schedule employee shifts, **so that** the business is covered during all hours of operation.
* **As a** cat, **I want** to scratch the furniture, **so that** my owner will pay attention to me.

> [!NOTE]
> Stories change. Requirements evolve, details shift, and the product grows. Because user stories are documentation, use tools that are easy to edit so story information can stay accurate and up to date over time — don't let them ossify.

### 2.3 Acceptance Criteria

Once a user story exists (or even an initial draft of it), the next step is to define the steps the user must take to complete it. These are the **Acceptance Criteria**: a collection of specific, clear actions and conditions that must hold for the story to be considered done.

Acceptance Criteria serve two purposes at once. They give the whole team a **shared definition of "complete,"** and — crucially for testing — they provide the **foundation for test cases**. Each criterion is a concrete, checkable behavior.

**Example Acceptance Criteria** for a customer creating a coffee-shop account:

* The customer can access the registration page from the coffee shop's website or app.
* The registration form includes fields for name, email, password, and phone number.
* The system sends a confirmation email upon successful registration.
* The customer can log in using their email and password.
* The customer can view their rewards balance and transaction history after logging in.

### 2.4 Putting It Together: Story + Criteria

To see how a **User Story** and its **Acceptance Criteria** work as a pair, here is a complete example built around a different part of the coffee-shop app — tracking an order's progress. The story articulates *who* wants something, *what* they want, and *why*; the criteria then spell out the concrete, checkable conditions that prove the story is done.

**User Story:**

* **As a** registered customer, **I want** to check the status of my coffee order, **so that** I know when to arrive to pick it up.

**Associated Acceptance Criteria:**

* The customer can view a list of their recent orders on the Order Status page.
* Each order shows its current status: `received`, `brewing`, `ready for pickup`, or `picked up`.
* The order status refreshes to reflect real-time updates from the shop.
* An in-progress order displays an estimated completion time.
* The customer is notified when their order is marked `ready for pickup`.

> [!NOTE]
> Each criterion above is a *separable, checkable behavior* — which is exactly what makes it ready to become a test later. In Section 3 you'll see how these criteria turn into the **Scenarios** of a Cucumber **feature file**, keeping the same "who does what and what should happen" shape.

[↑ Back to Table of Contents](#table-of-contents)

***

*User Stories and Acceptance Criteria describe behavior, but they still have to be enforced against a real system. That's where testing frameworks like Cucumber enter.*

## 3. Cucumber & Gherkin Core

### 3.1 From User Stories to E2E Tests

**End-to-end (E2E)** testing validates that user actions can actually complete their **User Stories** by meeting the story's **Acceptance Criteria**. Where individual component tests check a piece in isolation, E2E tests confirm the system works as a whole and behaves as the user expects.

During E2E testing, Acceptance Criteria become the basis for test cases: each user action from the criteria is performed, and the system's response is compared to the expected behavior. This is how stories and criteria get wired into the broader test effort — the *what to build* becomes the *what to verify*.

### 3.2 The Cucumber Framework & Gherkin

**Cucumber** is a testing framework that turns **User Stories** and **Acceptance Criteria** into well-organized **E2E** tests. Its defining trait is plain language: scenarios are written so that anyone — tester, developer, stakeholder, business analyst, or marketing — can read and understand them.

At its core, Cucumber does two jobs:

1. **Parses Feature files** to determine the test **Scenarios**.
2. **Maps the steps of those scenarios to executable code.**

Both jobs are powered by **Gherkin**, the plain-text language in which Cucumber feature files are written.

### 3.3 Feature Files

A **Cucumber feature file** provides a high-level description of a **User Story** or a related group of **User Stories**. The file acts as a blueprint for the behavior of the system from the user's perspective. The Gherkin keyword **Feature** labels the file's contents, and a short description can follow the declaration.

```gherkin
Feature: User registration
    New users should be able to register with the coffee house
# File continues below
```

### 3.4 Scenarios

A **Scenario** is an explicit, direct description of one way a **User Story** is implemented and tested. It spells out the specific steps and conditions under which the story is exercised. Scenarios represent **both** positive and negative tests — making sure the system behaves correctly on the happy path *and* when things go wrong. A single feature file can hold multiple Scenarios, each addressing a different aspect or variation of the story.

| Keyword | Role in the File | Analogy |
| :--- | :--- | :--- |
| **Feature** | Labels the file; describes the story or stories. | The chapter title. |
| **Scenario** | Declares one concrete, runnable test. | A paragraph with steps. |

```gherkin
Feature: User registration
    New users should be able to register with the coffee house

  Scenario: Users can register with valid User data
    # steps go here
  Scenario: Users can not register with invalid User data
    # steps go here
```

### 3.5 Step Syntax

Scenarios organize their acceptance criteria using a fixed set of **step keywords**. Each keyword signals a distinct role in the scenario:

| Keyword | Meaning | Example |
| :--- | :--- | :--- |
| **Given** | A starting point or precondition. | `Given the user is on the register page` |
| **When** | An action the user takes. | `When the user enters valid credentials` |
| **Then** | The intended outcome (normative). | `Then the user should be registered with the coffee house` |
| **And / But** | An extra step of the same type as the previous one. | `And the user accepts the terms` |
| **\*** | A generic step marker, interchangeable with any keyword. | `* the user is on the register page` |

A complete feature file with scenarios and steps:

```gherkin
Feature: User registration
    New users should be able to register with the coffee house

  Scenario: Users can register with valid User data
    Given   the user is on the register page
    When    the user enters valid credentials
    Then    the user should be registered with the coffee house

  Scenario: Users can not register with invalid User data
    Given   the user is on the register page
    When    the user enters invalid credentials
    Then    the user should be notified the credentials are invalid
```

> [!IMPORTANT]
> **The step keyword is for the human, not the framework.** Given, When, Then, And, But, and `*` are purely syntax for the reader — Cucumber treats them all the same. As far as the framework is concerned, each keyword simply signals *"a new step has been reached."* It is the **text of the step** that Cucumber uses to match the step to a method.

Steps are meant to be **modular**: rather than writing a new step for every scenario, reuse steps that perform similar actions whenever possible. To accommodate new data on different runs, Cucumber can **inject test data at runtime** via parameters baked into the step text.

```gherkin
  Scenario: Users can register with valid User data
    Given   the user is on the register page
    When    the user enters username "Javal1fe" and password "soSecur3"
    Then    the user should be told "account created successfully"

  Scenario: Users can not register with invalid User data
    Given   the user is on the register page
    When    the user enters username "invalid" and password "not secure"
    Then    the user should be told "account creation failed"
```

The syntax above tells Cucumber which **String values to inject** into the associated step methods. To link a method to a step, the method is annotated with a step provided by Cucumber:

```java
/*
    the three methods below are linked to the six steps written above: for each scenario, if there is
    any data that is unique to the scenario and the step in that scenario, Cucumber will provide it at
    run time. Note that which annotation you use is programmatically irrelevant: the only benefit of
    matching the annotation with the step type is to make it clearer to the reader what step is being
    handled by the method. The @And annotation could be used for all three of these methods, and Cucumber
    would still match them correctly. This is because the text of the step is used by Cucumber to match
    the step with the method; the Gherkin keyword simply tells the framework a new step has been reached.
 */

@Given("the user is on the register page")
public void starting_step() {
    // setup is handled here
}

@When("the user enters username {string} and password {string}")
public void action_step(String username, String password) {
    // attempt to create account is handled here
}

@Then("the user should be told {string}")
public void result_step(String result) {
    // validation of results is handled here
}
```

By parameterizing steps you can reuse them, cutting down the total number of step implementations you need to write.

> [!TIP]
> **The annotation keyword is your choice.** `@Given`, `@When`, `@Then`, and `@And` will all match the correct method, because matching is done by step *text*, not keyword. Matching the annotation to the step type is purely a readability convention — so use it that way.

### 3.6 Parameter Types

Cucumber supports **11 parameter types by default** (from the Cucumber documentation), each converting the matched text into a specific value for your step method:

| Parameter Type | Description |
| :--- | :--- |
| `{int}` | Matches integers, for example `71` or `-19`. Converts to a 32-bit signed integer if the platform supports it. |
| `{float}` | Matches floats, for example `3.6`, `.8` or `-9.2`. Converts to a 32 bit float if the platform supports it. |
| `{word}` | Matches words without whitespace, for example `banana` (but not `banana split`). |
| `{string}` | Matches single-quoted or double-quoted strings, for example `"banana split"` or `'banana split'` (but not `banana split`). Only the text between the quotes is extracted; the quotes themselves are discarded. Empty pairs of quotes are valid, matched, and passed to step code as empty strings. |
| `{}` anonymous | Matches anything (`/.*/`). |
| `{bigdecimal}` | Matches the same as `{float}`, but converts to a `BigDecimal` if the platform supports it. |
| `{double}` | Matches the same as `{float}`, but converts to a 64 bit float if the platform supports it. |
| `{biginteger}` | Matches the same as `{int}`, but converts to a `BigInteger` if the platform supports it. |
| `{byte}` | Matches the same as `{int}`, but converts to an 8 bit signed integer if the platform supports it. |
| `{short}` | Matches the same as `{int}`, but converts to a 16 bit signed integer if the platform supports it. |
| `{long}` | Matches the same as `{int}`, but converts to a 64 bit signed integer if the platform supports it. |

> [!WARNING]
> **`{word}` and `{string}` differ on whitespace — and that decides your match.** `{word}` matches a single word with *no* spaces (`banana`, not `banana split`), while `{string}` matches only **quoted** text and keeps spaces between the quotes. A step with `banana split` (unquoted) will not match a `{word}` parameter, and an unquoted phrase will not match `{string}` at all — the quotes are required.

### 3.7 Cucumber Options

Cucumber needs specific **configuration** to run. Two settings locate the pieces of your tests, and a third enhances the output:

| Option | Purpose | Default If Omitted |
| :--- | :--- | :--- |
| **features** | Where the feature files live (directories and/or individual files). | Cucumber scans the entire project for feature files. |
| **glue** | Where the step implementation code lives (packages and/or individual classes). | Cucumber scans the entire project for glue code. |
| **plugins** | Add-ons that enhance tests and reports (optional). | None — only the default output. |

The **pretty** plugin makes the CLI readout of test results easier to read; the **html** plugin generates an HTML test report at a specified location.

### 3.8 Executing Tests

You have several supported ways to execute Cucumber tests:

* **Use a Cucumber/Gherkin plugin in your IDE** and execute the feature files directly.
* **Create a test runner** and drive execution through the runner class.
* **Use the `test` or `verify` Maven commands** to trigger your tests.

> [!TIP]
> **Missing implementations get a running start.** When your feature files reference steps you haven't implemented yet, Cucumber generates suggested step methods for you — these stubs are a jump-start for writing the real implementation.

[↑ Back to Table of Contents](#table-of-contents)

***

*Beyond a single scenario, real suites need reusable data, shared setup, grouping, and lifecycle control — the auxiliary Gherkin features that organize larger efforts.*

## 4. Advanced Gherkin: Scenario Outputs & Organization

### 4.1 Scenario Outline & Examples

Often a scenario must run multiple times with only the **data** changing between runs. For that, use a **Scenario Outline**. It behaves like a regular Scenario but tells Cucumber you have a collection of data sets to feed it. Cucumber runs the Scenario Outline **once per row** in an **Examples** table, replacing each column title wrapped in diamond brackets (`<username>`) with the value from the row.

```gherkin
Scenario Outline: user registration should enforce business rules
    Given   the user is on the registration page
    When    the user enters "<username>"
    When    the user enters "<password>"
    Then    the user should receive "<result>" message

Examples
|username|password|result|
|valid   |valid   |success|
|invalid |valid   |failure|
```

The example above runs the Scenario Outline **two times** — once per row of the Examples table.

```mermaid
graph LR
    O[Scenario Outline with placeholders] -->|"row 1: valid / valid"| R1[Example run 1]
    O -->|"row 2: invalid / valid"| R2[Example run 2]
```

| Keyword | What It Does |
| :--- | :--- |
| **Scenario Outline** | Declares the parameterized scenario to be repeated. |
| **Examples** | Supplies the data table; each row triggers one run. |
| **`<column>`** | Placeholder replaced by that column's value in the current row. |

### 4.2 Background

Scenarios often share one or more **Given** preconditions that must be set up before the acceptance criteria can run. When every Scenario in a feature file starts from the same state, a **Background** section tells Cucumber what steps to enact **before each Scenario in the file**.

```gherkin
Background: Users need to be logged in to use the coffee house app
    Given   The user is logged in to their coffee house account

Scenario: check account reward points
    When    the user clicks the My Rewards button
    ...

Scenario: check order status
    When    the user clicks the Check Order button
    ...
```

> [!IMPORTANT]
> **A Background applies to *every* Scenario in the file — or it doesn't belong there.** If a precondition isn't shared by *all* Scenarios, keep that step inside the individual Scenario it applies to. Dropping it into the Background would silently inject it into scenarios that never needed it.

### 4.3 Rule

Added in version 6 of Cucumber, the **Rule** keyword indicates a specific **business rule or requirement** being addressed in the feature file. When a Feature tests a large collection of business rules, `Rule` groups the Scenarios that address each individual rule.

```gherkin
Feature: User Registration
    Users can register with the coffee house to track their purchase history and accumulate points

    Rule: Usernames must be unique
    Scenario: trying to register with a non-unique username fails
        Given   the user is on the registration page
        When    the user provides a non-unique username
        Then    the user should be alerted the name is already taken

    Rule: Usernames must include specific types of characters
    Scenario: trying to register with a username that does not include the required characters fails
        Given   the user is on the registration page
        When    the user provides a username without all the required characters
        Then    the user should be alerted the name is missing one or more required characters
```

### 4.4 Scenario vs Example

In Cucumber, the **Scenario** and **Example** keywords are **synonymous and interchangeable**. Like the step keywords they organize, choosing one over the other is a readability cue for the programmer; Cucumber views both as the same thing — an indicator of a new test. Use `Scenario` when all business rules are being adhered to, and `Example` when a specific rule is being broken (often paired with `Rule`).

```gherkin
Feature: User Registration
    Users can register with the coffee house to track their purchase history and accumulate points

    # Since all business rules are being adhered to, Scenario is a reasonable indicator to use
    Scenario: users can register with valid credentials
        Given   the user is on the registration page
        When    the user provides valid credentials
        Then    the user should be informed they registered successfully

    # Since the unique username rule is being broken, Rule and Example can be used to specify what is tested
    Rule: Usernames must be unique
    Example: trying to register with a non-unique username fails
        Given   the user is on the registration page
        When    the user provides a non-unique username
        Then    the user should be alerted the name is already taken

    # Since the specific character types rule is being broken, Rule and Example are again reasonable
    Rule: Usernames must include specific types of characters
    Example: trying to register with a username that does not include the required characters fails
        Given   the user is on the registration page
        When    the user provides a username without all the required characters
        Then    the user should be alerted the name is missing one or more required characters
```

> [!IMPORTANT]
> **Scenario and Example are the same keyword.** They mark an identical concept in the feature file. The distinction is purely semantic for the reader — `Example` reads better when you're demonstrating a rule being broken. Cucumber does not treat them differently.

### 4.5 Hooks

**Given** statements set up scenario starting conditions, but sometimes setup goes beyond what a scenario should describe. For a user to log in, their account must already exist in the system — that precondition isn't cleanly expressed as a `Given`, and stuffing it into every scenario hurts readability. Likewise, some actions depend on a scenario's *result* (e.g. screenshotting a web page when a step fails) and don't belong inside any single scenario. These concerns are handled by **Hooks** — methods Cucumber runs around your tests.

Cucumber hooks come in **three categories**:

| Hook Type | Scope | Typical Use |
| :--- | :--- | :--- |
| **Global** | Runs **once**, before or after *all* scenarios. | Expensive/static resource creation; logging done after the suite. |
| **Scenario** | Runs **once per scenario** (twice for two scenarios). | Set up / reset dynamic test data; post-failure actions like screenshots. |
| **Step** | Runs before or after each individual step. | Fine-grained stepping actions around every step. |

**Global hooks** are static and execute a single time on either side of the whole suite:

```java
// Note the methods are static
@BeforeAll
public static void beforeAll() {
    // Runs before all scenarios
}

@AfterAll
public static void afterAll() {
    // Runs after all scenarios
}
```

**Scenario hooks** are instance-scoped and run for each individual scenario. After hooks may accept a `Scenario` object to inspect values such as the scenario's status, the steps executed, and any error messages:

```java
// Note the methods are instance scoped
@Before
public void doSomethingBefore() {
    // performs one or more actions before each Scenario
}

@After
public void doSomethingAfter(Scenario scenario) {
    // performs one or more actions after each Scenario
}
```

**Step hooks** trigger actions before and after individual steps. Both the pre and post forms may accept a `Scenario` object:

```java
// These are also instance scoped
@BeforeStep
public void doSomethingBeforeStep(Scenario scenario) { }

@AfterStep
public void doSomethingAfterStep(Scenario scenario) { }
```

### 4.6 Tags

**Tags** are a way to organize and document feature files. The following Gherkin keywords support tagging: **Feature**, **Rule**, **Scenario**, **Scenario Outline**, and **Examples**.

Tags let you specify which resources to test, and they enable **conditional hooks** — a hook that triggers only for scenarios carrying a given tag:

```java
@After("@someTag")
public void doSomethingAfter(Scenario scenario) {
}
```

> [!IMPORTANT]
> **Tags are inherited.** A viable Gherkin resource inherits tags from its parent: tag a **Feature** `@registration` and every associated **Rule**, **Scenario**, **Scenario Outline**, and **Examples** inherits it. Likewise, tags on a **Scenario Outline** are inherited by its associated **Examples**. Account for inheritance when you tag — and when you filter by tags.

[↑ Back to Table of Contents](#table-of-contents)

***

*Gherkin describes the tests and Cucumber executes them, but running them at scale — with reports, runners, and a build — requires integrating Cucumber with established test and build frameworks.*

## 5. Cucumber Integrations

### 5.1 JUnit Integration

Cucumber works across multiple languages and, in some, runs well as a standalone framework. Running standalone in Java is possible but not ideal — frameworks like JUnit and TestNG are better suited to *drive* the testing process with Cucumber along for the ride. If you need Cucumber alone, a `Main` class exists as an entry point, but it takes substantial setup that another test framework manages more easily.

Cucumber and JUnit pair well: JUnit provides robust integrations with third-party software, and Cucumber provides test execution driven by feature files and step implementations. The dependency you need depends on your JUnit version — JUnit 4 uses `cucumber-junit`, JUnit 5 uses `cucumber-junit-platform-engine`. The examples here use JUnit 5:

```xml
<!-- JUnit 5 -->
<dependency>
    <groupId>io.cucumber</groupId>
    <artifactId>cucumber-junit-platform-engine</artifactId>
    <version>${cucumber.version}</version>
    <scope>test</scope>
</dependency>
```

With the dependencies in place, you create a **test runner**, where shared test resources can be configured:

```java
package com.example;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

/*
    With JUnit 5, Cucumber is exposed as a JUnit Platform engine rather than a @RunWith runner, so there is
    no @CucumberOptions annotation. Feature selection and configuration move onto a @Suite class: this suite
    includes only the "cucumber" engine, selects the feature files as a classpath resource, and points the
    glue (step implementation) package through a configuration parameter.
 */

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/location/here")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "package.path.to.steps")
public class CucumberTestRunner {
}
```

Any resources your steps need can be created in the test runner, and when you're ready to execute your tests you target the runner.

### 5.2 Test Reports

Cucumber ships several built-in plugins for generating results. Two useful ones are **pretty** and **html**:

| Plugin | What It Produces | Best For |
| :--- | :--- | :--- |
| **pretty** | An easier-to-read report in the CLI. | Intermittent or one-off tests. |
| **html** | An HTML test report at a location you specify. | Durable, shareable result artifacts. |

```java
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

/*
    On a JUnit 5 @Suite there is no @CucumberOptions — plugins are configured through the
    PLUGIN_PROPERTY_NAME parameter (comma-separated), shown stripped to the relevant annotation.
 */
@ConfigurationParameter(
    key = PLUGIN_PROPERTY_NAME,
    value = "pretty, html:path/to/report.html"
)
public class CucumberTestRunner {
}
```

### 5.3 Maven Integration

Maven offers many plugins that leverage Cucumber test results for execution, reporting, and publication. Three work together:

* The **Maven Surefire Plugin** controls JUnit tests and, when JUnit drives your Cucumber tests, executes them via the `test` command.
* The **Maven Surefire Report Plugin** gives fine-grained control over publishing test reports. By default it looks in the `surefire-reports` directory, but you can specify other directories. Versions 2.8 and newer require the Maven Site Plugin to function.
* The **Maven Site Plugin** generates web content for publishing project details, including test results produced by the Surefire Plugin.

Together these three plugins enable the execution of tests, the generation of detailed reports, and the publication of results in a user-friendly format.

```xml
<!--
    The Maven Site Plugin goes in the build section of your POM
 -->
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-site-plugin</artifactId>
    <version>3.12.1</version>
</plugin>

<!--
    The Maven Surefire Plugin goes in the build section of your POM

    the plugin has a large number of configuration options to facilitate test execution; the example below
    tells Surefire to only execute tests in the class TestSuite
 -->
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-surefire-plugin</artifactId>
    <version>3.2.1</version>
    <configuration>
        <includes>
            <include>com.revature.example.TestSuite</include>
        </includes>
    </configuration>
</plugin>

<!--
    The Maven Surefire Report Plugin goes in the reporting section of your POM; the example below shows how
    you can specify the location of test results that need to be published. The name of the report can
    also be configured, as seen below
 -->
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-surefire-report-plugin</artifactId>
    <version>3.0.0-M5</version>
    <configuration>
        <reportsDirectories>
            <reportsDirectory>target/surefire-reports</reportsDirectory>
            <reportsDirectory>path/to/reports</reportsDirectory>
        </reportsDirectories>
        <outputName>TestReportName</outputName>
    </configuration>
</plugin>
```

[↑ Back to Table of Contents](#table-of-contents)
