package com.revature.steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static com.revature.TestRunner.driver;
import static com.revature.TestRunner.screenshotCount;

public class Teardown {
    @AfterAll
    public static void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * If you ever want to conditionally perform an action after a scenario, think trigger a screenshot if a scenario
     * failed, you can use an @After method to handle this
     */
    @After
    public void createScreenshot(Scenario scenario) {
        if (scenario.isFailed()) {
            // If a test fails, we can tell Selenium to take a screenshot of the page so we have a visual of the state
            // of the page when the test failed

            if (driver instanceof TakesScreenshot screenshotDriver) {
                try {
                    // First, we save the screenshot data as an array of bytes
                    byte[] screenshot = screenshotDriver.getScreenshotAs(OutputType.BYTES);

                    // Then we specify the path to where we want the screenshot to be saved
                    Path directory = Paths.get("reports", "screenshots");

                    // Make sure the directory actually exits
                    Files.createDirectories(directory);

                    // Decide on a name for your screenshot
                    String fileName = scenario.getName().replaceAll(" ", "_") + "_" + screenshotCount++ + ".png";

                    // Combine the directory and screenshot into a single file path
                    Path screenshotPath = directory.resolve(fileName);

                    // Tell Java to save our screenshot at the path provided
                    Files.write(screenshotPath, screenshot);
                } catch (IOException exception) {
                    System.out.println("Could not save screenshot");
                }
            }
        }
    }
}
