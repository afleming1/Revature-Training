package com.revature.inFormed.pom;

import com.revature.inFormed.utils.Alerts;
import com.revature.inFormed.utils.ResourceLoader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class LevelSixPOM extends BasePOM {
    private static final String URL = ResourceLoader.getResource("public/inFormed/Level-6A.html").toString();

    @FindBy(css = "form a")
    public List<WebElement> gateLinks;

    public LevelSixPOM(WebDriver driver) {
        super(driver, URL);
    }

    public void validateGates() {
        String originalTab = driver.getWindowHandle();

        for (WebElement gateLink : gateLinks) {
            String gateHref = gateLink.getAttribute("href");

            driver.switchTo().newWindow(WindowType.TAB);
            driver.get(gateHref);

            WebElement newPageButton = driver.findElement(By.tagName("button"));
            newPageButton.click();

            driver.close();
            driver.switchTo().window(originalTab);
        }

        WebElement submitButton = driver.findElement(By.tagName("button"));
        submitButton.click();

        System.out.println("Level Six Alert Status: " + Alerts.getAlertText(driver));
    }
}
