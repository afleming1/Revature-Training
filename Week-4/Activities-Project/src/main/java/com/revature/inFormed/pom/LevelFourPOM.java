package com.revature.inFormed.pom;

import com.revature.inFormed.utils.Alerts;
import com.revature.inFormed.utils.ResourceLoader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

public class LevelFourPOM extends BasePOM {
    private static final String URL = ResourceLoader.getResource("public/inFormed/Level-4.html").toString();

    @FindBy(css = "input[type='text']")
    public WebElement inputElement;

    public LevelFourPOM(WebDriver driver) {
        super(driver, URL);
    }

    // DO NOT DO THIS
    public void enterText(String text100Characters) {
        for (char c : text100Characters.toCharArray()) {
            inputElement.sendKeys(String.valueOf(c));
            driver.switchTo().alert().accept();
        }

        WebElement submitButton = driver.findElement(By.tagName("button"));
        submitButton.click();

        System.out.println("Level Four Alert Status: " + Alerts.getAlertText(driver));
    }

    public void enterTextBetter(String text) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = arguments[1];", inputElement, text);

        WebElement submitButton = driver.findElement(By.tagName("button"));
        submitButton.click();

        System.out.println("Level Four Alert Status: " + Alerts.getAlertText(driver));
    }
}
