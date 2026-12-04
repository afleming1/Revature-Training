package com.revature.inFormed.pom;

import com.revature.inFormed.utils.Alerts;
import com.revature.inFormed.utils.ResourceLoader;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LevelSevenPOM extends BasePOM {
    private static final String URL = ResourceLoader.getResource("public/inFormed/Level-7.html").toString();

    private Dimension originalSize;

    @FindBy(css = "button:not([disabled])")
    public WebElement validButton;

    @FindBy(css = "button:last-of-type")
    public WebElement submitButton;

    public LevelSevenPOM(WebDriver driver, Dimension originalSize) {
        super(driver, URL);

        this.originalSize = originalSize;
    }

    public void resizeWindow(int width, int height) {
        driver.manage().window().setSize(new Dimension(width, height));
        validButton.click();
    }

    public void submitForm() {
        submitButton.click();

        System.out.println("Level Seven Alert Status: " + Alerts.getAlertText(driver));

        driver.manage().window().setSize(originalSize);
    }
}
