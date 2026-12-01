package com.revature.steps;

import com.revature.pom.WikiHome;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.revature.TestRunner.*;

public class Setup {
    @BeforeAll
    public static void setup() {
        driver = new ChromeDriver();

        // Explicit waits are facilitated by WebDriverWait objects. These objets allow you to tell Selenium to pause
        // execution until some ExpectedCondition is met (usually facilitated by the ExpectedConditions class)
        wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wikiHome = new WikiHome(driver, wait);

        // Your implicit wait setting tells Selenium how long to wait for an element to be discovered before throwing an exception
        // It is worth always setting an implicit wait time - keep it short
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    }

    @Before
    public void setScenarioAndCount(Scenario scenario) {
        if (!scenario.getName().equals(currentScenario)) {
            screenshotCount = 0;
            currentScenario = scenario.getName();
        }
    }
}
