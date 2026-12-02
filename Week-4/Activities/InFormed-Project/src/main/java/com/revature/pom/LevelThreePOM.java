package com.revature.pom;

import com.revature.utils.Alerts;
import com.revature.utils.ResourceLoader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LevelThreePOM extends BasePOM {
    private static final String URL = ResourceLoader.getResource("public/Level-3.html").toString();

    @FindBy(css = "form input[type='text']")
    List<WebElement> inputElements;

    public LevelThreePOM(WebDriver driver) {
        super(driver, URL);
    }

    public void enterText(String text) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        for (WebElement inputElement : inputElements) {
            js.executeScript("arguments[0].value = arguments[1];", inputElement, text);
            js.executeScript("arguments[0].closest('form').requestSubmit();", inputElements.get(0));
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        String alertText = wait.until(ExpectedConditions.alertIsPresent()).getText();

        driver.switchTo().alert().accept();

        System.out.println("Level Three Alert Status: " + alertText);
    }
}
