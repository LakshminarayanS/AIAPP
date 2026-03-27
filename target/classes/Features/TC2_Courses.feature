Feature: Explore Courses Modules

  Scenario Outline: Verify Courses Functionality
    Given the user navigates to the Impacteers login page
    When the user selects Students / Professionals and enters the phone number "<phoneNumber>"
    And an OTP is generated and entered from the backend "<phoneNumber>"
    Then the user should be successfully logged in and verify "Champ"
    When user should click Learn and Courses Button
    Then user should verify after click courses button "Courses"

    Examples: 
      | phoneNumber |
      |  7428730894 |

  Scenario Outline: Verify Courses Functionality with first courses
    Given the user navigates to the Impacteers login page
    When the user selects Students / Professionals and enters the phone number "<phoneNumber>"
    And an OTP is generated and entered from the backend "<phoneNumber>"
    Then the user should be successfully logged in and verify "Champ"
    When user should click Learn and Courses Button
    Then user should verify after click courses button "All Courses"
    When user should select first course
    Then user should verify course name "test certificate 2"
    When the course should navigate to next tab

    Examples: 
      | phoneNumber |
      |  7428730894 |

  Scenario Outline: Verify Courses Functionality with Add To Cart
    Given the user navigates to the Impacteers login page
    When the user selects Students / Professionals and enters the phone number "<phoneNumber>"
    And an OTP is generated and entered from the backend "<phoneNumber>"
    Then the user should be successfully logged in and verify "Champ"
    When user should click Learn and Courses Button
    Then user should verify after click courses button "All Courses"
    When user should select first course
    Then user should verify course name "test certificate 2"
    When the course should navigate to next tab
    When user should click course card and swipeup and down
    And user should click add to cart
    Then user should verify "My Cart" after clicking go to cart button
    When User should click Pay Now Button
    Then User should verify "Contact Details" after clicking Pay Now Button
    When User Should Click Payment button
    And User Should Switch to Purchase Payment and click UPI
    And User Should enter "<UPIID>"
    And User should Cancel the Payment
    And User Should Remove cart
    And User should Logout

    Examples: 
      | phoneNumber |
      |  7428730894 |

  Scenario Outline: Verify Courses Functionality with Remove to Cart
    Given the user navigates to the Impacteers login page
    When the user selects Students / Professionals and enters the phone number "<phoneNumber>"
    And an OTP is generated and entered from the backend "<phoneNumber>"
    Then the user should be successfully logged in and verify "Champ"
    When user should click Learn and Courses Button
    Then user should verify after click courses button "All Courses"
    When user should select first course
    Then user should verify course name "test certificate 2"
    When the course should navigate to next tab
    When user should click course card and swipeup and down
    And user should click add to cart
    Then user should verify "My Cart" after clicking go to cart button
    When user should click Remove cart icon
    Then user should verify "Your Cart is Empty!"
    And User should Logout

    Examples: 
      | phoneNumber |
      |  7428730894 |

  Scenario Outline: Verify Courses Functionality with Buy Now flow
    Given the user navigates to the Impacteers login page
    When the user selects Students / Professionals and enters the phone number "<phoneNumber>"
    And an OTP is generated and entered from the backend "<phoneNumber>"
    Then the user should be successfully logged in and verify "Champ"
    When user should click Learn and Courses Button
    Then user should verify after click courses button "All Courses"
    When user should select first course
    Then user should verify course name "test certificate 2"
    When the course should navigate to next tab
    When user should click course card and swipeup and down
    And user should click Buy Now
    Then user should verify "My Cart"
    When User should click Pay Now Button
    Then User should verify "Contact Details" after clicking Pay Now Button
    When User Should Click Payment button
    And User Should Switch to Purchase Payment and click UPI
    And User Should enter "<UPIID>"
    And User should Cancel the Payment
    And User Should Remove cart
    And User should Logout

    Examples: 
      | phoneNumber |
      |  7428730894 |

  Scenario Outline: Verify Courses Functionality with Save Icon
    Given the user navigates to the Impacteers login page
    When the user selects Students / Professionals and enters the phone number "<phoneNumber>"
    And an OTP is generated and entered from the backend "<phoneNumber>"
    Then the user should be successfully logged in and verify "Champ"
    When user should click Learn and Courses Button
    Then user should verify after click courses button "All Courses"
    When user should select first course
    Then user should verify course name "test certificate 2"
    When the course should navigate to next tab
    When user should click course card and swipeup and down
    And user should click Save Icon and verify colour Green
    Then user should verify popup message "Course added to Wishlist"
    And user should click again save icon to unselect the save list
    Then user should verify popup message "Course removed from Wishlist"

    Examples: 
      | phoneNumber |
      |  7428730894 |

  Scenario Outline: Verify Courses Functionality with Share
    Given the user navigates to the Impacteers login page
    When the user selects Students / Professionals and enters the phone number "<phoneNumber>"
    And an OTP is generated and entered from the backend "<phoneNumber>"
    Then the user should be successfully logged in and verify "Champ"
    When user should click Learn and Courses Button
    Then user should verify after click courses button "All Courses"
    When user should select first course
    Then user should verify course name "test certificate 2"
    When the course should navigate to next tab
    When user should click course card and swipeup and down
    And user click share button
    Then user should verify "Copy link" and "Share via WhatsApp"
    When user should click share via whatsapp it will redirect to whatsapp tab

    Examples: 
      | phoneNumber |
      |  7428730894 |
