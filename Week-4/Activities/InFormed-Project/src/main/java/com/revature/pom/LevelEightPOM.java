package com.revature.pom;

import com.revature.utils.Alerts;
import com.revature.utils.ResourceLoader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.io.File;
import java.net.URL;

public class LevelEightPOM extends BasePOM {
    private static final String URL = ResourceLoader.getResource("public/Level-8.html").toString();
    private static final URL TextFileUrl = ResourceLoader.getResource("public/Text.txt");

    @FindBy(css = "input[type='file']")
    public WebElement fileInput;

    public LevelEightPOM(WebDriver driver) {
        super(driver, URL);
    }

    public void uploadFile() {
        try {
            String filePath = new File(TextFileUrl.toURI()).getAbsolutePath();

            fileInput.sendKeys(filePath);
        } catch (Exception exception) {
            System.out.println(exception.getMessage());
        }

        WebElement submitButton = driver.findElement(By.tagName("button"));
        submitButton.click();

        System.out.println("Level Eight Alert Status: " + Alerts.getAlertText(driver));
    }
}
