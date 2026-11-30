package com.revature;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectElements {
    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            driver = new ChromeDriver();
            driver.get("https://www.wikipedia.org");

            WebElement element = driver.findElement(By.id("searchLanguage"));
            /*
                Select elements are unique in that they have their own class to facilitate choosing a value.
                You first find the web element and save as a generic WebElement object, then you pass that object as the argument
                to a Select object constructor.
             */

            Select languageSelect = new Select(element);
            /*
                Once you have your Select object, you have multiple options for how to choose a value for that element:
                    - You can target an option by its index position in the options list
                    - You can target an option by its value
                    - You can target an option by its text (or sub-string in its text)
             */

            languageSelect.selectByValue("de");

            /*List<WebElement> allOptions = languageSelect.getOptions();
            for (WebElement option : allOptions) {
                System.out.println(option.getText());
            }*/
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
