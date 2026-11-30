package com.revature;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class POMPlayground {
    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            driver = new ChromeDriver();

            PageObjectModel pom = new PageObjectModel(driver);
            pom.openWikipediaHomePage();
            pom.clickEnglishLink();

            System.out.println(driver.getTitle());

            pom.openWikipediaHomePage();
            pom.enterSearchValue("puppy");
            pom.searchForValue();

            System.out.println(driver.getTitle());
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
