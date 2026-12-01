# Cucumber files support tagging. Tags will cascade down to any child resources of the feature file. So for instance, any
# tag applied to the feature will also be applied to the scenarios of the feature.
@FeatureOne @EpicOne
Feature: Wikipedia supports reading articles in many languages

  @Language @RequirementTwo
  Scenario Outline: Users can read articles in their preferred language
    Given User is on the landing page
    When User clicks "<language>" link
    Then User should be sent to the "<title>" page

  @Parameterized
  Examples:
    |language|title|
    |English |Wikipedia, the free encyclopedia|
    |Spanish |Wikipedia, la enciclopedia libre|
    |Bad Click|Title does not matter          |
    |Does not change page|Title does not matter |