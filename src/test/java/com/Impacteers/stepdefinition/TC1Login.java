package com.Impacteers.stepdefinition;

import org.openqa.selenium.WebElement;

import com.Baseclass.com.BaseClass;
import com.Impacteers.TestFiles.LoginPageTest;
import com.PageObjectManager.com.PageObjectManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC1Login extends BaseClass {

	private PageObjectManager pom;
	private final LoginPageTest loginPageTest;

	public TC1Login() {

		System.out.println("Initializing WebDriver...");
		try {
			getDriver("chrome");
		} catch (Exception e) {

			e.printStackTrace();
			throw new RuntimeException("Failed to Intialize WebDriver.", e);
		}

		System.out.println("Initializing PageObjectManager...");
		this.pom = new PageObjectManager(driver);

		System.out.println("Initializing LoginPageTest...");
		this.loginPageTest = new LoginPageTest(pom);

		System.out.println("Initialization complete - Driver: " + (driver != null) + ", POM: " + (pom != null)
				+ ", LoginPageTest: " + (loginPageTest != null));
	}

	// PageObjectManager pom = new PageObjectManager(driver);

	/*
	 * @Before public void initialize() throws Exception {
	 * 
	 * getDriver("chrome");
	 * 
	 * // pom = new PageObjectManager(driver);
	 * System.out.println("Initialized WebDriver and PageObjectManager"); }
	 * 
	 * @After public void tearDown() { if (driver != null) { driver.quit();
	 * System.out.println("Closed the browser"); } }
	 */

	@Given("the user navigates to the Impacteers login page")
	public void the_user_navigates_to_the_impacteers_login_page() {

		try {
			getDriver("chrome");
			navigateGetUrl("https://frontend-test.impacteers-club.com/");
			pom = new PageObjectManager(driver);

		} catch (Exception e) {
			// TODO: handle exception
		}

	}

	@When("the user selects Employer and enters the username {string} and {string}")
	public void the_user_selects_employer_and_enters_the_username_and(String username, String password) {

		try {
			waitForElementToBeClickable(pom.getmentors().getBtnsignup());
			clickElement(pom.getmentors().getBtnsignup());
			waitForElementToBeClickable(pom.getmentors().getBtnuser());
			clickElement(pom.getmentors().getBtnuser());
			waitForElementToBeClickable(pom.getmentors().getBtnlogin());
			clickElement(pom.getmentors().getBtnlogin());
			setText(pom.getmentors().getTxtusername(), username);
			setText(pom.getmentors().getTxtpassword(), password);
			waitForElementToBeClickable(pom.getmentors().getBtnuserlogin());
			clickElement(pom.getmentors().getBtnuserlogin());
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	@Then("the user should be successfully logged in and verify {string}")
	public void the_user_should_be_successfully_logged_in_and_verify(String expMsg) {

		try {
			WebElement actMsg = pom.getmentors().getVerifyusername();
			org.junit.Assert.assertEquals(expMsg, actMsg);
			// Assert.assertEquals("Verify", expMsg, actMsg);
		} catch (Exception e) {
			// TODO: handle exception
		}

	}

}
