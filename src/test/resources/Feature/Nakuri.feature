Feature: Naukri Web Application Testing
  Scenario: Valid Credential With Successful Login
    Given User must launch the browser
    When  User must enter the username "niruyavika14@gmail.com" in the user name field
    And  User must enter the password "yavika14" in the password field
    When User must click the login button
    Then User must navigate to the home page "kavya"

    Scenario: Profile Update Page
    Given User must logged in successfully
      When User must click the profile update button
      Then User must navigate to the profile update page

  Scenario: Upload a resume from Quick Links
    Given the user is on the profile page
    When the user clicks Upload Resume under Quick Links
    And the user uploads the file "kavyaresume.pdf"
    Then the success message "Resume has been successfully uploaded" is displayed
    And the resume section shows the file name "kavyaresume.pdf"
    Then the resume button label changes to "Update Resume"

Scenario: Add resume headline from Quick Links
  Given the user is on the profile page
  When the user clicks the "add" under Quick Links
  And the user enters the words equal or more than five words
  And the user enters the save button
  Then profile updated successfully pop up message will come
  When the user closes the popup message
  Then profile update page will be back

  Scenario: Add skills to Key skills
    Given the user is on the profile page
    When the user clicks the "add" under Quick Links
    Then key skills popup will come
    When the user either type the skills or select from the below skills
    Then the skills are added to the skill sets
    When the user press the save button
    Then "success" message will come  and profile update page will be back

   Scenario: Add education details
     Given the user is on the profile page
     When the user clicks the add under Quick Links
     Then key skills popup will come
     When user select the "graduation/diploma" in the Education field
     And user enter the "Maharaja college for women,Perundurai" in the University field
     And user select the "B.Tech / B.E." course in the Course field
     And user select the "Electronics and Communication Engineering(ECE)" in the specilization field
     And user select the "Full time" in the Course type
     And user select the Starting year as "2011" and Ending year as"2014" in the Course Duration field
     And  user select the "Scale 10 Grading System" in the Grading System
     And enter the "7.15" in the marks field
     And click the save button
     Then Successfully saved message is displayed and back to the profile update page

Scenario: Add IT skills in the Quick links
  Given the user is on the profile page
  When the user clicks the "add" under Quick Links
  Then IT skills popup will come
  And enter "Java" in the Skill/Software name field
  And enter "18" in the Software version field
  And enter "2025" in the last used year
  And enter "4" years and 6 months" in the Experience field
  And the user enters the save button
  Then Successfully saved message is displayed and back to the profile update page







