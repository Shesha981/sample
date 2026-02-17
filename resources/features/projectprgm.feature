Feature: Multi-Platform Navigation and Social Posting

  Scenario: Search Flipkart and post Google image to Instagram
    Given User is on Instagram login page
    When User logs in and searches for "Flipkart"
    And User takes a screenshot of Flipkart results
    Then User switches to a new window and searches "India" on Google
    And User captures the image and attempts to post on Instagram











