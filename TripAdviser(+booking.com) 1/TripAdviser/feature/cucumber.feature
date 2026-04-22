Feature: Trip cost calculation and cruise details

   Scenario: Calculate trip cost for holiday homes
     Given user is on the travel website for hotel booking
     When user searches holiday homes in Nairobi
     And user selects dates from 15-Dec-2019 to 20-Dec-2019
     And user selects 4 guests
     And user sorts results by highest traveler rating
     Then user should see 3 holiday homes
     And user should see hotel name, per night cost and total amount

  Scenario: Search cruises in London
    Given I am on Booking.com homepage for cruise search
    When I search cruises in "London"
    Then Cruise results should be displayed
