# Selenium WebDriver

## Table of Contents

* [1. High-Level Overview](#1-high-level-overview)
* [2. Selenium Ecosystem](#2-selenium-ecosystem)
    * [2.1 Selenium WebDriver](#21-selenium-webdriver)
    * [2.2 Selenium IDE](#22-selenium-ide)
    * [2.3 Selenium Grid](#23-selenium-grid)
* [3. Driver Configuration](#3-driver-configuration)
    * [3.1 Manual Driver Setup](#31-manual-driver-setup)
    * [3.2 Automated Driver Setup](#32-automated-driver-setup)
    * [3.3 Options Classes](#33-options-classes)
* [4. Driver Interactions](#4-driver-interactions)
    * [4.1 Navigate Methods](#41-navigate-methods)
    * [4.2 Locator Strategies](#42-locator-strategies)
    * [4.3 Find Methods](#43-find-methods)
    * [4.4 StaleElementException](#44-staleelementexception)
    * [4.5 Screenshots](#45-screenshots)
* [5. XPath](#5-xpath)
    * [5.1 Absolute XPath](#51-absolute-xpath)
    * [5.2 Relative XPath](#52-relative-xpath)
    * [5.3 XPath Functions](#53-xpath-functions)
* [6. Web Element Interactions](#6-web-element-interactions)
    * [6.1 Interact Methods](#61-interact-methods)
    * [6.2 Select Elements](#62-select-elements)
    * [6.3 Searching From an Element](#63-searching-from-an-element)
    * [6.4 Actions API](#64-actions-api)
* [7. Waits](#7-waits)
    * [7.1 Why Selenium Needs Waits](#71-why-selenium-needs-waits)
    * [7.2 Implicit Wait](#72-implicit-wait)
    * [7.3 Explicit Waits](#73-explicit-waits)
    * [7.4 Fluent Waits](#74-fluent-waits)
* [8. Window Management](#8-window-management)
    * [8.1 Alerts](#81-alerts)
    * [8.2 Window Handling](#82-window-handling)
* [9. Page Object Model](#9-page-object-model)
    * [9.1 The POM Design Pattern](#91-the-pom-design-pattern)
    * [9.2 PageFactory](#92-pagefactory)

***

## 1. High-Level Overview

**Selenium** is an open-source project built for **web browser automation**. It is software that takes control of a browser and performs the same actions any human user could: navigating to a website, clicking buttons, filling out forms, and more. If an action can be performed in a browser, it can almost certainly be automated with Selenium.

Because it drives a real browser through real user interactions, Selenium is the workhorse of **end-to-end (E2E) testing** of web applications — the level where testing validates that the whole system behaves as its user expects (see the BDD-Cucumber notes for how those scenarios are expressed in Gherkin).

[↑ Back to Table of Contents](#table-of-contents)

***

*Selenium isn't a single tool — it's an ecosystem. Choosing the right piece depends on whether you need a library to script with, a recorder to capture tests, or a platform to run them at scale.*

## 2. Selenium Ecosystem

The Selenium project ships several tools, each suited to a different job:

| Tool | What It Does | Best For |
| :--- | :--- | :--- |
| **WebDriver** | A library that automates a browser, simulating real user interactions. | Writing automation code in your test suite. |
| **IDE** | A browser extension that records your actions and saves them as scripts. | Quickly capturing tests without writing code. |
| **Grid** | Runs parallel tests on multiple machines/browsers. | Large suites across OS and browser combinations. |

### 2.1 Selenium WebDriver

**Selenium WebDriver** is the core automation library. It encompasses both the **language bindings** (the Java, Python, etc. API you code against) and the implementations of the individual browser-controlling code, usually called **WebDrivers**. It is through these drivers that Selenium performs web automation.

It is designed to be **simple and concise**, and works with all major browsers through a straightforward setup.

### 2.2 Selenium IDE

**Selenium IDE** is a browser extension for Chrome, Firefox, and Edge that simplifies creating automation scripts *in the browser* by **recording your actions** and saving them for later use. Its defining benefit is simplicity: everything is contained within the extension, so the only setup is installing the plugin in your browser.

### 2.3 Selenium Grid

**Selenium Grid** runs **parallel tests on multiple machines**. This is valuable for large test suites that must run across multiple operating systems, browsers, and the various combinations of the two. With expansive testing needs, Grid can substantially reduce the overall run time of your system tests.

[↑ Back to Table of Contents](#table-of-contents)

***

*Before a driver can run a single scenario, it has to be configured — how the browser binary is found has changed significantly across Selenium versions.*

## 3. Driver Configuration

### 3.1 Manual Driver Setup

**Before version 4.6**, every Selenium setup required manual **WebDriver** configuration before automating a browser: download a copy of the driver software for your target browser, then tell the application where that driver lives. This example uses the Chrome driver:

```java
// first you create a reference to your driver file
File path = new File("path/to/chromedriver.exe");

// next you set a system property Selenium will use to find your driver
System.setProperty("webdriver.chrome.driver", path.getAbsolutePath());

// now you are ready to make a WebDriver object
WebDriver driver = new ChromeDriver();
```

### 3.2 Automated Driver Setup

In **version 4.6 and later**, all of the manual setup above is unnecessary for Chrome, Firefox, or Edge. **Selenium Manager** handles downloading and locating the correct driver automatically when you create your WebDriver object:

```java
// only setup needed
WebDriver driver = new ChromeDriver();
```

> [!TIP]
> **Selenium Manager made manual setup legacy.** For current Chrome/Firefox/Edge the driver is managed for you. Still, keep the manual approach in mind — older applications, and edge-case driver versions, may require it.

### 3.3 Options Classes

Most people browse with a **profile** and a collection of **extensions**; when Selenium starts a browsing session it has no knowledge of these. To use your profile, load extensions, or set any other starting configuration, you use an **Options** class for your chosen browser:

```java
ChromeOptions options = new ChromeOptions();
```

Two common configurations are starting **maximized** and pointing Selenium at a **user profile**:

```java
// to start in maximized mode you add an argument to your Options object
options.addArguments("--start-maximized");

// to use your chosen browser profile add a user-data-dir argument to your Options object
// note this value may be different for other browsers
options.addArguments("user-data-dir=/path/to/profile");

// once your options are set you pass the Options object as an argument to your driver constructor
ChromeDriver driver = new ChromeDriver(options);
```

[↑ Back to Table of Contents](#table-of-contents)

***

*With a driver running, the real work begins: pointing it at pages, reading them, and locating the elements to act on.*

## 4. Driver Interactions

### 4.1 Navigate Methods

WebDrivers carry a large collection of methods for **navigating** web pages and gathering information about them. The two ways to open a page are functionally **the same navigation** — Selenium's own docs describe them as the *convenient* form and the *longer* form:

| Method | Notes |
| :--- | :--- |
| `get(url)` | The convenient shorthand for opening a page. |
| `navigate().to(url)` | The longer form; returns the **`Navigation`** interface, so it naturally chains with the other navigation methods below. |

> [!IMPORTANT]
> **`get()` and `navigate().to()` do NOT differ on cookies or history.** Both perform an identical page load. The only practical difference is syntactic, so pick whichever reads more clearly in your code.

The remaining `navigate()` methods simulate browser buttons; they work after *either* method has loaded a page to traverse:

| Method | Simulates |
| :--- | :--- |
| `navigate().back()` | Clicking the browser back button. |
| `navigate().forward()` | Clicking the browser forward button. |
| `navigate().refresh()` | Clicking the refresh button. |

Two read-only methods return page data: `getCurrentURL()` returns the current page's URL as a `String`, and `getTitle()` returns the page title as a `String`.

### 4.2 Locator Strategies

Once a page is open, Selenium must be told **how to find** the elements it needs. A **locator strategy** describes how to look for one or more web elements that match. There are **eight** built-in strategies (from the Selenium documentation):

| Locator | Description |
| :--- | :--- |
| **class name** | Locates elements whose class name contains the search value (compound class names are not permitted). |
| **css selector** | Locates elements matching a CSS selector. |
| **id** | Locates elements whose ID attribute matches the search value. |
| **name** | Locates elements whose NAME attribute matches the search value. |
| **link text** | Locates anchor elements whose visible text matches the search value. |
| **partial link text** | Locates anchor elements whose visible text contains the search value. If multiple elements match, only the first is selected. |
| **tag name** | Locates elements whose tag name matches the search value. |
| **xpath** | Locates elements matching an XPath expression. |

To use a strategy you call its static method on the **`By`** class. The code below targets a web element with the ID `"myTarget"`:

```java
By.id("myTarget");
```

The **`By`** class is almost never used alone — it is always handed to one of the WebDriver **find** methods.

### 4.3 Find Methods

The driver uses whatever **locator strategy** you provide to find elements, returning them as **`WebElement`** objects. You can request a single element or every matching element:

```java
// will return the first element found with the given id
driver.findElement(By.id("someId"));

// will return all elements with the given CSS class in a List
driver.findElements(By.className("someClass"));
```

> [!IMPORTANT]
> **The two find methods fail differently.** `findElement` throws a `NoSuchElementException` if nothing matches. `findElements` never throws — it returns an **empty list** when nothing matches. Choose the one that matches the failure you're prepared to handle.

### 4.4 StaleElementException

Sometimes a located element becomes **"stale"**: you hold a `WebElement` that was once a valid reference, but changes in the browser have made it no longer valid. Using it then throws a `StaleElementException`:

```java
WebElement myElement = driver.findElement(By.id("someId")); // element found successfully
driver.get("http://someothersite.com"); // web page changes, previously valid web element no longer exists
myElement.click(); // StaleElementException thrown here
```

The same can happen without leaving the page: when Selenium locates an element it records where it expects it in the **DOM**, and **DOM changes** can invalidate that recorded location.

> [!WARNING]
> **A stale reference cannot be refreshed — it must be relocated.** If you need to interact with an element after the page or DOM has changed, the safe move is to re-locate it, creating a new `WebElement`, and then perform the action on that fresh reference. (Section 9 shows how `PageFactory` automates this re-finding.)

### 4.5 Screenshots

Selenium can capture the browser **render pane** (the visible web content) and save it as a `File`. This is especially useful in testing to get a visual of the page when things go wrong, or for logging visual data:

```java
// TakesScreenshot is an interface that implements getScreenshotAs, so we cast the WebDriver to it
File fileData = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
// you make a Path (singular) object via Paths (plural) get() method
Path screenshotDestination = Paths.get("src/main/resources/filename.jpeg"); // pick any extension
// use the Files (plural) class to copy the file data to your destination
Files.copy(fileData.toPath(), screenshotDestination);
```

[↑ Back to Table of Contents](#table-of-contents)

***


*Among the eight locator strategies, XPath is the most expressive — it can reach any element in the document by walking the structure, which earns it a section of its own.*

## 5. XPath

Because HTML is a type of XML, **XPath** (the **XML Path Language**) can query data from web pages and select web elements. As a locator strategy it has several forms. The most straightforward is **absolute XPath**.

### 5.1 Absolute XPath

**Absolute XPath** builds a path similar to a file path, starting at the root of the web document (`/`) and walking **node by node** down to the target element. (Note that **XPath indexing starts at 1**.) The XPath below targets the second `<p>` element in the example HTML:

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Example</title>
</head>
<body>
    <p>first line of text</p>
    <p>second line of text</p>
    <p>third line of text</p>
</body>
</html>
```

```java
driver.findElement(By.xpath("/html/body/p[2]"));
```

Similar to file paths, XPath supports syntax for referencing the current and parent nodes:

* `./` is a reference to the **current node**
* `../` is a reference to the **parent node** of the current node

### 5.2 Relative XPath

As documents grow, **absolute XPath** becomes cumbersome. **Relative XPath** simplifies queries by starting from the **current node** instead of the document root, searching through all child nodes. (If you begin a query with relative XPath, the current node is the document root.) The example above simplifies to:

```java
// note the query uses // instead of / to indicate relative XPath
driver.findElement(By.xpath("//p[2]"));
```

That syntax works in the first example because all three `<p>` elements are **direct children of the same parent** (`<body>`). When elements sit in separate subtrees, the same query becomes ambiguous — as the second example shows:

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Example</title>
</head>
<body>
    <div id="divOne">
        <p>This is element one text</p>
    </div>
    <div id="divTwo">
        <p>This is element two text</p>
    </div>
</body>
</html>
```

```mermaid
graph TD
    HTML[html] --> BODY[body]
    BODY --> DIV1[div#divOne]
    BODY --> DIV2[div#divTwo]
    DIV1 --> P1[p: element one]
    DIV2 --> P2[p: element two]
```

| Query | What It Matches |
| :--- | :--- |
| `//p` | Every `p` element that is a child of the document root — i.e. all `p` elements here. |
| `//p[2]` | The second `p` that is a child (not descendant) of the current node. |
| `//div[2]/p` | The `p` inside the **second** div. |

> [!IMPORTANT]
> **`//p[2]` is ambiguous when the `p` elements aren't siblings.** Here each `p` lives in a *different* parent, so asking for "the second `p`" doesn't say *whose* second. The query is really asking "do you want the second `p` in the first div or the second div?" To get the second `p` in the whole document you must scope it by parent: `//div[2]/p`. Like the first example — where the `div` elements are children of the same parent — you target the second `div`, then the `p` within it.

### 5.3 XPath Functions

XPath supports **functions inside queries** to refine results and target specific elements in a larger collection. Returning to `//p[2]`: if we didn't know about the parent `div` elements but *did* know the text content of the `p` elements, we could target the one containing the word "two":

```java
driver.findElement(By.xpath("//p[contains(text(),'two')]"));
```

This query uses two XPath functions:

* **`contains`** checks whether the first argument contains the second.
* **`text`** returns the text content of a node — here, the `p` elements selected by `//p`.

Since only the second `p` element contains the word "two", exactly that element is returned.

[↑ Back to Table of Contents](#table-of-contents)

***

*Locating elements is only half the picture — once you have a WebElement you need the methods to act on it and pull data out of it.*

## 6. Web Element Interactions

### 6.1 Interact Methods

Several actions can be performed on a located `WebElement`:

| Method | Purpose |
| :--- | :--- |
| `clear()` | Removes any text content from an input field. |
| `click()` | Simulates a user clicking the **center** of the element — buttons, links, other clickables. |
| `getAttribute(attribute)` | Returns the value of a specified attribute (e.g. `id`, `class`, `href`). |
| `getText()` | Returns the text content inside the element. |
| `sendKeys(keys)` | Simulates the user typing into an input field; can also upload files by passing the absolute file path. |
| `submit()` | **Deprecated** but supported for compatibility; was the preferred way to submit forms. |

> [!IMPORTANT]
> **Don't use `submit()` in new code.** It's deprecated. The current recommendation is to use `click()` on the form's submit button instead.

### 6.2 Select Elements

HTML `<select>` elements get dedicated support: the **`Select`** class wraps a select `WebElement` and offers methods for its `<option>` elements. You create a `Select` by first finding the select element, then passing it to the constructor:

```java
WebElement selectElement = driver.findElement(By.tagName("select"));
Select selectObject = new Select(selectElement);
```

Two methods inspect the options. **`getOptions()`** returns a list of all option elements; **`getAllSelectedOptions()`** returns the currently selected ones. (Depending on whether the select supports multi-selection, the list holds zero, one, or several elements.)

Once you know the options, there are **three ways to choose one to select**:

| Method | Selects By |
| :--- | :--- |
| `selectByVisibleText(text)` | The visible text of the option element. |
| `selectByValue(value)` | The `value` attribute of the option element. |
| `selectByIndex(index)` | The index position of the option element. |

### 6.3 Searching From an Element

`WebElement` objects expose the **same find methods** the `WebDriver` does, so you can search from an already-found element as the starting point:

```java
WebElement someElement = driver.findElement(By.id("someId"));

// this will return the first p element that is a descendant of someElement
WebElement anotherElement = someElement.findElement(By.tagName("p"));
```

This gives you a powerful way to **narrow your search scope**: if one element is stable but its descendants vary, get the stable element once, then search within it — so you only traverse the part of the page you care about.

### 6.4 Actions API

Selenium interacts with the **keyboard, mouse, and scroll wheel** through the **Actions API**. It's for complex actions such as click-and-drag, wheel-scrolling a long list, or simulating a touch-screen multi-finger gesture. You **chain** a sequence of actions and finish with `perform()` (example from the Selenium documentation):

```java
WebElement clickable = driver.findElement(By.id("clickable"));
new Actions(driver)
        .moveToElement(clickable)
        .pause(Duration.ofSeconds(1))
        .clickAndHold()
        .pause(Duration.ofSeconds(1))
        .sendKeys("abc")
        .perform();
```

The API targets hardware interaction with the browser, but it also gives **fine-tuned control** over interaction timing — for example, pausing execution deliberately rather than relying on a wait.

[↑ Back to Table of Contents](#table-of-contents)

***

*Selenium is fast — often too fast for the pages it automates. Controlling that pacing is the job of waits, and choosing the right kind matters.*

## 7. Waits

### 7.1 Why Selenium Needs Waits

Selenium is fast, and sometimes too fast for the web pages it automates. It isn't unusual for Selenium to run ahead of the page, throwing exceptions like "element can't be found" — while manually performing the same actions works fine. That happens because the page hasn't finished loading or processing what it needs.

In those cases you must tell Selenium to **wait** until the page is ready. Selenium offers three ways to control this pause:

* **Implicit Wait**
* **Explicit Waits**
* **Fluent Waits**

### 7.2 Implicit Wait

**Implicit Wait** is configured directly on the `WebDriver`. It tells Selenium how long to wait before throwing an exception if it cannot **locate an element**. The default is `0`, meaning Selenium throws immediately if the element isn't found:

```java
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
```

Because Selenium is expected to automate quickly, the implicit wait should **not** be set very long — it's meant for accommodations like high latency. Situations needing a significant one-off wait are better handled by another wait type.

### 7.3 Explicit Waits

**Explicit Waits** apply individually, adjusting Selenium's waiting time for a **range of conditions** to be met. If an element usually takes 3 seconds to load, an Explicit Wait (managed by a `WebDriverWait`) pauses execution until that element is ready — without inflating your implicit wait for one outlier element. Explicit Waits cover many conditions — alert present/gone, title changed, element hidden, and so on — via the **`ExpectedConditions`** class:

```java
// WebDriverWait objects require a driver to manage and a time duration to wait
WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(2));

// this tells Selenium to wait up to 2 seconds for an alert to be present in the browser
explicitWait.until(ExpectedConditions.alertIsPresent());
```

`ExpectedConditions` bundles dozens of common conditions. Here are examples of the ones you'll reach for most:

| Condition | Waits Until |
| :--- | :--- |
| `visibilityOfElementLocated(By)` | An element is present **and** visible (e.g. a loading spinner gives way to the content). |
| `elementToBeClickable(By)` | An element is visible **and** enabled, ready to be clicked. |
| `presenceOfElementLocated(By)` | An element exists in the DOM (not necessarily visible). |
| `invisibilityOfElementLocated(By)` | An element is no longer visible — good for a spinner/splash that must clear. |
| `titleIs(String)` / `titleContains(String)` | The page title exactly equals / contains a given text (page fully navigated). |
| `stalenessOf(WebElement)` | A previously located element becomes stale — confirms the DOM changed. |
| `alertIsPresent()` | A popup alert is present. |

```java
// Await the button becoming clickable, then act on the fresh reference it returns
WebElement checkout = explicitWait.until(
    ExpectedConditions.elementToBeClickable(By.id("checkout")));
checkout.click();

// Wait until navigation to the order page has fully completed
explicitWait.until(ExpectedConditions.titleIs("Order Status"));
```

> [!IMPORTANT]
> **Prefer Explicit/Fluent Waits over `Thread.sleep()`.** Waits have well-documented, defined behavior that guides your automation; a hard sleep is a blunt, brittle pause. Whenever a wait fits your case, use it.

### 7.4 Fluent Waits

**Fluent Waits** are like Explicit Waits in that they handle one-off situations, but they are **more configurable**: you can customize the **wait time**, the **polling time** (how often Selenium re-checks the page), and the **exceptions to ignore**:

```java
Wait<WebDriver> wait =
    new FluentWait<>(driver)
        .withTimeout(Duration.ofSeconds(5))
        .pollingEvery(Duration.ofMillis(500))
        .ignoring(ElementNotInteractableException.class);
```

The fluent wait above tells Selenium to pause up to 5 seconds, checking every 500 milliseconds for an expected condition, while specifically ignoring `ElementNotInteractableException`.

When an action doesn't fit neatly into the pre-provided `ExpectedConditions`, you can hand a Fluent (or Explicit) Wait a **lambda** stating the condition you're waiting for:

```java
Wait<WebDriver> wait =
    new FluentWait<>(driver)
        .withTimeout(Duration.ofSeconds(5))
        .pollingEvery(Duration.ofMillis(500))
        .ignoring(NoSuchElementException.class);
wait.until(d -> {
    d.findElement(By.id("resourceBeingCreatedThatTakesTime"));
    return true;
});
```

This waits until the driver (variable `d`) successfully finds the resource. The same pattern can capture the located resource into a variable for later use:

```java
WebElement someCreatedResource;
Wait<WebDriver> wait =
    new FluentWait<>(driver)
        .withTimeout(Duration.ofSeconds(5))
        .pollingEvery(Duration.ofMillis(500))
        .ignoring(NoSuchElementException.class);
someCreatedResource = wait.until(d -> d.findElement(By.id("resourceBeingCreatedThatTakesTime")));
System.out.println(someCreatedResource.getText());
```

The three waits compared:

| Wait Type | Scope | Configurability | Typical Use |
| :--- | :--- | :--- | :--- |
| **Implicit** | Applied globally to the driver | Timeout only | High-latency environments; every locate. |
| **Explicit** | One wait, one condition | Timeout + condition | Waiting for a specific slow element/condition. |
| **Fluent** | One wait, one condition | Timeout + polling + ignored exceptions | A tricky condition needing custom polling. |

[↑ Back to Table of Contents](#table-of-contents)

***

*Selenium also has to interact with things outside the main page — popups and other browser windows/tabs — which require switching the driver's context.*

## 8. Window Management

### 8.1 Alerts

Browsers have three standard popup types: **alerts, confirmations, and prompts**. Selenium handles all three the same way — as **`Alert`** objects, reached by switching the driver's context to the popup:

```java
Alert alert = driver.switchTo().alert();
```

Once you have an `Alert`, several methods interact with it:

| Method | Purpose |
| :--- | :--- |
| `getText()` | Retrieves the text content displayed in the alert. |
| `sendKeys(text)` | Sends text to the alert (if it accepts user input). |
| `accept()` | Simulates clicking the "OK" button. |
| `dismiss()` | Simulates clicking the "Cancel" button. |

### 8.2 Window Handling

From Selenium's perspective, **browser windows and tabs are the same thing** — the API treats both as "windows" to keep things simple. Get the "handle" of your current window with `getWindowHandle()`:

```java
String currentWindowHandle = driver.getWindowHandle();
```

When an action opens a new tab or window, the browser focuses it — useful for a human, but irrelevant to Selenium. The software must be told to shift between windows manually with the `window()` method, similar to how `alert()` gains access to a popup:

```java
driver.switchTo().window(newWindowHandleString);
```

Selenium does not track the currently active windows for you, but **`getWindowHandles()`** returns a `Set` of all open windows. Iterate through it to find the window you want and switch to it before operations continue.

[↑ Back to Table of Contents](#table-of-contents)

***

*Raw WebDriver code grows messy once a suite has many pages. The Page Object Model tames that by treating each page as a class — and PageFactory handles the maintenance headache.*

## 9. Page Object Model

### 9.1 The POM Design Pattern

Just as OOP languages **encapsulate data** in classes, browser data and actions can be encapsulated in **Page Object Models** (POMs) to simplify how a browser is automated. A POM wraps the relevant data of a web page in a class and exposes logic to interact with those elements in methods, producing repeatable, organized automation. POMs have **three core features**:

* references to the **core web elements** on the page
* **methods** for interacting with those core web elements
* a **WebDriver** acting as the API

```java
public class POMExample {

    private WebDriver driver;
    private WebElement importantElement;

    public POMExample(WebDriver driver) {
        this.driver = driver;
    }

    public void interactWithElement() {
        importantElement = driver.findElement(By.id("important"));
        importantElement.click();
    }

}
```

### 9.2 PageFactory

One issue when building POMs is handling **`StaleElementExceptions`**: a `WebElement` created once in a complex automation app will quickly become stale. You *could* write code that redefines every referenced element each time, but that becomes cumbersome. **PageFactory** handles re-initializing `WebElement` objects so they don't go stale.

PageFactory uses **annotations** to determine how the WebDriver should locate an element, then abstracts away the locating so you can focus on interacting with the element:

```java
public class POMExample {

    private WebDriver driver;

    @FindBy(id = "important")
    private WebElement importantElement;

    public POMExample(WebDriver driver) {
        this.driver = driver;
        // the page factory requires a driver and a reference to the POM to work correctly
        PageFactory.initElements(driver, this);
    }

    public void interactWithElement() {
        importantElement.click();
    }

}
```

PageFactory locates both individual and collections of elements — whether a single `WebElement` or a `List<WebElement>` is returned depends on the type you declare for the annotated field.

| Approach | Element Locating | Stale Handling |
| :--- | :--- | :--- |
| **Plain POM** | You call `findElement(...)` inside methods. | You re-locate manually. |
| **PageFactory** | You annotate fields with `@FindBy(...)`. | PageFactory re-initializes them for you. |

[↑ Back to Table of Contents](#table-of-contents)
