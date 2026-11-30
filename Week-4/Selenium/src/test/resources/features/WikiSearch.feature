Feature: Wikipedia supports reading articles in multiple languages
  Scenario Outline: Wikipedia users can read articles in their language of choice
    Given The user is on the Wikipedia home page
    When The user clicks the "<language>" link
    Then The user should be sent to the "<title>" page

  Examples:
    |language|title|
    |English |Wikipedia, the free encyclopedia|
    |Deutsch |Wikipedia – Die freie Enzyklopädie |