package com.revature.inFormed.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePOM {
    protected final WebDriver driver;

    private final String URL;

    protected BasePOM(WebDriver driver, String URL) {
        this.driver = driver;
        this.URL = URL;

        PageFactory.initElements(driver, this);
    }

    public void navigateToPage() {
        driver.get(URL);
    }

    protected String getDefinitionValue(String termText) {
        return driver.findElement(By.xpath("//dt[normalize-space()='" + termText + "']/following-sibling::dd[1]"))
                .getText()
                .trim();
    }
}
