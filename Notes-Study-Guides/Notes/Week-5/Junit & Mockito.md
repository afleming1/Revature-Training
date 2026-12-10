# JUnit & Mockito

## Table of Contents

* [1. High-Level Overview](#1-high-level-overview)
* [2. Unit Testing in Context](#2-unit-testing-in-context)
    * [2.1 What Unit Testing Is](#21-what-unit-testing-is)
    * [2.2 Test Driven Development](#22-test-driven-development)
    * [2.3 Regression Testing](#23-regression-testing)
    * [2.4 Retesting](#24-retesting)
    * [2.5 Typical Defects Found by Unit Tests](#25-typical-defects-found-by-unit-tests)
* [3. JUnit 5 Foundations (Jupiter)](#3-junit-5-foundations-jupiter)
    * [3.1 Framework Overview](#31-framework-overview)
    * [3.2 Validating Functionality](#32-validating-functionality)
    * [3.3 Testing Exceptions](#33-testing-exceptions)
    * [3.4 Setup & Teardown](#34-setup--teardown)
    * [3.5 Disabling Tests](#35-disabling-tests)
* [4. Data-Driven & Structured Tests](#4-data-driven--structured-tests)
    * [4.1 Parameterized Tests](#41-parameterized-tests)
    * [4.2 Test Suites](#42-test-suites)
* [5. Mockito](#5-mockito)
    * [5.1 Mock vs Stub](#51-mock-vs-stub)
    * [5.2 Mocking Classes](#52-mocking-classes)
    * [5.3 Stubbing Methods](#53-stubbing-methods)
    * [5.4 Verifying Method Calls](#54-verifying-method-calls)

***

## 1. High-Level Overview

**Unit testing** is a development process where the **individual components** of a program are tested in **isolation** to confirm they function correctly. Testers focus on the smallest units of code — typically individual methods — to identify and fix defects. Ideally, unit testing begins early in the development cycle, so defects surface while they are cheapest to correct.

A unit test is driven by a test framework such as **JUnit**, and — when the unit under test depends on other objects — a mocking framework such as **Mockito** to isolate the unit. This guide covers the concepts first, then JUnit 5 (Jupiter), then Mockito.

[↑ Back to Table of Contents](#table-of-contents)

***

*Unit tests aren't written in a vacuum — they serve larger strategies that dictate when and why we test. The next section positions unit testing inside those strategies.*

## 2. Unit Testing in Context

### 2.1 What Unit Testing Is

**Unit testing** validates that a single unit of code (a class, method, or function) computes the correct result for a given input, in isolation from the rest of the system. Because each test executes directly against the code in question, unit tests give **high-precision defect detection** — when one fails, you usually know exactly which component and behavior is at fault.

### 2.2 Test Driven Development

One powerful use of unit tests is the development strategy **Test Driven Development (TDD)**. Under TDD, the **tests are written first**, then the implementation is written to make them pass. The benefit is the guidance those initial tests provide: developers have a clear, concrete goal — make the code pass the test cases — rather than a fuzzy feature to build.

The design flow has **three primary steps**:

1. **Create tests** — write failing tests that describe the desired behavior.
2. **Write code to pass the tests** — implement just enough to make them green.
3. **Refactor** — clean up the code while keeping the tests green.

```mermaid
graph LR
    WRITE[1. Write a failing test] --> RED[Run: it fails]
    RED --> CODE[2. Write code to pass]
    CODE --> GREEN[Run: it passes]
    GREEN --> REFACTOR[3. Refactor]
    REFACTOR --> WRITE
```

| Phase | What Happens |
| :--- | :--- |
| **Write a failing test** | Captures the desired behavior; it fails because the feature doesn't exist yet. |
| **Write code to pass** | Minimal implementation that satisfies the test. |
| **Refactor** | Improve structure without changing behavior; tests stay green. |

TDD also keeps the **testing and development teams on the same page**: testers make sure the core requirements are covered by test cases, and developers write code to accommodate those requirements.

### 2.3 Regression Testing

Another use for unit tests is **Regression Testing**. As development continues, **new features interact with old features**, and sometimes require the old features to be augmented. With a robust test suite it is simple to re-run the tests to quickly check that new code has **not broken old functionality** — validating that all requirements are still being met. If previously passing tests fail, some new functionality has introduced a defect that needs to be addressed.

### 2.4 Retesting

**Retesting** is similar to regression testing but different in context:

| Testing | When You Run It | What You're Looking For |
| :--- | :--- | :--- |
| **Regression** | After **new code is added**. | That the new code did **not break previously working code**. |
| **Retesting** | After **fixes are made** to known defects. | That the previously discovered defects are now **fixed**. |

This distinction shapes how you approach any failures:

* Defects revealed by **Regression Testing** are likely **novel** — new code introduced them — and usually need investigation to determine severity and priority.
* Defects revealed by **Retesting** are **previously discovered** and likely already categorized.

> [!NOTE]
> Unit tests are not the *only* testing level that can support regression and retesting — but because they run directly on the code in question, they offer a **higher level of precision** in defect detection than other levels when they're included.

### 2.5 Typical Defects Found by Unit Tests

Because unit tests execute directly on the code in question, they are particularly effective at surfacing defects from **common developer errors**:

* **Flow control failures** — the sequence of operations doesn't proceed as intended.
* **Improper logic** — incorrect outcomes from flawed conditional or branch logic.
* **Wrong variables** — using an unintended variable leads to unexpected behavior.
* **Malformed environment variables** — a broken configuration can disrupt the application.
* **Incorrectly configured properties** — misconfigured settings that only trip up at runtime.

[↑ Back to Table of Contents](#table-of-contents)

***

*With the strategy established, we turn to the practical side: the test framework itself. JUnit has evolved significantly between versions 4 and 5, so the framework section uses modern JUnit 5 (Jupiter) throughout.*

## 3. JUnit 5 Foundations (Jupiter)

### 3.1 Framework Overview

**JUnit** is a widely used testing framework for enterprise applications, supporting tests at all levels of your back-end systems. It uses **annotations** to manage the testing process, improving efficiency and readability. JUnit integrates well with **Maven** for build and test management, and works harmoniously with specialized testing frameworks — **Cucumber** for Behavior Driven Development, **REST Assured** for RESTful web services, and **Mockito** for mocking in unit tests.

> [!NOTE]
> **JUnit 5 is built on the JUnit Platform.** To use it, depend on `junit-jupiter` (the Jupiter test engine and API). Parameterized tests and suites add `junit-jupiter-params` and `junit-platform-suite`; for Mockito integration, `mockito-junit-jupiter` supplies `@ExtendWith(MockitoExtension.class)`.

### 3.2 Validating Functionality

In its simplest form, JUnit treats a method annotated with **`@Test`** as a test case:

```java
import org.junit.jupiter.api.Test;

@Test
void myTest() {
    // testable code goes here
}
```

By default, a JUnit test **passes if the test method throws no unhandled exception** — so the example above, which does nothing, would be reported as passing. Test methods should wrap the actual method being tested, invoking it under a variety of situations depending on the testing being done:

```java
public static String greeting(String name) {
    return "Hello " + name;
}
```

```java
@Test
void myTest() {
    greeting("Horus"); // no exception will be thrown, so the test is considered to pass
}
```

No exception being thrown does **not** by itself validate that a method works as intended — you must typically check the **returned value**. JUnit provides the **`Assertions`** class (JUnit 5) to validate results:

```java
import org.junit.jupiter.api.Assertions;

@Test
void myTest() {
    String result = greeting("Horus");
    // expected value is the first argument, actual value the second
    Assertions.assertEquals("Hello Horus", result); // if not equal, an error is thrown, failing the test
}
```

> [!IMPORTANT]
> **`assertEquals` argument order matters.** The **expected** value comes first, the **actual** value second. Swap them and a failure still fails the test — but the failure message points at the wrong value, which is confusing to whoever reads the report.

When writing tests, prefer to **validate a single result** per test method. For more complex methods that isn't always feasible, but it's a good goal to keep the content being tested focused.

### 3.3 Testing Exceptions

Sometimes a correct method must **throw an unhandled exception** when given bad input — and JUnit can test exactly that. A **try/catch** block can validate the exception's content; in that case the `fail()` assertion should sit at the end of the `try` block so an error is thrown if the expected exception never appears:

```java
@Test
void exceptionTesting() {
    try {
        new ArrayList<Integer>().add(1, 1);
        fail("this should not happen");
    } catch (IndexOutOfBoundsException e) {
        assertEquals("Index: 1, Size: 0", e.getMessage());
    }
}
```

A less cumbersome way is the **`assertThrows`** method. It takes two arguments — the expected exception type and a lambda expected to trigger it. If the expected exception is thrown, it is returned (so it can be saved and further validated):

```java
@Test
void exceptionTestingWithLambda() {
    IndexOutOfBoundsException e = assertThrows(IndexOutOfBoundsException.class, () -> {
        new ArrayList<Integer>().add(1, 1);
    });
    assertEquals("Index: 1, Size: 0", e.getMessage());
}
```

### 3.4 Setup & Teardown

Resources under test, and the data they use, must be **initialized** before tests can produce meaningful results. JUnit provides annotations for both one-time and per-test setup/teardown — the names changed between JUnit 4 and JUnit 5:

| JUnit 4 | JUnit 5 (this guide) | Runs |
| :--- | :--- | :--- |
| `@BeforeClass` | **@BeforeAll** | Once, before any tests (static method). |
| `@Before` | **@BeforeEach** | Before each test case. |
| `@After` | **@AfterEach** | After each test case. |
| `@AfterClass` | **@AfterAll** | Once, after all tests (static method). |

**@BeforeAll / @AfterAll** execute a single time around all tests. They're meant for complex, one-time operations that prepare the test environment, or for setting up **static resources shared between tests**. Even so, when possible keep tests as independent of one another as you can:

```java
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;

// Note the methods are static
@BeforeAll
static void oneTimeSetup() {
    // one time setup goes here
}

@AfterAll
static void oneTimeTearDown() {
    // one time tear down goes here
}
```

For **repeat setup/teardown**, **@BeforeEach / @AfterEach** run before and after each test case — useful for initializing test objects and test data:

```java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

@BeforeEach
void setup() {
    // setup actions go in here
}

@AfterEach
void tearDown() {
    // tear down actions go in here
}
```

Classes **inherit** these lifecycle methods from parent classes. Unless overridden, JUnit executes the **parent's** methods first, then the child class's.

### 3.5 Disabling Tests

Teams often need test cases to *exist* but not execute alongside the rest of the suite — refactoring isn't finished, tests are broken, or a feature change has made some tests obsolete. In JUnit 4 a test was ignored with **`@Ignore`**; in JUnit 5 the equivalent is **`@Disabled`**, which also accepts a String message explaining *why* the test is disabled:

```java
import org.junit.jupiter.api.Disabled;

@Disabled("refactoring of this test is not finished")
@Test
void notReadyYetTest() {
    // ...
}
```

If **every** test in a class should be skipped, annotate the class instead — all contained tests are then disabled.

[↑ Back to Table of Contents](#table-of-contents)

***

*Many tests aren't one-off — they repeat with different data, or group into runs with their siblings. JUnit 5 covers both with two mechanisms that replaced JUnit 4's runner-based approach.*

## 4. Data-Driven & Structured Tests

### 4.1 Parameterized Tests

When a test must be executed multiple times with **different data**, JUnit 5 uses **`@ParameterizedTest`**. Unlike JUnit 4 (which required `@RunWith(Parameterized.class)` plus `@Parameter`/`@Parameters` fields), a JUnit 5 parameterized test declares its inputs directly as **method arguments**, fed by a **source** annotation.

The JUnit-4-to-JUnit-5 change at a glance:

| JUnit 4 | JUnit 5 |
| :--- | :--- |
| `@RunWith(Parameterized.class)` | `@ParameterizedTest` |
| `@Parameters` static method returning data | A source annotation (`@ValueSource`, `@MethodSource`, `@CsvSource`, ...) |
| `@Parameter` fields mapped to positions | Method parameters in the test signature |

**`@CsvSource`** is the most direct fit: each string is one row, comma-separated columns map left-to-right onto the method's parameters:

```java
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ParameterizedTest
@CsvSource({
    "10,true",
    "9,false"
})
void isEvenPositiveAndNegative(int number, boolean isEven) {
    assertEquals(isEven, number % 2 == 0);
}
```

Each row is a separate invocation — the test above runs **twice**, once with `(10, true)` and once with `(9, false)`. With three rows there would be three runs, and so on.

This is ideal for **data-driven testing**: test data can live in an external source, and JUnit loads it at run time to decide how many times to run the test.

> [!NOTE]
> **Other sources are available.** **`@ValueSource`** feeds a single argument from simple values; **`@MethodSource`** points at a factory method returning the data stream (the closest modern analog to JUnit 4's `@Parameters`); **`@CsvSource`** keeps multi-column, inline tabular data readable. Choose the one that matches where your data lives.

### 4.2 Test Suites

Test classes can be organized into **Suite** classes to execute related test cases in groups. Where JUnit 4 used `@RunWith(Suite.class)` + `@Suite.SuiteClasses`, JUnit 5 uses the **JUnit Platform Suite API** — the same `@Suite` style used for the Cucumber test runner in the BDD notes:

```java
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SelectClasses;

@Suite
@SelectClasses({
    TestSuiteOne.class,
    TestSuiteTwo.class
})
public class TestSuite {
}
```

| JUnit 4 | JUnit 5 |
| :--- | :--- |
| `@RunWith(Suite.class)` | `@Suite` |
| `@Suite.SuiteClasses({...})` | `@SelectClasses({...})` |

> [!NOTE]
> The classes listed in `@SelectClasses` have their tests executed whenever the suite is referenced for testing — whether by JUnit through your IDE or by Maven during a build phase. Suites need the `junit-platform-suite` dependency on the classpath.

> [!WARNING]
> **Suites don't prevent double execution — a class that's both a top-level test class *and* suite-selected runs twice.** JUnit makes no attempt to deduplicate: discoveries that match both the suite and its member classes (e.g. an IDE "run all tests in package", or Surefire's default `*Test`/`*Tests` scan picking up the suite *and* the members) execute each member once directly and once through the suite. To avoid it, run the suite **or** the members, not both — when using suites, restrict execution to the suite class(es) so the members aren't also matched at the top level.

Organizing and targeting tests with suites keeps test and build scripts leaner and easier to read.

[↑ Back to Table of Contents](#table-of-contents)

***

*Real applications rarely let you test a unit in perfect isolation — classes call into dependencies. That's where Mockito steps in to manufacture controlled stand-ins.*

## 5. Mockito

### 5.1 Mock vs Stub

Sometimes an application's structure does not allow easy unit testing. Consider a web application with an **API** layer, a **service** layer, and a **repository** layer — each layer needs data that another layer has produced:

```mermaid
graph TD
    A[API Layer] --> B[Service Layer]
    B --> C[Repository Layer]
    C --> DB[(Database)]
```

| Component | Role |
| :--- | :--- |
| **API Layer** | Exposes endpoints; calls the service. |
| **Service Layer** | Applies business logic; calls the repository. |
| **Repository Layer** | Persists and retrieves data from the database. |

This inter-dependence is not conducive to unit testing (though it is great for **integration** testing). To unit-test these integrated resources you use **Mock** objects and **Stub** methods:

* **Mock** — an object with the resources to call **stubs** and **verify interactions** with the object being mocked.
* **Stub** — code (usually methods) that returns **predefined results**.

> [!IMPORTANT]
> **Mocks and stubs aren't the same thing.** A *stub* just supplies canned return values so the code under test has something to work with; a *mock* also **records and verifies how it was used** — how many times, with what arguments. Mockito objects are mocks that can do both, which is why the framework supports both stubbing and verification.

The testing framework **Mockito** provides the capability to create **mock** objects and stub behaviors for them.

### 5.2 Mocking Classes

Mock objects give testers **fine-tuned control** over behavior during testing: pre-determining return values, checking the flow of code execution, and even changing the expected results of methods on the mock. To create a mock, Mockito's **`mock`** method initializes the object, which is then provided to the resource that needs it:

```java
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mockito;

private Dependency dependency;
private Testable testable;

@BeforeEach
void setup() {
    dependency = Mockito.mock(Dependency.class);
    testable = new Testable(dependency);
}
```

Mockito also supports **annotations** to initialize resources — both mocks and the real testable. Mockito attempts **constructor injection** first, then **property setter injection**, and finally **field injection** if the others don't apply:

```java
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;

@Mock
private Dependency dependency;
@InjectMocks
private Testable testable;

@BeforeEach
void setup() {
    MockitoAnnotations.openMocks(this);
}
```

Mockito also supports **partially mocking** objects by creating a **spy**. A spy supports the same execution-path and stubbing operations as a mock, but it can also call its **real methods**:

| Kind | Stubs? | Verifies calls? | Calls real methods? |
| :--- | :--- | :--- | :--- |
| **Mock** | Yes | Yes | No |
| **Spy** | Yes | Yes | Yes, when not stubbed |

### 5.3 Stubbing Methods

Mockito follows a **when/then** pattern for creating stubs from mock objects:

```java
Mockito.when(mockObject.method(args)).thenReturn(value);
```

The **`when`** method takes a mock object and the method/arguments to be stubbed. Critically, the **arguments are tracked**: if you call the method with *different* arguments, you will not get your stubbed value back:

```java
Mockito.when(mockObject.method(args)).thenReturn(something);
mockObject.method(other); // does NOT return "something" — returns the default for the method's return type
```

> [!WARNING]
> **Stubs are argument-sensitive.** A stub only answers for the exact arguments it was configured with. Call the same method with different arguments and Mockito returns the *default value* for the return type (e.g. `0`, `false`, `null`), not your stub — a common source of surprising test failures.

**`thenReturn`** declares what value the stub returns when called. The real method body is **never invoked** — Mockito returns the value you dictated, without the method even needing to be implemented. It's good practice to return realistic values from stubs to best simulate the application's expected behavior:

```java
Mockito.when(greeter.greet("Ted")).thenReturn("Hello Ted");     // good use of a stub
Mockito.when(greeter.greet("Ted")).thenReturn("Hello world");   // poor use of a stub
```

Once all methods a dependency will call are stubbed, the method under test can be invoked in the test, and any results can be attributed to the test object itself — not its dependencies.

**Stubbing exceptions** follows the same shape, swapping `thenReturn` for **`thenThrow`**:

```java
Mockito.when(greeter.greet("Horus")).thenThrow(new RuntimeException("No greeting for traitors!"));
```

| Then Clause | Stubs What |
| :--- | :--- |
| `thenReturn(value)` | A normal return value. |
| `thenThrow(exception)` | A thrown exception. |

### 5.4 Verifying Method Calls

Validating a method isn't only about the end result — the **path to the result** can be just as important to verify. For instance, valid user input doesn't mean the data shouldn't be validated; it's unreasonable to assume users always supply data that meets every requirement. To confirm methods perform the proper checks (and the execution path is correct), Mockito provides **`verify`**:

```java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

private Main main;

@BeforeEach
void setup() {
    main = Mockito.mock(Main.class);
}

@Test
void checkMultipleExecutions() {
    Mockito.when(main.addContent(5, 5)).thenReturn(10);
    main.addContent(5, 5);
    main.addContent(5, 5);
    // checks that "addContent" was called with 5 and 5 exactly two times
    Mockito.verify(main, Mockito.times(2)).addContent(5, 5);
    // checks that it was called at least one time
    Mockito.verify(main, Mockito.atLeast(1)).addContent(5, 5);
    // checks that it was called no more than two times
    Mockito.verify(main, Mockito.atMost(2)).addContent(5, 5);
}
```

| Verification Mode | Meaning |
| :--- | :--- |
| `times(n)` | Called exactly `n` times. |
| `atLeast(n)` | Called at least `n` times. |
| `atMost(n)` | Called no more than `n` times. |

> [!TIP]
> **JUnit 5 + Mockito.** Beyond manual `MockitoAnnotations.openMocks(this)`, the `mockito-junit-jupiter` dependency provides `@ExtendWith(MockitoExtension.class)`. Annotating the test class with it initializes `@Mock` / `@InjectMocks` fields automatically, so you can drop the manual `@BeforeEach` openMocks call.

[↑ Back to Table of Contents](#table-of-contents)
