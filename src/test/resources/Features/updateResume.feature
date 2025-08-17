Feature: Update Resume Headline on Naukri

  Scenario: User updates resume headline with minor change
    Given User navigates to Naukri login page
    When User logs in with username and password
    And User navigates to profile section
    And User makes a minor update to the resume headline
    Then User saves and verifies the headline update
    And User logs out