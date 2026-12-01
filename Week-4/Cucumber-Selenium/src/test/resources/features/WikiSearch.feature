@EpicTwo
Feature: Wikipedia supports searching for articles

  Scenario: Users can look up specific articles
    Given User is on the landing page
    When User looks up puppy
    Then User should be sent to the puppy page