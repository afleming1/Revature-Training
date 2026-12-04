package com.revature.inFormed.pom;

import com.revature.inFormed.utils.Alerts;
import com.revature.inFormed.utils.ResourceLoader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LevelOnePOM extends BasePOM {
    private static final String URL = ResourceLoader.getResource("public/inFormed/Level-1.html").toString();

    @FindBy(id = "randomString")
    public WebElement randomString;

    @FindBy(id = "nameInput")
    public WebElement nameInput;

    public LevelOnePOM(WebDriver driver) {
        super(driver, URL);
    }

    public void enterName() {
        String name = randomString.getText();

        nameInput.sendKeys(name);

        WebElement submitButton = driver.findElement(By.tagName("button"));
        submitButton.click();

        System.out.println("Level One Alert Status: " + Alerts.getAlertText(driver));
    }
}
