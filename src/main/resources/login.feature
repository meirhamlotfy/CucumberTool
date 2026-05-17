Feature: loginPage functionality
  Scenario: cheack login with valid ceridatial
    Given :user navigate to login page
    When :User inter valid username and password
    Then :user can wellcome massage in home apge

    Scenario: cheack login with invaild credintial
      Given :user navigate to login page
      When :User inter invalid username and password
      Then :massage appear incoeerct username or password