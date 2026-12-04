package com.revature.inFormed;

import com.revature.inFormed.pom.*;
import org.openqa.selenium.WebDriver;

public class InFormed {
    public static void doInformedChallenges(WebDriver driver) {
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
    }
}
