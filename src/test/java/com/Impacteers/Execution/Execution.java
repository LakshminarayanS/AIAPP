package com.Impacteers.Execution;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Baseclass.com.BaseClass;
import com.Impacteers.TestFiles.EventsPageTest;
import com.Impacteers.TestFiles.JobPortalPageTest;
import com.Impacteers.TestFiles.LoginPageTest;
import com.Impacteers.TestFiles.MentorsPageTest;

public class Execution extends BaseClass {

	// @Test
	public void Menti_Runner() {

		try {

			LoginPageTest.login();
			MentorsPageTest.book_NewSession();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void eventCreation_Runner() {

		try {

			LoginPageTest.login();
			EventsPageTest.createEvent();
			waitForImplicit_Wait(4);
			EventsPageTest.basicDetails();
			waitForImplicit_Wait(4);
			EventsPageTest.eventSetup();
			waitForImplicit_Wait(4);
			EventsPageTest.addExplicitQuestions();
			// EventsPageTest.bulkUploadQuestions();
			waitForImplicit_Wait(4);
			EventsPageTest.addMoreRounds();
			EventsPageTest.assignRoles();
		//	EventsPageTest.editEvents();

			LoginPageTest.adminLogin();
			Thread.sleep(2000);
			handleAlertIfPresent();
			Thread.sleep(2000);
			EventsPageTest.adminScreenHandling();

			Thread.sleep(2000);

			LoginPageTest.login();
			EventsPageTest.createEvent();
			waitForImplicit_Wait(4);
			EventsPageTest.afterPublishVerifyEvent();

			Thread.sleep(2000);
//			driver.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	//@Test
	public void editFlow() {
		
		try {
			
			LoginPageTest.login();
			EventsPageTest.createEvent();
			EventsPageTest.editEvents();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	private void Testdummy() {

	try {
		
		LoginPageTest.login();
		EventsPageTest.createEvent();
		waitForImplicit_Wait(4);
		EventsPageTest.basicDetails();
		waitForImplicit_Wait(4);
		EventsPageTest.eventSetup();
		waitForImplicit_Wait(4);
		EventsPageTest.addExplicitQuestions();
		// EventsPageTest.bulkUploadQuestions();
		waitForImplicit_Wait(4);
		EventsPageTest.addMoreRounds();
		EventsPageTest.assignRoles();
		
		//Check

		
	} catch (Exception e) {
		e.printStackTrace();
	}
	}

//	@Test(dataProvider = "JobData")
	public void ApplyJob_Runner(String VerifyAllJobText, String enterJobRole, String AIScoreMatch,
			String successfullyAplied) {

		try {

			LoginPageTest.login();
			waitForImplicit_Wait(20);
			JobPortalPageTest.testEnterJobPage();

			waitForImplicit_Wait(20);
			JobPortalPageTest.testverifyAllJobText(VerifyAllJobText);

			JobPortalPageTest.testSelectJobBySkillsAndVerify(enterJobRole);

			JobPortalPageTest.testSelectExperience();

			JobPortalPageTest.testSelectJobType();

			JobPortalPageTest.testSelectAllFilters();

			// JobPortalPageTest.testScrollJoblist_Details(); Need to check

			JobPortalPageTest.testSaveIconColor();

			JobPortalPageTest.testClickUnlockmyAIScore();

			JobPortalPageTest.testUploadResumeAIScorematch();

			JobPortalPageTest.testUserVerifyAIScoreMatchText(AIScoreMatch);

			JobPortalPageTest.testClickAIScoreCancelBtn();

			JobPortalPageTest.testEasyApplyJob();

			JobPortalPageTest.testmultipleresume_Applyjob();

			JobPortalPageTest.testVerifysuccessfullyApliedJob(successfullyAplied);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@DataProvider(name = "JobData")
	public Object[][] getJobData() {
		return new Object[][] {
				{ "All Jobs", "Software Engineer", "AI Job match score", "You have successfully applied to" } };
	}

}
