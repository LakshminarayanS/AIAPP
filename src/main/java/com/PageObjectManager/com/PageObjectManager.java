package com.PageObjectManager.com;

import org.openqa.selenium.WebDriver;

import com.PageObjectModel.com.AI_JDCreator_Page;
import com.PageObjectModel.com.Courses_Page;
import com.PageObjectModel.com.Event_Page;
import com.PageObjectModel.com.Job_Portal_Page;
import com.PageObjectModel.com.Login_Page;
import com.PageObjectModel.com.Mentors_Page;
import com.PageObjectModel.com.Registration_Page;
import com.PageObjectModel.com.SignUpandSignOut_Page;
import com.aventstack.extentreports.Status;
import com.utils.ExtentReportManager;

public class PageObjectManager {

	private WebDriver driver;

	private Registration_Page regpage;

	private SignUpandSignOut_Page signpage;

	private AI_JDCreator_Page aijdpage;

	private Job_Portal_Page jobportalpage;

	private Login_Page loginpage;

	private Courses_Page courses;

	private Mentors_Page mentors;
	
	private Event_Page events;

	public PageObjectManager(WebDriver driver) {

		this.driver = driver;
		ExtentReportManager.log(Status.INFO, "Initializing PageObjectManager with WebDriver instance.");
	}

	public Registration_Page getRegpage() {

		if (regpage == null) {
			ExtentReportManager.log(Status.INFO, "Initializing Registration Page Object.");
			regpage = new Registration_Page(driver);
		}
		return regpage;

	}

	public SignUpandSignOut_Page getSignpage() {

		if (signpage == null) {
			ExtentReportManager.log(Status.INFO, "Initializing SignUp and SignOut Page Object.");
			signpage = new SignUpandSignOut_Page(driver);
		}
		return signpage;
	}

	public AI_JDCreator_Page getAijdpage() {

		if (aijdpage == null) {
			ExtentReportManager.log(Status.INFO, "Initializing AI JD Creator Page Object.");
			aijdpage = new AI_JDCreator_Page(driver);
		}
		return aijdpage;
	}

	public Job_Portal_Page getJobportalpage() {

		if (jobportalpage == null) {
			ExtentReportManager.log(Status.INFO, "Initializing Job Portal Page Object.");
			jobportalpage = new Job_Portal_Page(driver);
		}
		return jobportalpage;
	}

	public Login_Page getLoginPage() {

		if (loginpage == null) {
			ExtentReportManager.log(Status.INFO, "Initializing Login page Object.");
			loginpage = new Login_Page(driver);
		}
		return loginpage;
	}

	public Courses_Page getcourses() {

		if (courses == null) {
			ExtentReportManager.log(Status.INFO, "Initializing Courses page Object.");
			courses = new Courses_Page(driver);
		}
		return courses;
	}

	public Mentors_Page getmentors() {

		if (mentors == null) {
			ExtentReportManager.log(Status.INFO, "Initializing Mentors page Object.");
			mentors = new Mentors_Page(driver);
		}
		return mentors;
	}
	
	public Event_Page getevents() {

		if (events == null) {
			ExtentReportManager.log(Status.INFO, "Initializing Events page Object.");
			events = new Event_Page(driver);
		}
		return events;
	}
	
}
