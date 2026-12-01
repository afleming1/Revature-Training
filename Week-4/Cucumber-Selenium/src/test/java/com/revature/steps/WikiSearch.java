package com.revature.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import static com.revature.TestRunner.driver;
import static com.revature.TestRunner.wikiHome;

public class WikiSearch {
    @When("User looks up puppy")
    public void user_looks_up_puppy() {
        wikiHome.searchForPuppy();
    }

    @Then("User should be sent to the puppy page")
    public void user_should_be_sent_to_the_puppy_page() {
        wikiHome.waitForPageToChange();

        Assertions.assertEquals("Puppy - Wikipedia", driver.getTitle());
    }
}
