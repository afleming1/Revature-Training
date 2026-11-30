package com.revature;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.List;

public class WikiSearch {
    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            ChromeOptions options = new ChromeOptions();
            //options.addArguments("--start-maximized");

            driver = new ChromeDriver(options);

            driver.get("https://www.wikipedia.org");

            WebElement searchBar = driver.findElement(By.id("searchInput"));

            /*
                If you ever want to input content into an element, sendKeys is the simplest option. This will simulate a
                user typing in the String value you provide. Something to be aware of is that the text content will be
                added as a single input event. If you need to validate how the web page responds to each individual key stroke,
                you will need to use the Actions API.
             */
            searchBar.sendKeys("puppy");

            /*
                If you need to specify the element you want is inside a known parent element, you can first target
                the parent and then call findElement on that parent to limit Selenium's search to child elements of
                that parent.
             */
            WebElement searchForm = driver.findElement(By.id("search-form"));

            // This gives us the button inside the search form, the other buttons on the page are not child elements of the form, and therefore not in scope of Selenium's search
            WebElement searchButton = searchForm.findElement(By.tagName("button"));

            /*
                If that fails, you can find all elements that match your criteria and search through them to
                find the specific element you want
             */
            List<WebElement> buttons = driver.findElements(By.tagName("button"));
            //buttons.forEach(element -> System.out.println(element.getText()));

            for (WebElement button : buttons) {
                if (button.getText() != null && button.getText().equals("Search")) {
                    System.out.println("Found the search button!");
                }
            }

            /*
                At the time of this demo, Wikipedia was doing their donation drive, so a popup was
                blocking the search button. This code checks for the popup and closes it if present
             */
            List<WebElement> possibleBlockers = driver.findElements(By.className("frb-header-minimize-icon"));
            if (possibleBlockers.size() >= 1) {
                possibleBlockers.getFirst().click();
            }

            searchButton.click();

            System.out.println(driver.getTitle());
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
