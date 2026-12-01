package com.revature.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import static com.revature.TestRunner.*;

public class WikiLinkSteps {
    @Given("User is on the landing page")
    public void user_is_on_the_landing_page() {
        wikiHome.goToWikiHome();
    }

    @When("User clicks {string} link")
    public void user_clicks_link(String language) {
        wikiHome.clickLanguageLink(language);
    }

    @Then("User should be sent to the {string} page")
    public void user_should_be_sent_to_the_page(String title) {
        wikiHome.waitForPageToChange();

        Assertions.assertEquals(title, driver.getTitle());
    }
}
