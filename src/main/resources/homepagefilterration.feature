Feature:FileByCategory
  Scenario:user filter by using mobile phone
    Given :user navigate to home page
    When :user click on phone category
    Then :product should be filtered with phone only

  Scenario:user filter by laptop
    Given :user navigate to home page
    When :user click on laptop category
    Then :product should be filtered with laptop only