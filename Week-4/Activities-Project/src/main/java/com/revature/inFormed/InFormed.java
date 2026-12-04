package com.revature.inFormed;

import com.revature.inFormed.pom.*;
import com.revature.inFormed.utils.DriverManager;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InFormed {
    public static void main(String[] args) {
        WebDriver driver = DriverManager.getDriver();

        PrintStream originalOut = System.out;
        ByteArrayOutputStream capturedStream = new ByteArrayOutputStream();

        System.setOut(new PrintStream(capturedStream));

        try {
            LevelOnePOM levelOnePOM = new LevelOnePOM(driver);
            levelOnePOM.navigateToPage();
            levelOnePOM.enterName();

            LevelTwoPOM levelTwoPOM = new LevelTwoPOM(driver);
            levelTwoPOM.navigateToPage();
            levelTwoPOM.selectDropdownOption();
            levelTwoPOM.checkAllCheckbox();
            levelTwoPOM.markRadioButton();
            levelTwoPOM.checkCalendarDate();
            levelTwoPOM.clickSubmitButton();

            LevelThreePOM levelThreePOM = new LevelThreePOM(driver);
            levelThreePOM.navigateToPage();
            levelThreePOM.enterText("Text");

            LevelFourPOM levelFourPOM = new LevelFourPOM(driver);
            levelFourPOM.navigateToPage();
            //levelFourPOM.enterText("-".repeat(100)); -- May cause a seizure
            levelFourPOM.enterTextBetter("-".repeat(100));

            LevelSixPOM levelSixPOM = new LevelSixPOM(driver);
            levelSixPOM.navigateToPage();
            levelSixPOM.validateGates();

            LevelSevenPOM levelSevenPOM = new LevelSevenPOM(driver, driver.manage().window().getSize());
            levelSevenPOM.navigateToPage();
            levelSevenPOM.resizeWindow(500, 500);
            levelSevenPOM.resizeWindow(1000, 1000);
            levelSevenPOM.submitForm();

            LevelEightPOM levelEightPOM = new LevelEightPOM(driver);
            levelEightPOM.navigateToPage();
            levelEightPOM.uploadFile();

            System.out.flush();
            System.setOut(originalOut);

            String consoleOutput = capturedStream.toString();
            System.out.println(consoleOutput);

            int totalMilliseconds = 0;
            Pattern pattern = Pattern.compile("Time:\\s(\\d+)");
            Matcher matcher = pattern.matcher(consoleOutput);

            while (matcher.find()) {
                totalMilliseconds += Integer.parseInt(matcher.group(1));
            }

            double totalSeconds = totalMilliseconds / 1000.0;

            System.out.printf("Total Time: %.3f seconds - (%d milliseconds)", totalSeconds, totalMilliseconds);
        } finally {
            DriverManager.quitDriver();
        }
    }
}
