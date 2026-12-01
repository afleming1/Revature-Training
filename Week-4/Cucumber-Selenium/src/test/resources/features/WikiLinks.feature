Feature: Wikipedia supports reading articles in many languages

  Scenario Outline: Users can read articles in their preferred language
    Given User is on the landing page
    When User clicks "<language>" link
    Then User should be sent to the "<title>" page

  Examples:
    |language|title|
    |English |Wikipedia, the free encyclopedia|
    |Spanish |Wikipedia, la enciclopedia libre|
    |Bad Click|Title does not matter          |
    |Does not change page|Title does not matter |