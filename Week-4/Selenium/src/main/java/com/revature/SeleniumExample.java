package com.revature;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SeleniumExample {
    // Never throw exceptions in Main
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = null;

        try {
            // Simple implementation for your specific browser driver
            ChromeOptions options = new ChromeOptions();
            //options.addArguments("user-data-dir=C:\\Users\\\\AppData\\Local\\Google\\Chrome\\User Data");
            options.addArguments("start-maximized");

            driver = new ChromeDriver(options);

            // Do not do in production
            //Thread.sleep(2000);

            driver.get("https://www.wikipedia.org");

            WebElement englishLink = driver.findElement(By.id("js-link-box-en"));

            String englishText = englishLink.getText();
            System.out.println(englishText);

            // Tells Selenium to click on the element (without simulating the mouse moving to the link element)
            englishLink.click();

            String pageTitle = driver.getTitle();
            System.out.println(pageTitle);
        } finally {
            if (driver != null) {
                /*
                    Always close the driver when you are done.
                    The driver software is not part of the JDK or Selenium library.
                    Unless we tell it to quit manually, it will continue running in the background.
                    If you run the script 5 times without quitting, you will have 5 instances of the driver running in the background.

                    The driver code does not implement AutoCloseable interface, so we can't use the try-with resource block.
                    Try-finally is going to be our best option.
                 */
                driver.quit();
            }
        }
    }
}
