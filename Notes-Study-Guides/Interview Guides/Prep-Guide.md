# SDET Interview Prep Guide

> Cheat-sheet study aid built from what candidates actually remember being asked across two cohorts of real interviews. Each section covers a high-frequency topic in digest form: what to know, the likely follow-up trap, and a one-line solid answer.
>
> **Legend:** NOTE callout = good to know · IMPORTANT callout = top conflation trap · WARNING callout = **the panel asks this but it was NOT in the bootcamp — know it anyway.** These are the score-setters.

## Table of Contents

1. [Selenium & Web Automation](#1-selenium--web-automation)
2. [Cucumber & BDD](#2-cucumber--bdd)
3. [Java & OOP](#3-java--oop)
4. [SQL & Databases](#4-sql--databases)
5. [API Testing](#5-api-testing)
6. [Testing Concepts & QA Theory](#6-testing-concepts--qa-theory)
7. [Build Tools, CI/CD & Frameworks](#7-build-tools-cicd--frameworks)
8. [Project & Behavioral](#8-project--behavioral)

---

## 1. Selenium & Web Automation

The single biggest cluster in both cohorts. Nearly every candidate was asked how to *locate* elements and the difference between big Selenium concepts.

### Locating elements
- **`findElement()`** — returns the *first* matching element; throws `NoSuchElementException` if none.
- **`findElements()`** — returns a `List<WebElement>` of *all* matches; returns an **empty list** (no throw) if none.
- **Selectors:** CSS selectors, and **XPath** — either written by hand or generated via the browser's dev tools (right-click → Inspect → Copy → Copy XPath). Be ready to say you do both.
- Asked on a live page: "how would you locate the web elements on this webpage?" — walk through opening DevTools and choosing the right locator.

### Waits (the `Thread.sleep()` trap)
`Thread.sleep()` forces a fixed pause — it's slow, fragile, and polls nothing. Never use it as a wait.
- **Implicit wait:** applies globally to every `findElement`; waits up to N seconds for an element to appear. Set once.
- **Explicit wait (WebDriverWait + ExpectedConditions):** waits for a specific condition on a specific element. Preferred — it's purpose-built and fails fast with a clear timeout.

> [!WARNING]
> Asked verbatim more than once: "what are the **2 ways** to tell Selenium to wait besides `Thread.sleep()`?" → implicit and explicit. Candidates who only knew `Thread.sleep()` lost this.

### Session lifecycle
- **`.close()`** — closes only the *current* browser window/tab, keeps the WebDriver session alive.
- **`.quit()`** — closes *all* windows and ends the WebDriver session. Almost always the right teardown.
- **Multiple windows/tabs** — switch between them with `driver.getWindowHandles()` (get the set of handles) and `driver.switchTo().window(handleName)`.

### Screenshots
- **Selenium:** cast the driver to `TakesScreenshot` then `getScreenshotAs(OutputType.FILE)` (or `.getScreenshotAs(new FileOutputStream(...))` to save to disk). Example:
  ```java
  File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
  FileUtils.copyFile(src, new File("target/screenshot.png"));
  ```
- **Playwright:** `page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("shot.png")))`.
- Note Playwright itself appeared as a tool — the panel knows it, even though the cohort trained Selenium only.

### Common drill (asked as a notepad/share-screen exercise)
"Write a WebDriver + Java script to select the third option from this dropdown." Shape your answer like:
```java
WebDriver driver = new ChromeDriver();
WebElement dropdown = driver.findElement(By.id("myDropdown"));
// select 3rd option (0-indexed) via index
new Select(dropdown).selectByIndex(2);
```

---

## 2. Cucumber & BDD

BDD/Cucumber is the automation layer the panel pairs with every Selenium question.

- **Feature file:** a `.feature` file written in Gherkin, describing behavior in Given/When/Then. It's the plain-English specification that Selenium step definitions execute.
- **Given / When / Then:**
  - **Given** — preconditions / setup state.
  - **When** — the action / event.
  - **Then** — the expected outcome / assertion.
  - (Commonly plus **And / But** to chain multiple steps of the same kind.)
- **Scenario vs Scenario Outline:** a *Scenario* is one fixed concrete example; a *Scenario Outline* is a template run multiple times, once per row in an **Examples** table (data-driven — often fed from an Excel sheet, which the panel asks about).

- **2 ways of using variables in Cucumber:** (1) placeholders in the Gherkin step matched by regex/cucumber-expressions in the step-definition method parameter; (2) shared dependency-injection context classes (`@ScenarioScope`) that carry data between steps. The first is what they most often mean.
- **Linking Cucumber to test suites:** via a runner class (JUnit 5 `@Suite`/`@IncludeEngines("cucumber")` or JUnit 4 `@RunWith(Cucumber.class)` + `@CucumberOptions(features=..., glue=..., tags=...)` using `@tags` to select scenarios to run).

---

## 3. Java & OOP

Java is the language the whole stack is written in; OOP questions merge with "how did you use it in your project" almost every time.

### OOP pillars
- **Encapsulation:** bundle data + methods; hide state behind `private` fields with `public` getters/setters. Protects invariants.
- **Polymorphism** — the panel's favorite, often as a *write-code-and-explain* challenge ("show how your code demonstrates polymorphism"):
  - **Compile-time (overloading):** same method name, different parameter lists in the same class.
  - **Runtime (overriding / inheritance):** a subclass redefines a method; the *actual object's* version runs, decided at runtime. This is polymorphism *with inheritance*.
- **Abstract class vs interface — which keyword:**
  - Extend an abstract class → **`extends`**.
  - Use an interface → **`implements`**.
- **`final` vs `finally` vs `finalize`:** `final` = constant/no-override/no-subclass · `finally` = always-run block in try/catch · `finalize` = deprecated cleanup hook before GC. Classic lookalike trap.
- **`static`:** member belongs to the class, not an instance; shared; callable without an object.

### Collections
- **Set vs List:** List is ordered + allows duplicates; Set is unordered + unique (no duplicates).
- **HashMap vs ArrayList:** Map stores key→value pairs, look up by key (O(1) average); List stores values by index. "Are they the same thing?" — no; different data structures for different jobs.
- **HashMap internals:** keys rely on `hashCode()` + `equals()`; average O(1) for get/put, degrades to O(n) on hash collisions / poor `hashCode`.
- **`ConcurrentModificationException`:** thrown when you modify a collection while iterating it; avoid with `ConcurrentHashMap`/iterator-safe removal or `CopyOnWriteArrayList`.

> [!WARNING]
> Candidates repeatedly reported **Java challenges beyond the scope of training** — the panel asks harder Java than the cohort reached. If you only drilled the bootcamp, expect to be tested past it here.

---

## 4. SQL & Databases

Asked in nearly every interview; frequently as a notepad coding challenge.

### Sublanguages (the DDL/DML cut)
- **DDL** (Data Definition Language) — structures: `CREATE`, `ALTER`, `DROP`, `TRUNCATE`. Auto-commits.
- **DML** (Data Manipulation Language) — data: `SELECT`, `INSERT`, `UPDATE`, `DELETE`.
- (Also DCL/TCL: `GRANT`/`REVOKE`, `COMMIT`/`ROLLBACK` — bonus points to name.)

### delete vs truncate vs drop
| Command | What it does | Can you `WHERE`-filter? | Reversible? |
| :--- | :--- | :--- | :--- |
| `DELETE` | Removes rows that match a condition | Yes | Yes, with `COMMIT`/transaction or via log |
| `TRUNCATE` | Removes **all** rows, resets identity, fast | No | No |
| `DROP` | Removes the **entire table** (structure + data) | No | No |

### Joins
- **INNER JOIN:** only matching rows from both sides.
- **LEFT JOIN:** all rows from the left table + matches from the right (nulls where no match).
- **RIGHT / FULL OUTER / CROSS:** right-preserving / both-preserving / every-pair (careful — Cartesian product).
- Trap: filter on the *right* table inside a `LEFT JOIN`'s `WHERE` and the non-matching rows disappear — move the condition into the `ON` clause instead.

### COUNT(*) vs COUNT(1)
> [!WARNING]
> Asked in the historic batch; a neat gotcha.
> - Both count *rows*. `COUNT(*)` counts all rows including NULLs; `COUNT(1)` mimics counting a constant so it also counts rows (every row has a "1"). For row-counting they're effectively equivalent; `COUNT(column)` is the one that *ignores NULLs*.

### Coding challenges (asked live, in notepad/chat)
- **Duplicate emails from a user table** — standard:
  ```sql
  SELECT email, COUNT(*) AS cnt
  FROM users
  GROUP BY email
  HAVING COUNT(*) > 1;
  ```
- **User with the second-highest income:**
  ```sql
  SELECT * FROM users
  ORDER BY income DESC
  LIMIT 1 OFFSET 1;
  ```
  or a subquery/`ROW_NUMBER()` variant depending on the flavor (MySQL `LIMIT/OFFSET`, SQL Server `ROW_NUMBER()`).

> [!NOTE]
> Some candidates got the table schema asked only in the abstract ("write an inner join with no table given") — say what data you're assuming and write a clear, minimal example.

---

## 5. API Testing

Postman and RestAssured dominate, with REST fundamentals behind them.

- **Postman AND RestAssured "how do they work":** Postman is the GUI tool to hand-craft, save, and send HTTP requests and inspect responses. RestAssured is a Java library for writing the same requests as code/assertions in tests.
- **`GET` vs `POST`:** GET retrieves a resource (params in URL/query, idempotent, no side effects); POST submits data (in the request body, creates/processes, not idempotent). Also worth naming `PUT` (replace/update), `PATCH` (partial update), `DELETE`.
- **Status codes you know:** 2xx success — `200 OK`, `201 Created`; 3xx redirect — `301/302`; 4xx client error — `400 Bad Request`, `401 Unauthorized`, `403 Forbidden`, `404 Not Found`, `429 Too Many Requests`; 5xx server error — `500 Internal Server Error`, `502 Bad Gateway`, `503 Service Unavailable`.
- **"Source of truth for API testing"** — the API contract/spec (OpenAPI/Swagger) and/or the endpoint documentation is the reference the tests assert against.

---

## 6. Testing Concepts & QA Theory

The theory layer that never goes away — and the smoke/sanity/regression family is the most-asked distinction in the whole file.

### Smoke vs sanity vs regression
| Type | Purpose | Scope & speed |
| :--- | :--- | :--- |
| **Smoke** | Quick sanity of the *whole build* after a deploy — "is it even runnable?" | Broad, shallow, fast |
| **Sanity** | Narrow, targeted check that a *specific* change/addition works after the build | Focused on one feature |
| **Regression** | Re-run existing tests to confirm new changes didn't *break what already worked* | Broad, deep |

> [!IMPORTANT]
> They ask smoke-vs-sanity **and** smoke-vs-regression **and** regression-vs-sanity across different interviews. Have all three pairings crisp. The cleanest angle: regression = "did we break the past?", sanity = "is this fix okay?", smoke = "is the build alive?"

### Levels vs types (a real distinction)
- **Levels of testing:** unit → integration → system → acceptance. (Asked literally: "What are the levels of testing?")
- **Types of testing:** functional / non-functional (performance, security, usability), manual vs automated, black-box vs white-box, smoke/sanity/regression, etc. Don't confuse levels with types.

### Other theory terms asked
- **Testing pyramid** (unit base → service/API middle → UI/E2E tip): most tests at the unit layer, fewest at the UI layer.
- **Black-box testing:** testing behavior from the outside without any knowledge of internal code/implementation.
- **Test basis:** the documented source test cases are derived from — requirements, specs, risk, code. Ask "what is the test basis?" early in the cycle.
- **Defect Life Cycle.** Walk every step and *who owns it*: New/Open → Assigned → In Progress → Fixed → Retest/Verification → Closed, with branches for Rejected, Deferred, Reopened. Follow-up they added: **"what happens after a defect is fixed?"** → it moves to retest/verification (and potentially regression), and is closed only when verification passes.
- **STLC phases** (Software Testing Life Cycle): Requirement Analysis → Test Planning → Test Case Design/Development → Environment Setup → Test Execution → Defect Logging → Test Closure/Reporting.

---

## 7. Build Tools, CI/CD & Frameworks

- **Maven:** build/project-management tool for Java — dependencies, compilation, packaging (JAR/WAR), and running tests. "Why use it?" → dependency management + reproducible builds.
- **CI/CD:** Continuous Integration = automatically build + test every commit/push (catches breaks early); Continuous Delivery/Deployment = automatically ship to staging/production. **Jenkins** is the tool most named (stages, jobs, running test suites on a schedule/trigger).
- **TestNG vs JUnit:** both are Java test frameworks with annotations (`@Test`), assertion libs, data providers, parallel execution. Be ready to say which one the project used.

> [!WARNING]
> **Hard vs soft assertions (JUnit/TestNG)** was asked and not covered by training. Hard assertion = fail and stop the test immediately; soft assertion (**`SoftAssertions`/`SoftAssert` in TestNG, `assertSoftly` in AssertJ**) = record all failures and report them at the end. This is the "collect all failures, don't bail early" case.

---

## 8. Project & Behavioral

Every panel asks about your project — often assuming *you built it*, even if it was a guided/cohort project. Correct that gently and then own your testing role.

### Mobile blocks for every "tell me about your project"
- **Introduce yourself + your role** in the project — own one responsibility (e.g., "I owned the login-page coverage").
- **How did you plan your test cases?** — trace to requirements, use a decision table/boundary/equivalence partitioning, prioritize by risk, then implement in Cucumber. (Mention boundary analysis: the money-deposit question "minimum 500, maximum 10000" is exactly boundary testing — test at 500 and 10000 and just above/below.)
- **Entities/data model:** be ready to explain the entities and how they relate (the panel asked how "the different entities were set up") — know your schema.
- **How did you use Java / Selenium / Cucumber in the project?** — tie each tool to a concrete task, not a buzzword list.
- **Verify your work:** say what tests/checks you ran (unit, integration, UI) and what they caught.

### Frame with STAR
Situation → Task → Action → Result, ~2–3 minutes, one quantified outcome. For follow-ups: one technical decision and the alternatives you rejected; the **hardest bug** and how you found root cause; how frontend/backend or app/DB stayed in sync.

> [!IMPORTANT]
> If the panel assumes you wrote the app code and you didn't, say plainly: "My role was test engineering — I planned and automated test cases; I read/understood the code but did not author the application." One candidate lost the panelist entirely over this mismatch. Own the testing role without apologizing for it.

### "Any questions for us?"
Have 1–2 ready (team, tooling, what success looks like in the role). If the answers are vague ("it depends on the team"), that's normal — don't read failure into a generic recruiting answer.

---

*Best prep order: lock the Selenium + Cucumber + Java + SQL + API core first, then close the specific out-of-bootcamp gaps (screenshots in Selenium and Playwright, hard/soft assertions, `COUNT(*)` vs `COUNT(1)`, RestAssured) — because those are where multiple candidates lost points the panel clearly expected.*