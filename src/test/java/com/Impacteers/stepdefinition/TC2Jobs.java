package com.Impacteers.stepdefinition;

import com.Baseclass.com.BaseClass;
import com.Impacteers.TestFiles.JobPortalPageTest;
import com.PageObjectManager.com.PageObjectManager;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC2Jobs extends BaseClass {

	private PageObjectManager pom;
	private JobPortalPageTest jobPageTest;

	@When("user should click Career and Jobs Portal")
	public void user_should_click_career_and_jobs_portal() {

		System.out.println("Initializing PageObjectManager...");
		this.pom = new PageObjectManager(driver);

		System.out.println("Is driver null? " + (driver == null));

		if (pom.getJobportalpage() == null) {
			throw new RuntimeException("JobPortalPage not initialized properly");
		}

		System.out.println("Initializing JobPortalPageTest...");
	//	this.jobPageTest = new JobPortalPageTest(pom);

		waitForImplicit_Wait(20);
		JobPortalPageTest.testEnterJobPage();
	}

	@Then("The user successfully visits the jobs screen and verify {string}")
	public void the_user_successfully_visits_the_jobs_screen_and_verify(String expectedText) {

		waitForImplicit_Wait(20);
		JobPortalPageTest.testverifyAllJobText(expectedText);
	}

	@When("User enter in text box as {string} and clicks the enter key")
	public void user_enter_in_text_box_as_and_clicks_the_enter_key(String enterJobRole) {

		JobPortalPageTest.testSelectJobBySkillsAndVerify(enterJobRole);

	}

	@When("User should select  Experience from the option")
	public void user_should_select_experience_from_the_option() {

		JobPortalPageTest.testSelectExperience();
	}

	@When("User should select  Job Type from the option")
	public void user_should_select_job_type_from_the_option() {

		JobPortalPageTest.testSelectJobType();
	}

	@When("user select by using all filters")
	public void user_select_by_using_all_filters() {

		JobPortalPageTest.testSelectAllFilters();

	}

	@When("User can scroll both job listing page and detailed page")
	public void user_can_scroll_both_job_listing_page_and_detailed_page() {

		JobPortalPageTest.testScrollJoblist_Details();

	}

	@When("User click save icon the colour should change")
	public void user_click_save_icon_the_colour_should_change() {

		JobPortalPageTest.testSaveIconColor();

	}

	@When("user click unlock My score and should enter all details")
	public void user_click_unlock_my_score_and_should_enter_all_details() {

		JobPortalPageTest.testClickUnlockmyAIScore();

	}

	@When("user can upload resume and click unlock and AI score will generate")
	public void user_can_upload_resume_and_click_unlock_and_ai_score_will_generate() {

		JobPortalPageTest.testUploadResumeAIScorematch();
	}

	@Then("user should verify {string}")
	public void user_should_verify(String expectedTexts) {

		JobPortalPageTest.testUserVerifyAIScoreMatchText(expectedTexts);
	}

	@When("user can click the Cancel button")
	public void user_can_click_the_cancel_button() {

		JobPortalPageTest.testClickAIScoreCancelBtn();
	}

	@When("User click Easy apply continue by upload resume")
	public void user_click_easy_apply_continue_by_upload_resume() {

		JobPortalPageTest.testEasyApplyJob();

	}

	@When("User can upload multiple resume and select any one and click apply job button")
	public void user_can_upload_multiple_resume_and_select_any_one_and_click_apply_job_button() {

		JobPortalPageTest.testmultipleresume_Applyjob();

	}

	@Then("user should successfully applied job and verify {string}")
	public void user_should_successfully_applied_job_and_verify(String expectedText1) {

		JobPortalPageTest.testVerifysuccessfullyApliedJob(expectedText1);

	}

}
