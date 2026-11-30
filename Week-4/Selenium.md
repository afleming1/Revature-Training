# Selenium

## Table of Contents
- [Selenium](#selenium)
  - [Table of Contents](#table-of-contents)
  - [1. About Selenium](#1-about-selenium)
  - [2. Performing Simple Interactions](#2-performing-simple-interactions)

## 1. About Selenium
**Selenium WebDriver** is a tool for writing code to automate actions in the browser. In previous versions of Selenium (pre Version 4.X), you had to manually download the correct driver for your browser version and then tell Selenium where that driver exists so it can leverage it to automate actions in the browser.

In version 4 of Selenium, they added code to automate this, so we no longer need to manuall download the driver. This also required figuring out which version of your browser you are using, and typically required your to turn off manual updates for your browser to prevent auto updates from breaking your scripts.

## 2. Performing Simple Interactions
There is a general three step process for doing Selenium interactions.

1. Open the web page you want to interact with
   - `driver.get("https://www.wikipedia.org");`

2. Locate the element(s) you want to interact with
   - `WebElement englishLink = driver.findElement(By.id("js-link-box-en"));`
   - The driver has a `findElement` method that tells Selenium to locate an element based on the locator strategy you provide. The locator strategy is determined by the "By" object you provide. There are 8 strategies
       - Class Name
       - CSS Selector (This is a good fallback when ID cannot be used)
           - (Note that the other selectors minux XPath are really just convenience methods for targeting an element via a specific CSS selector)
       - ID (Prioritize using this selector when you can)
       - Name
       - Link Text
       - Partial Link Text
       - Tag Name
       - XPath

3. After element locating, you can view its state along with performing actions on the element.
    - `String englishText = englishLink.getText();`
    - `englishLink.click();`

4. In our example, Selenium moves to the new page
    - `String pageTitle = driver.getTitle();`

[&uarr; Return to Table of Contents](#table-of-contents)