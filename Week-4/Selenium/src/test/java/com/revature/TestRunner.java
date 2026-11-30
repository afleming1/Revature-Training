package com.revature;

import com.revature.pom.WikiHome;
import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static io.cucumber.core.options.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.revature")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:reports/cucumber-report.html, junit:reports/cucumber-report.xml")
public class TestRunner {
    public static WebDriver driver;
    public static WikiHome wikiHome;

    // Cucumber BeforeAll
    @BeforeAll
    public static void setup() {
        driver = new ChromeDriver();
        wikiHome = new WikiHome(driver);
    }

    // Cucumber AfterAll
    @AfterAll
    public static void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
