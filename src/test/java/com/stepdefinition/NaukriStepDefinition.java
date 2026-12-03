package com.stepdefinition;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.PageFactory;

//import static com.pageobjectmodel.EduucationPage.education;

public class NaukriStepDefinition  extends Base_Class {
    @Given("User must launch the browser")
    public void user_must_launch_the_browser() {
        launchBrowser(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("browser"));
        launchUrl(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("url"));
    }

    @When("User must enter the username {string} in the user name field")
    public void user_must_enter_the_username_in_the_user_name_field(String user) throws InterruptedException {
        PageObjectManager.getPageObjectManager().getLoginPage().getUsername(user);
    }

    @When("User must enter the password {string} in the password field")
    public void user_must_enter_the_password_in_the_password_field(String pass) {
        PageObjectManager.getPageObjectManager().getLoginPage().getPassword(pass);

    }

    @When("User must click the login button")
    public void user_must_click_the_login_button() {
        PageObjectManager.getPageObjectManager().getLoginPage().getLogin();
    }

    @Then("User must navigate to the home page {string}")
    public void user_must_navigate_to_the_home_page(String title) throws InterruptedException{
        PageObjectManager.getPageObjectManager().getLoginPage().getTitle(title);
    }
    // profile update page
    @Given("User must logged in successfully")
    public void user_must_logged_in_successfully() {
    }
    @When("User must click the profile update button")
    public void user_must_click_the_profile_update_button () {
        PageObjectManager.getPageObjectManager().getProfileUpdatePage().getProfile();
    }
    @Then("User must navigate to the profile update page")
    public void user_must_navigate_to_the_profile_update_page() {
    }


    // resume upload

    @Given("the user is on the profile page")
    public void the_user_is_on_the_profile_page() {
    }
    @When("the user clicks  under Quick Links")
    public void the_user_clicks_under_quick_links() {
        PageObjectManager.getPageObjectManager().getResume_upload().getRes();
    }
    @When("the user uploads the file {string}")
    public void the_user_uploads_the_file(String string) {

    }
    @Then("the success message {string} is displayed")
    public void the_success_message_is_displayed(String string) {
    }
    @Then("the resume section shows the file name {string}")
    public void the_resume_section_shows_the_file_name(String string) {
    }
    @Then("the resume button label changes to {string}")
    public void the_resume_button_label_changes_to(String string) {
    }

    // resume headline

    @When("the user clicks the {string} under Quick Links")
    public void the_user_clicks_the_under_quick_links(String string) {
    }
    @When("the user enters the words equal or more than five words")
    public void the_user_enters_the_words_equal_or_more_than_five_words() {
    }
    @When("the user enters the save button")
    public void the_user_enters_the_save_button() {
            }
    @Then("profile updated successfully pop up message will come")
    public void profile_updated_successfully_pop_up_message_will_come() {
    }
    @When("the user closes the popup message")
    public void the_user_closes_the_popup_message() {
          }
    @Then("profile update page will be back")
    public void profile_update_page_will_be_back() {
    }

    // key skills
    @Then("key skills popup will come")
    public void key_skills_popup_will_come() {
    }
    @When("the user either type the skills or select from the below skills")
    public void the_user_either_type_the_skills_or_select_from_the_below_skills() {
    }
    @Then("the skills are added to the skill sets")
    public void the_skills_are_added_to_the_skill_sets() {
    }
    @When("the user press the save button")
    public void the_user_press_the_save_button() {
    }
    @Then("{string} message will come  and profile update page will be back")
    public void message_will_come_and_profile_update_page_will_be_back(String string) {
    }
// education page
    @When("the user clicks the add under Quick Links")
    public void the_user_clicks_the_add_under_quick_links() {
    }
    @When("user select the {string} in the Education field")
    public void user_select_the_in_the_education_field(String string) {
    }




    @When("user enter the {string} in the University field")
    public void user_enter_the_in_the_university_field(String string) {
    }
    @When("user select the {string} course in the Course field")
    public void user_select_the_course_in_the_course_field(String string) {
    }
    @When("user select the {string} in the specilization field")
    public void user_select_the_in_the_specilization_field(String string) {
    }
    @When("user select the {string} in the Course type")
    public void user_select_the_in_the_course_type(String string) {
    }
    @When("user select the Starting year as {string} and Ending year as\"{int}\" in the Course Duration field")
    public void user_select_the_starting_year_as_and_ending_year_as_in_the_course_duration_field(String string, Integer int1) {
    }
    @When("user select the {string} in the Grading System")
    public void user_select_the_in_the_grading_system(String string) {
    }
    @When("enter the {string} in the marks field")
    public void enter_the_in_the_marks_field(String string) {
    }
    @When("click the save button")
    public void click_the_save_button() {
    }
    @Then("Successfully saved message is displayed and back to the profile update page")
    public void successfully_saved_message_is_displayed_and_back_to_the_profile_update_page() {
    }

    // IT skills page
    @Then("IT skills popup will come")
    public void it_skills_popup_will_come() {
    }
    @Then("enter {string} in the Skill\\/Software name field")
    public void enter_in_the_skill_software_name_field(String string) {
    }
    @Then("enter {string} in the Software version field")
    public void enter_in_the_software_version_field(String string) {
    }
    @Then("enter {string} in the last used year")
    public void enter_in_the_last_used_year(String string) {
    }
    @Then("enter {string} years and {int} months\" in the Experience field")
    public void enter_years_and_months_in_the_experience_field(String string, Integer int1) {
    }
}