package com.revature.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WikiHome {
    private WebDriver driver;

    private final String URL = "https://www.wikipedia.org";

    @FindBy(id = "js-link-box-en")
    private WebElement englishLink;

    @FindBy(id = "js-link-box-de")
    private WebElement germanLink;

    public WikiHome(WebDriver driver) {
        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    public void openWikipediaHomePage() {
        driver.get(URL);
    }

    public void clickLanguageLink(String language) {
        if (language.equals("English")) {
            englishLink.click();
        } else if (language.equals("Deutsch")) {
            germanLink.click();
        }
    }
}
