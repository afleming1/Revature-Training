package com.revature.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import static com.revature.TestRunner.driver;
import static com.revature.TestRunner.wikiHome;

public class WikiNavigateSteps {
    @Given("The user is on the Wikipedia home page")
    public void the_user_is_on_the_wikipedia_home_page() {
        wikiHome.openWikipediaHomePage();
    }

    @When("The user clicks the {string} link")
    public void the_user_clicks_the_link(String language) {
        wikiHome.clickLanguageLink(language);
    }

    @Then("The user should be sent to the {string} page")
    public void the_user_should_be_sent_to_the_page(String expectedTitle) {
        Assertions.assertEquals(expectedTitle, driver.getTitle());
    }
}
