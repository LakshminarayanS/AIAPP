package com.Impacteers.TestFiles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.Baseclass.com.BaseClass;
import com.PageObjectManager.com.PageObjectManager;
import com.testdata.com.LoginTestData;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class LoginPageTest extends BaseClass {

	private static PageObjectManager pom;

	public LoginPageTest(PageObjectManager pom) {
		if (pom == null) {
			throw new IllegalArgumentException("PageObjectManager cannot be null");
		}
		this.pom = pom;
	}

	public static void login() {

		try {
			getDriver(LoginTestData.userBrowser());
			navigateGetUrl(LoginTestData.testURL());
			pom = new PageObjectManager(driver);
			waitForElementToBeClickable(pom.getmentors().getBtnsignup());
			clickElement(pom.getmentors().getBtnsignup());
			waitForElementToBeClickable(pom.getmentors().getBtnuser());
			clickElement(pom.getmentors().getBtnuser());
			waitForElementToBeClickable(pom.getmentors().getBtnlogin());
			clickElement(pom.getmentors().getBtnlogin());
			setText(pom.getmentors().getTxtusername(), LoginTestData.user_UserName());
			setText(pom.getmentors().getTxtpassword(), LoginTestData.user_Password());
			waitForElementToBeClickable(pom.getmentors().getBtnuserlogin());
			clickElement(pom.getmentors().getBtnuserlogin());

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to user login.", e);
		}
	}

	public static void adminLogin() {

		try {
			getDriver(LoginTestData.adminBrowser());
			navigateGetUrl(LoginTestData.testURL());
			pom = new PageObjectManager(driver);
			waitForElementToBeClickable(pom.getmentors().getBtnsignup());
			clickElement(pom.getmentors().getBtnsignup());
			waitForElementToBeClickable(pom.getmentors().getBtnuser());
			clickElement(pom.getmentors().getBtnuser());
			waitForElementToBeClickable(pom.getmentors().getBtnlogin());
			clickElement(pom.getmentors().getBtnlogin());
			setText(pom.getmentors().getTxtusername(), LoginTestData.admin_UserName());
			setText(pom.getmentors().getTxtpassword(), LoginTestData.admin_Password());
			waitForElementToBeClickable(pom.getmentors().getBtnuserlogin());
			clickElement(pom.getmentors().getBtnuserlogin());

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to user Admin login.", e);
		}

	}

	public static void testLogin(String phonenumber) {

		try {

			waitForImplicit_Wait(20);
			clickElement(pom.getLoginPage().getBtnsignup());
			clickElement(pom.getLoginPage().getBtnstudents());
			setText(pom.getLoginPage().getTxtphonenumber(), phonenumber);
			clickElement(pom.getLoginPage().getBtnnext());

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Login failed.", e);
		}

	}

	public static void getOTP(String phonenumber) {

		try {
			String apiToken = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6WyJVc2VyIl0sInNlc3Npb25faWQiOiI1NzFEQTQwM0U3MjhCNjk0RjZBQUVGMkU0REZBNzUyOCIsInBob25lX251bWJlciI6Ijk2NzcxODI3NzIiLCJwcmVmZXJyZWRfdXNlcm5hbWUiOiJ0aHVsdWthbmFtc3dhdGhpQGdtYWlsLmNvbSIsInNpZ251cF9wcm92aWRlciI6InBhc3N3b3JkIiwiZW1haWwiOiJ0aHVsdWthbmFtc3dhdGhpQGdtYWlsLmNvbSIsInN1YiI6IjdkZGY5MDQ5LTM1ZjQtNDdmZC1iOTAwLWJlYWVkYTFhM2E4OCIsImlhdCI6MTc1MjQ3ODAwOSwiZXhwIjoxNzU3NjYyMDA5fQ.1-bd6-wiJCwKGHCsuMsyrmibe80K85ANTR-KlTNQ4ss";
			System.out.println("Attempting to get OTP for phone number: " + phonenumber);

			Response response = RestAssured.given().header("Authorization", "Bearer " + apiToken)
					.header("Content-Type", "application/json").body("{\"emailOrPhone\": \"" + phonenumber + "\"}")
					.post("https://cdn-test.impacteers-club.com/public/auth0/v1/send-otp");

			System.out.println("API Response: " + response.getBody().asString());

			System.out.println("Status Code: " + response.getStatusCode());

			if (response.statusCode() == 200) {
				String otp = response.jsonPath().getString("data");
				System.out.println("OTP: " + otp);
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				By otpInputLocator = By
						.xpath("//input[@class='tw-disabled:tw-cursor-not-allowed focus:!tw-border-none']");
				wait.until(ExpectedConditions.elementToBeClickable(otpInputLocator)).sendKeys(otp);
				driver.findElement(By.xpath("//button[contains (text(),'Continue')]")).click();

			} else {
				System.out.println("OTP is null or empty. Cannot input OTP.");
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("OTP not Received.", e);
		}
	}

	public static String verify(String expectedText) {
		try {

			String text = getTextFromElement(pom.getLoginPage().getTxtusername());
			System.out.println("Element text: " + text);
			waitForImplicit_Wait(20);

			return text;
		} catch (Exception e) {
			System.err.println("Unexpected error occurred while verifying element text");
			e.printStackTrace();
			return null;
		}
	}

}
