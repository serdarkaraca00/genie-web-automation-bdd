Feature: Genie Web - UI checks (simple)

  @smoke @ui
  Scenario: Open homepage and verify key elements
    Given I open the Genie web page
    Then the homepage should be loaded
    Then Home page element control


  @ui @explore
  Scenario: Navigate to Explore, verify page and open Grok
    Given I open the Genie web page
    When I go to Explore
    Then I should be on the Explore page
    And explore element control
    When I open the Grok assistant
    Then the Grok assistant page should be loaded