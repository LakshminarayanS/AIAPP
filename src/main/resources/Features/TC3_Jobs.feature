Feature: Explore Jobs Modules
 
  Scenario: Verify Job Functionalities
    Given the user navigates to the Impacteers login page
    When the user selects Students / Professionals and enters the phone number "7428730894"
    And an OTP is generated and entered from the backend "7428730894"
    Then the user should be successfully logged in and verify "Champ"
    When user should click Career and Jobs Portal
    Then The user successfully visits the jobs screen and verify "All Jobs"
    When User enter in text box as "Software Engineer" and clicks the enter key
   # Then verify total number of results by API
    When User should select  Experience from the option
    And User should select  Job Type from the option
    And user select by using all filters
    When User can scroll both job listing page and detailed page
    When User click save icon the colour should change
    And user click unlock My score and should enter all details
    And user can upload resume and click unlock and AI score will generate
    Then user should verify "AI Job match score"
    When user can click the Cancel button
    And User click Easy apply continue by upload resume
    And User can upload multiple resume and select any one and click apply job button
    Then user should successfully applied job and verify "You have successfully applied to"