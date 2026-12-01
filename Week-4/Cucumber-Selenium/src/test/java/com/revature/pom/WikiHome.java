package com.revature.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

import static com.revature.TestRunner.wikiHome;

public class WikiHome {
    private WebDriver driver;
    private WebDriverWait wait;

    private final String URL = "https://www.wikipedia.org";
    private final String TITLE = "Wikipedia";

    @FindBy(id = "js-link-box-en")
    private WebElement englishLink;

    @FindBy(id = "js-link-box-es")
    private WebElement spanishLink;

    @FindBy(id = "searchInput")
    private WebElement searchInput;

    /**
     * findElement will throw an ElementNotFoundException if an element cannot be found with the given locator strategy.
     * findElements simply returns an empty list if no element is found. Use findElements if you are not sure if an
     * element is present or not
     */
    @FindBy(className = "frb-header-minimize-icon")
    private List<WebElement> giveMeMoneyBanner;

    public WikiHome(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;

        PageFactory.initElements(driver, this);
    }

    public String getTitle() {
        return TITLE;
    }

    private void checkAndRemoveBanner() {
        if (!giveMeMoneyBanner.isEmpty() && giveMeMoneyBanner.getFirst().isDisplayed()) {
            giveMeMoneyBanner.getFirst().click();
        }
    }

    public void goToWikiHome() {
        driver.get(URL);
    }

    public void clickLanguageLink(String language) {
        checkAndRemoveBanner();

        switch (language) {
            case "English":
                englishLink.click();
                break;
            case "Spanish":
                spanishLink.click();
                break;
            case "Bad Click":
                driver.findElement(By.id("This element does not exist, implicit wait will handle this."));
                break;
            case "Does not change page":
                System.out.println("Not doing anything here, so the page does not change");
                break;
            default:
                throw new RuntimeException("Unsupported language selected");
        }
    }

    public void waitForPageToChange() {
        /*
            Here we tell Selenium to wait until the page title is no longer the wikiHome title of "Wikipedia".
            ExpectedConditions is a helper class with common conditions that need to be waited for, it also includes the
            *not* method which acts a bit like the *!* operators for Java.
         */
        wait.until(ExpectedConditions.not(ExpectedConditions.titleIs(wikiHome.getTitle())));
    }

    public void searchForPuppy() {
        searchInput.sendKeys("puppy" + Keys.ENTER);
    }
}
