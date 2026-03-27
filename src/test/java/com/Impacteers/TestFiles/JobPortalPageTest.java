package com.Impacteers.TestFiles;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.Baseclass.com.BaseClass;
import com.PageObjectManager.com.PageObjectManager;
import com.utils.URLUtils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class JobPortalPageTest extends BaseClass {

	private static PageObjectManager pom;

	/*
	 * public JobPortalPageTest(PageObjectManager pom) { if (pom == null) { throw
	 * new IllegalArgumentException("PageObjectManager cannot be null"); } this.pom
	 * = pom; }
	 */
	
	public static void setPageObjectManager(PageObjectManager pm) {
		if (pm == null) {
			throw new IllegalArgumentException("PageObjectManager cannot be null");
		}
		pom = pm;
	}


	public static void testEnterJobPage() {

		try {
			pom = new PageObjectManager(driver);

			waitForImplicit_Wait(20);
			isElementDisplayed(pom.getJobportalpage().getCareerTab());

			System.out.println("Careertab element successfully displayed");

			isElementSelected(pom.getJobportalpage().getCareerTab());

			System.out.println("Careertab element able to Select");

			// waitForElementToBeClickable(pom.getJobportalpage().getCareerTab());

			WebElement careerElement = pom.getJobportalpage().getCareerTab();

			if (careerElement == null) {
				throw new RuntimeException("Career WebElement is null - Cannot perform click.");
			}

			clickElement(careerElement);
			waitForImplicit_Wait(10);
			clickElement(pom.getJobportalpage().getJobPortalOption());
			waitForImplicit_Wait(20);
			clickElement(pom.getJobportalpage().getAllJobsTab());

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to Reach Job Portal Page.", e);
		}

	}

	public static String testverifyAllJobText(String VerifyAllJobText) {

		try {

			String text = getTextFromElement(pom.getJobportalpage().getVerifyAllJobsText());
			System.out.println("Element text: " + text);
			return text;
		} catch (Exception e) {
			System.err.println("Unexpected error occurred while verifying element text");
			e.printStackTrace();
			return null;
		}
	}

	public static void testSelectJobBySkillsAndVerify(String skills) {

		try {
			waitForImplicit_Wait(10);
			WebElement searchBox = pom.getJobportalpage().getSearchbySkills();
			searchBox.sendKeys(skills, Keys.ENTER);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to Search Job by Skills and Verify.", e);
		}

	}

	public static void testSelectExperience() {

		try {

			waitForImplicit_Wait(10);
			clickElement(pom.getJobportalpage().getExperiencefilter());
			clickElement(pom.getJobportalpage().getExp1to2());

			System.out.println("Successfully Selected the Experience...");

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to Select the experiences.", e);
		}
	}

	public static void testSelectJobType() {

		waitForImplicit_Wait(10);
		clickElement(pom.getJobportalpage().getJobTypeFilter());
		// clickElement(pom.getJobportalpage().getSelectFullTime());
		clickElement(pom.getJobportalpage().getSelectPartTime());
		clickElement(pom.getJobportalpage().getShowResult());
		System.out.println("Successfully Selected the JobType...");
	}

	public static void testSelectAllFilters() {

		try {

			waitForImplicit_Wait(10);
			clickElement(pom.getJobportalpage().getClkAllFilters());
			clickElement(pom.getJobportalpage().getDatePostedOption("All Time"));

			clickElement(pom.getJobportalpage().getExperienceLevel("All Years"));

			waitForImplicit_Wait(10);
			scrollToElement(pom.getJobportalpage().getFiltermoveJobtype());

			clickElement(pom.getJobportalpage().getSelectJobType("Full-time"));
			clickElement(pom.getJobportalpage().getSelectJobType("Part-time"));

			waitForImplicit_Wait(10);
			scrollToElement(pom.getJobportalpage().getFiltermoveCompany());

//			clickElement(pom.getJobportalpage().getFilterCompany("Amazon"));
//			clickElement(pom.getJobportalpage().getFilterCompany("Google"));
//			clickElement(pom.getJobportalpage().getClear());

			waitForImplicit_Wait(10);
			scrollToElement(pom.getJobportalpage().getFiltermoveLocation());

			// setText(pom.getJobportalpage().getEnterLocationFilter(), "Coimbatore");
			// clickElement(pom.getJobportalpage().getFilterLocation("Coimbatore, Tamil
			// Nadu, India"));
			setText(pom.getJobportalpage().getEnterLocationFilter(), "Hyderabad");
			clickElement(pom.getJobportalpage().getFilterLocation("Hyderabad, Telangana, India"));

			waitForImplicit_Wait(10);
			scrollToElement(pom.getJobportalpage().getFiltermoveIndustrytype());

			setText(pom.getJobportalpage().getEnterIndustryTypeFilter(), "IT and Software");
			clickElement(pom.getJobportalpage().getFilterIndustrytype("IT and Software Development"));
			setText(pom.getJobportalpage().getEnterIndustryTypeFilter(), "DevOps");
			clickElement(pom.getJobportalpage().getFilterIndustrytype("DevOps"));

			waitForImplicit_Wait(10);
			clickElement(pom.getJobportalpage().getShowResult());

			System.out.println("Successfully Selected the All Filter Options...");

			waitForImplicit_Wait(10);
			clickElement(pom.getJobportalpage().getResetAllSelection());

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to Select the Filters.", e);
		}
	}

	public static void testScrollJoblist_Details() {

		try {

			waitForImplicit_Wait(10);
			scrollToElement(pom.getJobportalpage().getMovejoblist1st());
			scrollToElement(pom.getJobportalpage().getMovejoblist2nd());
			scrollToElement(pom.getJobportalpage().getMovejoblist3rd());
			Thread.sleep(1000);
			scrollToElement(pom.getJobportalpage().getMovejoblist_top());

			waitForImplicit_Wait(10);
			scrollToElement(pom.getJobportalpage().getMovejobdetail1st());
			scrollToElement(pom.getJobportalpage().getMovejobdetail2nd());
			scrollToElement(pom.getJobportalpage().getMovejobdetail3rd());
			Thread.sleep(1000);

			try {
				scrollToElement(pom.getJobportalpage().getMovejobdetail_top());
			} catch (NoSuchElementException e) {
				System.out.println("⚠️ Easy Apply button not present during scroll test - this is expected");
			}

			System.out.println("Successfully scroll the Job list and Job Details");

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to scroll job list and job details.", e);
		}
	}

	public static String rgbaToHex(String rgba) {

		if (rgba == null || (!rgba.contains("rgba") && !rgba.contains("rgb"))) {
			System.err.println("❗ Unexpected color format: " + rgba);
			return "#000000";
		}

		rgba = rgba.trim().replace("rgba(", "").replace("rgb(", "").replace(")", "");
		String[] parts = rgba.split(",");

		if (parts.length < 3) {
			System.err.println("❗ Incomplete RGB components: " + rgba);
			return "#000000";
		}

		try {
			int r = Integer.parseInt(parts[0].trim());
			int g = Integer.parseInt(parts[1].trim());
			int b = Integer.parseInt(parts[2].trim());

			return String.format("#%02X%02X%02X", r, g, b);
		} catch (NumberFormatException e) {
			System.err.println("❗ Error parsing RGB: " + rgba);
			return "#000000";
		}
	}

	public static void testSaveIconColor() {

		try {
			waitForImplicit_Wait(10);
			WebElement checkbox = driver.findElement(By.cssSelector(".ui-bookmark input[type='checkbox']"));
			WebElement iconElement = pom.getJobportalpage().getSelectSaveIconsymbl();

			clickElement(iconElement);
			waitForImplicit_Wait(10);

			boolean isChecked = (Boolean) ((JavascriptExecutor) driver).executeScript("return arguments[0].checked;",
					checkbox);
			System.out.println("Checkbox checked state: " + isChecked);

			String computedColor = (String) ((JavascriptExecutor) driver)
					.executeScript("return window.getComputedStyle(arguments[0]).color;", iconElement);
			String hexColor = rgbaToHex(computedColor);
			System.out.println("Computed color after click: " + hexColor);

			if (hexColor.equalsIgnoreCase("#309D3F")) {
				System.out.println("✅ Icon is highlighted in green after selection.");
			} else {
				System.out.println("❌ Icon is NOT green. Actual color: " + hexColor);

			}

			clickElement(iconElement);
			waitForImplicit_Wait(10);
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error while verifying save icon color green.", e);
		}
	}

	public static void uploadFile(String filePath) {

		try {

			StringSelection selection = new StringSelection(filePath);
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

			Robot robot = new Robot();
			Thread.sleep(1000);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);

			Thread.sleep(500);

			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error while uploading the resume.", e);
		}

	}

	public static void testClickUnlockmyAIScore() {

		try {

			waitForImplicit_Wait(10);
			pom.getJobportalpage().applyToEasyApplyJob();

			waitForElementToBeClickable(pom.getJobportalpage().getCheckUnlockMyScore());

			waitForImplicit_Wait(10);
			clickElement(pom.getJobportalpage().getCheckUnlockMyScore());

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to Unlock AI Score.", e);
		}
	}

	public static void testUploadResumeAIScorematch() {

		try {

			waitForImplicit_Wait(10);

			clickElement(pom.getJobportalpage().getUploadResumetoUnlockAIScore());
			waitForImplicit_Wait(20);
			String filePath = "C:\\Users\\LAKSHMINARAYANA\\OneDrive - Javaji Enterprises\\Civil Eng HandWritten CV Scanner PDF.pdf";
			// waitForImplicit_Wait(10);
			Thread.sleep(1000);
			uploadFile(filePath);
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to Upload Resume in Unlock AI Score.", e);
		}
	}

	public static String testUserVerifyAIScoreMatchText(String AIScoreMatch) {

		try {

			waitForImplicit_Wait(100);
			String text = getTextFromElement(pom.getJobportalpage().getAIMatchScoreText());
			waitForImplicit_Wait(10);
			System.out.println(text + " ");

			return text;

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to verify AI Job match score.", e);
		}
	}

	public static void testClickAIScoreCancelBtn() {

		try {

			clickElement(pom.getJobportalpage().getAfterAICancelBtnnextcancel());
			// waitForImplicit_Wait(10);
			// clickElement(pom.getJobportalpage().getAfterAICancelBtnnextcancel());
			// clickElement(pom.getJobportalpage().getAIScoreApplyJob());
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to click AI Score Cancel Button.", e);
		}
	}

	public static void testEasyApplyJob() {

		try {

			waitForImplicit_Wait(10);

			// pom.getJobportalpage().applyToEasyApplyJob();

			// List<WebElement> easyApply =
			// driver.findElements(By.xpath("//button[normalize-space()='Easy Apply']")); if
			// (!easyApply.isEmpty()) { easyApply.get(0).click(); }

			WebElement EasyapplyJobBtn = pom.getJobportalpage().getEasyApplybutton();
			waitForElementToBeClickable(EasyapplyJobBtn);

			clickElement(EasyapplyJobBtn);

			waitForImplicit_Wait(15);
			// clickElement(pom.getJobportalpage().getRequiredMoreSkillsField());

			WebElement resumeUpload = pom.getJobportalpage().getUploadResumeAgain();

			waitForElementToBeClickable(resumeUpload);
			resumeUpload.click();
			Thread.sleep(1000);
			// waitForImplicit_Wait(20);
			String filePath = "C:\\Users\\LAKSHMINARAYANA\\OneDrive - Javaji Enterprises\\LakshmiSree HRM 12+ years multiple career path exp.pdf";
			uploadFile(filePath);

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to Easy Apply the job.", e);
		}
	}

	public static void testmultipleresume_Applyjob() {

		try {

			waitForImplicit_Wait(20);
//		String firstfilepath = "C:\\Users\\LAKSHMINARAYANA\\OneDrive - Javaji Enterprises\\Civil Eng HandWritten CV Scanner PDF.pdf";
//
			// String secondfilepath = "C:\\Users\\LAKSHMINARAYANA\\OneDrive - Javaji
			// Enterprises\\LakshmiSree HRM 12+ years multiple career path exp.pdf";

			// waitForImplicit_Wait(10);

			// clickElement(pom.getJobportalpage().getUploadResumeAgain());

			// uploadFile(firstfilepath);

			// waitForImplicit_Wait(10);

			// clickElement(pom.getJobportalpage().getUploadResumeAgain());

			// uploadFile(secondfilepath);
			// waitForImplicit_Wait(10);

	//		String currentUrl = driver.getCurrentUrl();
	//		String jobId = URLUtils.getQueryParamValue(currentUrl, "jobId");

		//	System.out.println("Extracted Job ID: " + jobId);

			waitForElementToBeClickable(pom.getJobportalpage().getApplyJobbutton());
			clickElement(pom.getJobportalpage().getApplyJobbutton());

			Thread.sleep(2000);

			// waitForImplicit_Wait(10);

			/*
			 * String resumeUrl = "d27y1l8ramr5j8.cloudfront.net/" + jobId +
			 * "/resume/LakshmiSreeHRM12yearsmultiplecareerpathexp.pdf";
			 * 
			 * System.out.println("Resume URL: " + resumeUrl);
			 * 
			 * String apiToken =
			 * "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6WyJVc2VyIl0sInNlc3Npb25faWQiOiIwQjk2MUM3MzkzNjVDRUQ1NjI4OEMzMDMwQjREQUI1NyIsInBob25lX251bWJlciI6Ijc0Mjg3MzA4OTQiLCJwcmVmZXJyZWRfdXNlcm5hbWUiOiJsYWtzaG1pbmFyYXlhbmFuLnNAaW1wYWN0ZWVycy5jb20iLCJzaWdudXBfcHJvdmlkZXIiOiJwYXNzd29yZCIsImVtYWlsIjoibGFrc2htaW5hcmF5YW5hbi5zQGltcGFjdGVlcnMuY29tIiwic3ViIjoiYjFiOGI0NGEtZGY5NC00ZTYzLTlmYzUtN2RjOGNhYjk1NzNhIiwiaWF0IjoxNzUyODM2MzQxLCJleHAiOjE3NTgwMjAzNDF9.jszGGNOjlZ2TekSysdF3-5KktYWiwSwAYRVsPHe9gsc";
			 * 
			 * waitForImplicit_Wait(10); String apiUrl =
			 * "https://cdn-test.impacteers-club.com/api/jobmgmt/v1/jobs/" + jobId +
			 * "/apply-job";
			 * 
			 * System.out.println("Apply Job URL : " + apiUrl);
			 * 
			 * waitForImplicit_Wait(10); Response response =
			 * RestAssured.given().header("Authorization", "Bearer " + apiToken)
			 * .header("Content-Type", "application/json")
			 * .body("{ \"applicant_resume_url\": \"" + resumeUrl + "\" }").post(apiUrl);
			 * waitForImplicit_Wait(10); System.out.println("Response:\n" +
			 * response.prettyPrint());
			 * 
			 * Thread.sleep(1000); String resJobId = response.jsonPath().getString("jobid");
			 * String userId = response.jsonPath().getString("userid");
			 * 
			 * System.out.println("jobId from response: " + resJobId);
			 * System.out.println("userId from response: " + userId);
			 * 
			 * Thread.sleep(2000);
			 * 
			 * String query = "SELECT * FROM impacteerstest.myappliedjobs WHERE userid = '"
			 * + userId + "' AND jobid = '" + resJobId + "' ALLOW FILTERING";
			 * 
			 * ResultSet rs = CassandraDBUtil.executeQuery(query);
			 * 
			 * for (Row row : rs) { String userIdFromDB = row.getString("userid"); String
			 * jobIdFromDB = row.getString("jobid");
			 * 
			 * System.out.println("User ID from DB: " + userIdFromDB);
			 * System.out.println("Job ID from DB: " + jobIdFromDB); }
			 * 
			 * CassandraDBUtil.closeSession();
			 */

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to upload resume and Apply job.", e);
		}
	}

	public static Response applyToJob(String jobId, String resumeUrl, String token) {
		return RestAssured.given().header("Authorization", "Bearer " + token).header("Content-Type", "application/json")
				.body("{ \"applicant_resume_url\": \"" + resumeUrl + "\" }")
				.post("https://cdn-test.impacteers-club.com/api/jobmgmt/v1/jobs/" + jobId + "/apply-job");
	}

	public static String testVerifysuccessfullyApliedJob(String successfullyAplied) {

		try {

			waitForImplicit_Wait(10);

			String text = getTextFromElement(pom.getJobportalpage().getVerifyAppliedsuccessfully());
			System.out.println("Element text: " + text);
			waitForImplicit_Wait(10);

			clickElement(pom.getJobportalpage().getClosesuccessfullappliedpop());

			return text;

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to verify the Applied job.", e);
		}

	}

	public static void testjob(String skills, String compan_name, String postedoption) throws Exception {

		clickElement(pom.getJobportalpage().getSelectFreelancer());
		clickElement(pom.getJobportalpage().getSelectTrainee());

		clickElement(pom.getJobportalpage().getSelectIntership());
		clickElement(pom.getJobportalpage().getShowResult());
		clickElement(pom.getJobportalpage().getClear());

		clickElement(pom.getJobportalpage().getCompanyOption());
		clickElement(pom.getJobportalpage().getSelectCompany("Amazon"));
		clickElement(pom.getJobportalpage().getSelectCompany("Google"));
		clickElement(pom.getJobportalpage().getShowResult());

		clickElement(pom.getJobportalpage().getLocationOption());
		setText(pom.getJobportalpage().getEnterLocation(), "Coimbatore");
		waitForElementVisibility(pom.getJobportalpage().getDynamicLocationOption("Coimbatore, Tamil Nadu, India"));
		clickElement(pom.getJobportalpage().getDynamicLocationOption("Coimbatore, Tamil Nadu, India"));
		clickElement(pom.getJobportalpage().getClear());

	}

}
