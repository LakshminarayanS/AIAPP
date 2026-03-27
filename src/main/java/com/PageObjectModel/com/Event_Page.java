package com.PageObjectModel.com;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.Baseclass.com.BaseClass;

import io.netty.handler.timeout.TimeoutException;

public class Event_Page extends BaseClass {

	private static WebDriver driver;

	public Event_Page(WebDriver ep) {

		this.driver = ep;
		PageFactory.initElements(ep, this);
	}

	@FindBy(xpath = "//span[normalize-space()='Community']")
	private WebElement communityTab;

	@FindBy(xpath = "//div[@role='menuitem'][normalize-space()='Events']")
	private WebElement selectEventsOption;

	@FindBy(xpath = "//div[contains(@class,'tw-p-3 m')][normalize-space()='Create New Event']")
	private WebElement createNewEventBtn;

	@FindBy(xpath = "//button[normalize-space()='Browse Files']")
	private WebElement browseFilesEventImageorCertificate;

	@FindBy(xpath = "//label[normalize-space()='Upload Image']")
	private WebElement uploadImageBtn;

	public WebElement getEditPrizePool_MedalBtn() {
		return editPrizePool_MedalBtn;
	}

	public WebElement getPagination_PreviousPage() {
		return pagination_PreviousPage;
	}

	public WebElement getPagination_NextPage() {
		return pagination_NextPage;
	}

	public WebElement getDetailpage_DetailsTab() {
		return detailpage_DetailsTab;
	}

	public WebElement getDetailpage_StagesTimelineTab() {
		return detailpage_StagesTimelineTab;
	}

	public WebElement getDetailpage_OrganisersTab() {
		return detailpage_OrganisersTab;
	}

	public WebElement getDetailpage_PrizePoolTab() {
		return detailpage_PrizePoolTab;
	}

	public WebElement getEvent_Cancel() {
		return event_Cancel;
	}

	@FindBy(xpath = "//button[normalize-space()='Apply']")
	private WebElement applyBtn;

	@FindBy(xpath = "//button[normalize-space()='Cancel']")
	private WebElement cancelBtn;

	@FindBy(xpath = "//h5[normalize-space()='Registration Dates']")
	private WebElement registrationDateText;

	public WebElement getRegistrationDateText() {
		return registrationDateText;
	}

	public WebElement getUploadImageBtn() {
		return uploadImageBtn;
	}

	public WebElement getApplyBtn() {
		return applyBtn;
	}

	public WebElement getCancelBtn() {
		return cancelBtn;
	}

	@FindBy(xpath = "//input[contains(@class,'tw-w-full tw-h-10 tw-bg-tr')]")
	private WebElement enterEventName;

	public WebElement getEnterEventName() {
		return enterEventName;
	}

	public WebElement getEnterEventRoundName() {
		return enterEventRoundName;
	}

	@FindBy(xpath = "//input[@id='round-name']")
	private WebElement enterEventRoundName;

	@FindBy(xpath = "//div[@class='tw-m-0']//div[@class='tw-flex tw-justify-between tw-items-center tw-w-full tw-gap-2']")
	private WebElement selectEventCategory;

	public static WebElement getEventCategoryText(String text) {
		String xpath = String.format("//div[contains(normalize-space(), '%s')]", text);
		return driver.findElement(By.xpath(xpath));
	}

	@FindBy(xpath = "//div[@class='ql-editor ql-blank']")
	private WebElement enterEventDescription;

	@FindBy(xpath = "//div[@class='ql-editor']")
	private WebElement enterEdit_EventDescription;

	@FindBy(xpath = "//h5[normalize-space(text())='Registration Dates']/following::label[1]/following::button[1]")
	private WebElement regStartDate;

	public WebElement getEditAdd1Day() {
		return editAdd1Day;
	}

	public WebElement getEditAdd2Days() {
		return editAdd2Days;
	}

	public WebElement getEditAdd5Days() {
		return editAdd5Days;
	}

	public WebElement getEditAdd10Days() {
		return editAdd10Days;
	}

	@FindBy(xpath = "//h5[normalize-space(text())='Registration Dates']/following::label[3]/following::button[1]")
	private WebElement regEndDate;

	@FindBy(xpath = "//h5[normalize-space(text())='Registration Dates']/following::label[1]/following::button[2]")
	private WebElement regStartTime;

	@FindBy(xpath = "//h5[normalize-space(text())='Registration Dates']/following::label[3]/following::button[2]")
	private WebElement regEndTime;

	@FindBy(xpath = "//button[normalize-space()='OK']")
	private WebElement okbtn;

	public WebElement getOkbtn() {
		return okbtn;
	}

	@FindBy(xpath = "//button[normalize-space()='Individual']")
	private WebElement partiType_IndividualBtn;

	@FindBy(xpath = "//button[normalize-space()='Team']")
	private WebElement partiType_TeamBtn;

	@FindBy(xpath = "//button[normalize-space()='Not restricted']")
	private WebElement partiCount_NotRestictedBtn;

	@FindBy(xpath = "//button[normalize-space()='Limited']")
	private WebElement partiCount_LimitedBtn;

	@FindBy(xpath = "//button[normalize-space()='Custom']")
	private WebElement totalNoofParticipationCustomEntry;

	@FindBy(xpath = "//button[normalize-space()='20']")
	private WebElement total20Participent;

	public WebElement getTotal20Participent() {
		return total20Participent;
	}

	@FindBy(xpath = "//button[normalize-space()='Free']")
	private WebElement eventFee_FreeBtn;

	@FindBy(xpath = "//button[normalize-space()='Paid']")
	private WebElement eventFee_PaidBtn;

	@FindBy(xpath = "//input[contains(@name,'total_price')]")
	private WebElement eventPaidPriceEntry;

	@FindBy(xpath = "//button[contains(text(),'Nil')]")
	private WebElement prizePool_NilBtn;

	@FindBy(xpath = "//button[normalize-space()='Cash Prize']")
	private WebElement prizePool_CashPrizeBtn;

	@FindBy(xpath = "(//div[contains(@class,'tw-flex')]//button[normalize-space()='Medal'])[2]")
	private WebElement prizePool_MedalBtn;

	@FindBy(xpath = "//button[normalize-space()='Medal']")
	private WebElement editPrizePool_MedalBtn;

	@FindBy(xpath = "//button[normalize-space()='Certificate']")
	private WebElement prizePool_CertificateBtn;

	@FindBy(xpath = "//span[normalize-space()='Select position']")
	private WebElement selectPrizePool_Position;

	@FindBy(xpath = "//div[normalize-space()='1st']")
	private WebElement first_Position;

	@FindBy(xpath = "//div[normalize-space()='2nd']")
	private WebElement second_Position;

	@FindBy(xpath = "//div[normalize-space()='3rd']")
	private WebElement third_Position;

	@FindBy(xpath = "//div[normalize-space()='Except mentioned above']")
	private WebElement exceptmentionedabove_Position;

	@FindBy(xpath = "//input[@name='prizes.0.position_title']")
	private WebElement prizePoolTitleEntry_Position1;

	@FindBy(xpath = "//input[@name='prizes.1.position_title']")
	private WebElement prizePoolTitleEntry_Position2;

	@FindBy(xpath = "//input[@name='prizes.2.position_title']")
	private WebElement prizePoolTitleEntry_Position3;

	public WebElement getPrizePoolTitleEntry_Position1() {
		return prizePoolTitleEntry_Position1;
	}

	public WebElement getPrizePoolTitleEntry_Position2() {
		return prizePoolTitleEntry_Position2;
	}

	public WebElement getPrizePoolTitleEntry_Position3() {
		return prizePoolTitleEntry_Position3;
	}

	@FindBy(xpath = "//input[@placeholder='Enter prize amount']")
	private WebElement enter_PrizeAmount;

	@FindBy(xpath = "//button[normalize-space()='Delete Prize']")
	private WebElement deletePrize;

	@FindBy(xpath = "//div[contains(@class,'tw-flex tw-items-center tw-justify-center')]//*[name()='svg']")
	private WebElement addMore_PrizePoolOption;

	@FindBy(xpath = "//span[normalize-space()='Event Visibility']")
	private WebElement selectEventVisibility;

	@FindBy(xpath = "//button[@aria-controls='radix-:rv:']")
	private WebElement selectEdit_EventVisibility;

	@FindBy(xpath = "//div[normalize-space()='Public']")
	private WebElement selectVisibility_Public;

	@FindBy(xpath = "//div[normalize-space()='Private']")
	private WebElement selectVisibility_Private;

	@FindBy(xpath = "//span[normalize-space()='Event Format']")
	private WebElement selectEventFormat;

	@FindBy(xpath = "//button[contains(@aria-expanded,'true')]//div[contains(@class,'tw-flex tw-justify-between tw-items-center tw')]")
	private WebElement selectEdit_EventFormat;

	@FindBy(xpath = "//div[normalize-space()='Online']")
	private WebElement selectEvent_Online;

	@FindBy(xpath = "//div[normalize-space()='Offline']")
	private WebElement selectEvent_Offline;

	@FindBy(xpath = "//button[normalize-space()='Continue']")
	private WebElement btnContinue;

	@FindBy(xpath = "//div[contains(@class,'tw-text-')]//span[contains(text(),'Back')]")
	private WebElement btnBack;

	public static void clickActiveDateByIndex(String indexToClick) {
		try {
			waitForImplicit_Wait(5);

			String xpath = "//button[contains(@class,'rdp-day') and @type='button' and not(@disabled)]";

			List<WebElement> activeDates = driver.findElements(By.xpath(xpath));

			System.out.println(" Found " + activeDates.size() + " active date buttons.");

			int index = Integer.parseInt(indexToClick);

			if (index <= 0 || index > activeDates.size()) {
				System.out.println(
						"⚠️ Invalid index (" + indexToClick + "). Found only " + activeDates.size() + " elements.");
				return;
			}

			WebElement targetDate = activeDates.get(index - 1);

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", targetDate);

			waitForElementToBeClickable(targetDate);
			targetDate.click();

			System.out.println("✅ Clicked active date button #" + indexToClick);

		} catch (NumberFormatException e) {
			System.out.println("❌ Invalid index format. Please provide a numeric value. Input was: " + indexToClick);
		} catch (StaleElementReferenceException e) {
			System.out.println("⚠️ Element became stale, reloading list and retrying...");
			clickActiveDateByIndex(indexToClick);
		} catch (Exception e) {
			System.out.println("❌ Failed to click active date button: " + e.getMessage());
			e.printStackTrace();
		}
	} 

	public static void selectHoursss(String hour) {
		try {
			hour = hour.trim();

			if (!hour.matches("\\d+")) {
				throw new IllegalArgumentException("Invalid hour value: " + hour);
			}

			String xpath = String.format("//li[@aria-label='%s hours']", hour);

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement hourElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", hourElement);

			hourElement.click();

			System.out.println("✅ Hour selected: " + hour);

		} catch (Exception e) {
			System.out.println("❌ Failed to select hour: " + hour);
			e.printStackTrace();
		}
	}

	public static void selectHourAction(String hour) {
		try {
			hour = hour.trim();
			int targetHour = Integer.parseInt(hour);

			driver.switchTo().activeElement();
			Actions actions = new Actions(driver);

			// Move focus to HOUR column
			// actions.sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).perform();
			// Thread.sleep(150);

			actions.sendKeys(Keys.HOME).perform();
			Thread.sleep(150);

			for (int i = 1; i < targetHour; i++) {
				actions.sendKeys(Keys.ARROW_DOWN).perform();
				Thread.sleep(80);
			}

			actions.sendKeys(Keys.ENTER).perform();

			System.out.println("✅ Hour selected: " + hour);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void selectHour(String time) {
		try {
			time = time.trim();
			int targettime = Integer.parseInt(time);

			driver.switchTo().activeElement();

			Actions actions = new Actions(driver);

			actions.sendKeys(Keys.HOME).perform();
			Thread.sleep(200);

			for (int i = 0; i < targettime; i++) {
				actions.sendKeys(Keys.ARROW_DOWN).perform();
				Thread.sleep(100);
			}

			actions.sendKeys(Keys.ENTER).perform();

			System.out.println("✅ Hour selected successfully: " + time);

		} catch (Exception e) {
			System.out.println("❌ Failed to select hour: " + time);
			e.printStackTrace();
		}
	}

	public static void selectHour1(String hour) {
		try {
			String xpath = String.format("//li[contains(@aria-label, '%s') or @data-hour='%s' or text()='%s']", hour,
					hour, hour);

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
			Thread.sleep(200);

			element.click();

		} catch (TimeoutException e) {
			throw new RuntimeException("Hour '" + hour + "' not found or clickable after 10 seconds", e);
		} catch (Exception e) {
			throw new RuntimeException("Failed to select hour: " + hour, e);
		}
	}

	public static void selectMinutesActions(String minute) {
		try {
			minute = minute.trim();

			if (!minute.matches("\\d+")) {
				throw new IllegalArgumentException("Invalid minute value: " + minute);
			}
			minute = minute.length() == 1 ? "0" + minute : minute;

			String xpath = String.format("//li[@aria-label='%s minutes']", minute);

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement minuteElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", minuteElement);

			minuteElement.click();

			System.out.println("✅ Minutes selected: " + minute);

		} catch (Exception e) {
			System.out.println("❌ Failed to select minutes: " + minute);
			e.printStackTrace();
		}
	}

	public static void selectMinutes(String minute) {
		try {
			minute = minute.trim();
			int targetMinute = Integer.parseInt(minute);

			int step = 5;
			if (targetMinute % step != 0) {
				throw new IllegalArgumentException("Minute must be multiple of 5");
			}

			int moves = targetMinute / step;

			Actions actions = new Actions(driver);
			driver.switchTo().activeElement();

			actions.sendKeys(Keys.HOME).perform();
			Thread.sleep(150);

			for (int i = 0; i < moves; i++) {
				actions.sendKeys(Keys.ARROW_DOWN).perform();
				Thread.sleep(80);
			}
			actions.sendKeys(Keys.ENTER).perform();
			System.out.println("✅ Minutes selected: " + minute);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void selectMeridian(String meridian) {
		try {
			meridian = meridian.trim().toUpperCase();

			Actions actions = new Actions(driver);
			driver.switchTo().activeElement();

			// Move focus to AM/PM column
			// actions.sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ARROW_RIGHT).perform();
			// Thread.sleep(150);

			if ("PM".equals(meridian)) {
				actions.sendKeys(Keys.ARROW_DOWN).perform();
			} else {
				actions.sendKeys(Keys.ARROW_UP).perform();
			}

			actions.sendKeys(Keys.ENTER).perform();
			System.out.println("✅ Meridian selected: " + meridian);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void selectAMPMActions(String meridian) {
		try {
			meridian = meridian.trim().toUpperCase();

			if (!meridian.equals("AM") && !meridian.equals("PM")) {
				throw new IllegalArgumentException("Invalid meridian: " + meridian);
			}

			String xpath = String.format("//li[contains(@aria-label,'%s')]", meridian);

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement meridianElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));

			meridianElement.click();

			System.out.println("✅ Meridian selected: " + meridian);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void selectAMPM(String period) {

		try {

			period = period.toUpperCase().trim();

			String xpath = String.format("//li[contains(@aria-label,'%s')]", period);

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
			Thread.sleep(200);

			element.click();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@FindBy(xpath = "//button[normalize-space()='Locate me']")
	private WebElement offlineLocateMeBtn;

	@FindBy(xpath = "//div[contains(text(),'Quiz')]")
	private WebElement selectQuizRound;

	@FindBy(xpath = "//input[@id='round-name']")
	private WebElement enterRoundName;

	@FindBy(xpath = "//div[@class='ql-editor ql-blank']")
	private WebElement enterEventRoundDesc;

	@FindBy(xpath = "//span[@class='tw-font-xs']")
	private WebElement selectEvaluationType;

	@FindBy(xpath = "//div[normalize-space()='Manual Evaluation']")
	private WebElement selectManualEvaluation;

	@FindBy(xpath = "//div[normalize-space()='Evaluation Not Needed']")
	private WebElement selectEvaluationNotNeeded;

	@FindBy(xpath = "//button[normalize-space()='Custom']")
	private WebElement totalShortlistCandidateNextRound;

	@FindBy(xpath = "//input[@placeholder='Enter value']")
	private WebElement enterShortlistcandidates;

	public WebElement getEnterShortlistcandidates() {
		return enterShortlistcandidates;
	}

	@FindBy(xpath = "//button[normalize-space()='Limited']")
	private WebElement limitedQuizTime;

	@FindBy(xpath = "//button[normalize-space()='15 min']")
	private WebElement QuizTimeLimit_15Min;

	public WebElement getRoundStartDate() {
		return roundStartDate;
	}

	public WebElement getRoundEndDate() {
		return roundEndDate;
	}

	public WebElement getRoundStartTime() {
		return roundStartTime;
	}

	public WebElement getRoundEndTime() {
		return roundEndTime;
	}

	public WebElement getRoundResultAnnoncementDate() {
		return roundResultAnnoncementDate;
	}

	public WebElement getRoundResultAnnoncementTime() {
		return roundResultAnnoncementTime;
	}

	@FindBy(xpath = "//button[normalize-space()='30 min']")
	private WebElement QuizTimeLimit_30Min;

	@FindBy(xpath = "//button[normalize-space()='60 min']")
	private WebElement QuizTimeLimit_60Min;

	@FindBy(xpath = "//h5[normalize-space(text())='Round Dates']/following::label[1]/following::button[1]")
	private WebElement roundStartDate;

	@FindBy(xpath = "//button[@aria-controls='radix-:ro:']")
	private WebElement editRoundStartDate;

	@FindBy(xpath = "//h5[normalize-space(text())='Round Dates']/following::label[3]/following::button[1]")
	private WebElement roundEndDate;

	@FindBy(xpath = "//button[contains(@aria-controls,'radix-:rs:')]")
	private WebElement editRoundEndDate;

	public WebElement getEditRoundStartDate() {
		return editRoundStartDate;
	}

	public WebElement getEditRoundEndDate() {
		return editRoundEndDate;
	}

	public WebElement getEditRoundResultAnnoncementDate() {
		return editRoundResultAnnoncementDate;
	}

	@FindBy(xpath = "//button[normalize-space()='+ 1 Days']")
	private WebElement editAdd1Day;

	@FindBy(xpath = "//button[normalize-space()='+ 2 Days']")
	private WebElement editAdd2Days;

	@FindBy(xpath = "//button[normalize-space()='+ 5 Days']")
	private WebElement editAdd5Days;

	@FindBy(xpath = "//button[normalize-space()='+ 10 Days']")
	private WebElement editAdd10Days;

	@FindBy(xpath = "//h5[normalize-space(text())='Round Dates']/following::label[1]/following::button[2]")
	private WebElement roundStartTime;

	@FindBy(xpath = "//h5[normalize-space(text())='Round Dates']/following::label[3]/following::button[2]")
	private WebElement roundEndTime;

	@FindBy(xpath = "//h5[normalize-space(text())='Result announcement date']/following::label[1]/following::button[1]")
	private WebElement roundResultAnnoncementDate;

	@FindBy(xpath = "//div[contains(@class,'tw-relative tw-m-0')]//button[contains(@type,'button')][normalize-space()='Select Date']")
	private WebElement editRoundResultAnnoncementDate;

	@FindBy(xpath = "//h5[normalize-space(text())='Result announcement date']/following::label[1]/following::button[2]")
	private WebElement roundResultAnnoncementTime;

	@FindBy(xpath = "//div[contains(@class,'tw-text-[14px]')]")
	private WebElement BulkUploadBtn;

	@FindBy(xpath = "//span[@class='tw-text-primary tw-underline tw-cursor-pointer']")
	private WebElement clicktoBrowse_BulkQuestions;

	@FindBy(xpath = "//button[normalize-space()='Download']")
	private WebElement BulkQuiz_TemplateDownload;

	@FindBy(xpath = "//button[contains(text(),'Back')]")
	private WebElement backButton;

	@FindBy(xpath = "//button[normalize-space()='Done']")
	private WebElement doneButton;

	public static void clickQuestionType(String questionNumber, String questionType) {

		String xpath = "//div[contains(@class,'tw-text-base') " + "and contains(normalize-space(),'Question') "
				+ "and contains(normalize-space(),'" + questionNumber + "')] "
				+ "/ancestor::div[contains(@class,'tw-flex')]" + "/following-sibling::div[1]"
				+ "//button[contains(normalize-space(),'" + questionType + "')]";

		WebElement element = driver.findElement(By.xpath(xpath));
		element.click();
	}

	public static void deleteQuestion(String qNo) {
		try {
			int questionNumber = Integer.parseInt(qNo);

			String xpath = String.format("//div[contains(@class,'event-form-card')]"
					+ "[.//div[contains(@class,'tw-text-base') " + "and contains(normalize-space(),'Question') "
					+ "and contains(normalize-space(),'%d')]]" + "//button[@title='Delete Question']", questionNumber);

			driver.findElement(By.xpath(xpath)).click();

		} catch (NumberFormatException e) {
			System.out.println("❌ Invalid question number format. Please provide a numeric value. Input was: " + qNo);
		} catch (Exception e) {
			System.out.println("❌ Failed to delete question " + qNo + ": " + e.getMessage());
			e.printStackTrace();
		}
	}

	@FindBy(xpath = "//button[contains(text(),'Check box')]")
	private WebElement selectCheckBoxBtn;

	@FindBy(xpath = "//textarea[contains(@placeholder,'Enter your question here...')]")
	private WebElement shortTextLongText_Question;

	public static void enterShort_LongTextQuestion(String qNo, String text) {
		try {
			int questionNumber = Integer.parseInt(qNo);

			String xpath = String.format("//textarea[@name='questions.%d.question']", questionNumber);

			WebElement textarea = driver.findElement(By.xpath(xpath));
			textarea.clear();
			textarea.sendKeys(text);
		} catch (Exception e) {
			System.out.println("❌ Failed to enter text for Question " + qNo + ": " + e.getMessage());
			e.printStackTrace();
		}
	}

	public static void checkBoxMultipleChoiceQusType(String qNo) {
		int questionNumber = Integer.parseInt(qNo);
		String xpath = "//input[contains(@name,'questions." + questionNumber + ".question')]";
		driver.findElement(By.xpath(xpath)).click();
	}

	public static void enterQuestionTextincheckBoxMultiChioce(String qNo, String text) {

		int questionNumber = Integer.parseInt(qNo);
		String xpath = "//textarea[@name='questions." + questionNumber + ".question']";

		WebElement input = driver.findElement(By.xpath(xpath));
		input.clear();
		input.sendKeys(text);
	}

	public static void enterMultipleChoiceOption(String qNo, String optionNo, String text) {
		try {
			int questionNumber = Integer.parseInt(qNo);
			int optionNumber = Integer.parseInt(optionNo);

			String xpath = "//textarea[@name='questions." + questionNumber + ".options." + optionNumber + ".option']";
			WebElement inputBox = driver.findElement(By.xpath(xpath));
			inputBox.clear();
			inputBox.sendKeys(text);

			System.out.println("✅ Entered option " + optionNo + " for Question " + qNo + ": " + text);
		} catch (Exception e) {
			System.out.println("❌ Failed to enter multiple choice option: " + e.getMessage());
			e.printStackTrace();
		}
	}

	public static void selectCheckBoxForOption(String qNo, String optionNo) {

		int questionNumber = Integer.parseInt(qNo);
		int optionNumber = Integer.parseInt(optionNo);

		String xpath = String.format("//textarea[@name='questions.%d.options.%d.option']"
				+ "/ancestor::div[contains(@class,'tw-flex')]" + "/preceding-sibling::input[@type='checkbox']",
				questionNumber, optionNumber);

		WebElement checkbox = driver.findElement(By.xpath(xpath));
		checkbox.click();
	}

	public static void enterCheckBoxOption(String qNo, String optionNo, String message) {

		try {
			int questionNumber = Integer.parseInt(qNo);
			int optionNumber = Integer.parseInt(optionNo);

			Thread.sleep(500);
			waitForImplicit_Wait(3);

			String xpath = String.format("//textarea[@name='questions.%d.options.%d.option']", questionNumber,
					optionNumber);

			WebElement optionInput = driver.findElement(By.xpath(xpath));
			optionInput.clear();
			optionInput.sendKeys(message);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void enterRadioOptionText(String qNo, String optionNo, String text) {

		try {

			int questionNumber = Integer.parseInt(qNo);
			int optionNumber = Integer.parseInt(optionNo);
			Thread.sleep(500);
			waitForImplicit_Wait(3);
			String xpath = String.format("//textarea[@name='questions.%d.options.%d.option']", questionNumber,
					optionNumber);

			WebElement optionInput = driver.findElement(By.xpath(xpath));
			optionInput.clear();
			optionInput.sendKeys(text);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void selectMultipleChoiceForOption(String qNo, String optionNo) {

		int questionNumber = Integer.parseInt(qNo);
		int optionNumber = Integer.parseInt(optionNo);

		String xpath = String.format("//textarea[@name='questions.%d.options.%d.option']"
				+ "/ancestor::div[contains(@class,'tw-flex')]" + "/preceding-sibling::input[@type='radio']",
				questionNumber, optionNumber);

		WebElement checkbox = driver.findElement(By.xpath(xpath));
		checkbox.click();
	}

	public static void clickDeleteOption(String qNo, String optionNo) {

		int questionNumber = Integer.parseInt(qNo);
		int optionNumber = Integer.parseInt(optionNo);
		String xpath = String.format("//textarea[@name='questions.%s.options.%s.option']"
				+ "/ancestor::div[contains(@class,'tw-items-center')]" + "//*[contains(@class,'tabler-icon-trash')]",
				questionNumber, optionNumber);

		WebElement deleteIcon = driver.findElement(By.xpath(xpath));
		deleteIcon.click();
	}

	@FindBy(xpath = "//span[contains(@class,'tw-text-[#5B5C5B] tw-font-medium tw-text-[14px]')]")
	private WebElement addMoreOptionBtn;

	public static void clickAddMoreOptionByQuestion(String qNo) {

		int questionNumber = Integer.parseInt(qNo);

		String xpath = "//div[contains(@class,'event-form-card')]" + "[.//div[contains(@class,'tw-text-base') "
				+ "and contains(normalize-space(),'Question') " + "and contains(normalize-space(),'" + questionNumber
				+ "')]]" + "//button[contains(normalize-space(),'Add More Option')]";

		driver.findElement(By.xpath(xpath)).click();
	}

	@FindBy(xpath = "//label[contains(normalize-space(), 'Answer points')]/following::input[@type='number']")
	private WebElement addAnswerPoints;

	public static void enterAnswerPoints(String qNo, String points) {

		int questionNumber = Integer.parseInt(qNo);

		String xpath = "//div[contains(@class,'tw-text-base') " + "and contains(normalize-space(),'Question') "
				+ "and contains(normalize-space(),'" + questionNumber + "')] "
				+ "/ancestor::div[contains(@class,'tw-flex')]" + "/following-sibling::div "
				+ "//label[contains(normalize-space(),'Answer points')]" + "/following::input[@type='number'][1]";

		WebElement input = driver.findElement(By.xpath(xpath));
		input.clear();
		input.sendKeys(points);
	}

	@FindBy(xpath = "//button[normalize-space()='Add checkbox']")
	private WebElement addNewCheckBoxQues;

	@FindBy(xpath = "//button[normalize-space()='Add Multi Choice']")
	private WebElement addNewMultiChoiceQues;

	@FindBy(xpath = "//button[normalize-space()='Add short text']")
	private WebElement addNewShortTextQues;

	@FindBy(xpath = "//button[normalize-space()='Add Long text']")
	private WebElement addNewLongTextQues;

	@FindBy(xpath = "//button[normalize-space()='Edit']")
	private WebElement editEventSetupRounds;

	@FindBy(xpath = "//*[contains(@class,'tabler-icon-trash')]")
	private WebElement deleteEventSetupRounds;

	@FindBy(xpath = "//button[normalize-space()='Add more rounds']")
	private WebElement eventSetup_AddMoreRounds;

	@FindBy(xpath = "//div[contains(text(),'Meet')]")
	private WebElement eventSetup_AddMeetRoundType;

	@FindBy(xpath = "//div[contains(text(),'Quiz')]")
	private WebElement eventSetup_AddQuizRoundType;

	public WebElement getEventSetup_AddMeetRoundType() {
		return eventSetup_AddMeetRoundType;
	}

	public WebElement getEventSetup_AddQuizRoundType() {
		return eventSetup_AddQuizRoundType;
	}

	@FindBy(xpath = "//span[contains(@class,'tw-text-[#095E15] tw')]")
	private WebElement addMoreUser_AssignRole;

	@FindBy(xpath = "//div[normalize-space()='Admin Users']/ancestor::div[contains(@class,'tw-flex')]/following-sibling::div//span[contains(@class,'tw-text-[#095E15]') and normalize-space()='Add more user']")
	private WebElement addMoreAdminUsers;

	@FindBy(xpath = "//div[normalize-space()='Moderator users']/ancestor::div[contains(@class,'tw-flex')]/following-sibling::div//span[contains(@class,'tw-text-[#095E15]') and normalize-space()='Add more user']")
	private WebElement addMoreModeratorUsers;

	@FindBy(xpath = "//div[normalize-space()='Add Meet Host']/ancestor::div[contains(@class,'tw-flex')]/following-sibling::div//span[contains(@class,'tw-text-[#095E15]') and normalize-space()='Add more user']")
	private WebElement addMoreMeetHostUsers;

	@FindBy(xpath = "//div[normalize-space()='Add Quiz Evaluator']/ancestor::div[contains(@class,'tw-flex')]/following-sibling::div//span[contains(@class,'tw-text-[#095E15]') and normalize-space()='Add more user']")
	private WebElement addMoreQuizEvaluatorUsers;

	public WebElement getAddMoreAdminUsers() {
		return addMoreAdminUsers;
	}

	public WebElement getAddMoreModeratorUsers() {
		return addMoreModeratorUsers;
	}

	public WebElement getAddMoreMeetHostUsers() {
		return addMoreMeetHostUsers;
	}

	public WebElement getAddMoreQuizEvaluatorUsers() {
		return addMoreQuizEvaluatorUsers;
	}

	@FindBy(xpath = "//input[contains(@placeholder,'Search by username, Email, Phonenumber')]")
	private WebElement search_AssignRole;

	@FindBy(xpath = "//div[contains(@class,'tw-flex tw-items-center tw-gap-2')]//div[2]")
	private WebElement chooseAssign_Adminusres;

	@FindBy(xpath = "//div[contains(@class,'tw-flex tw-items-center tw-justify-between tw-gap-3 tw-p-2 tw-border tw-rounded-2 tw-cursor-pointer')]")
	private WebElement chooseAssignUsers;

	public WebElement getChooseAssign_Adminusres() {
		return chooseAssign_Adminusres;
	}

	public WebElement getChooseAssignUsers() {
		return chooseAssignUsers;
	}

	@FindBy(xpath = "//input[@type='checkbox']")
	private WebElement selectAssignUser;

	@FindBy(xpath = "//button[normalize-space()='Publish']")
	private WebElement eventPublishBtn;

	public WebElement getCommunityTab() {
		return communityTab;
	}

	public WebElement getSelectEventsOption() {
		return selectEventsOption;
	}

	public WebElement getCreateNewEventBtn() {
		return createNewEventBtn;
	}

	public WebElement getBrowseFilesEventImageorCertificate() {
		return browseFilesEventImageorCertificate;
	}

	public WebElement getSelectEventCategory() {
		return selectEventCategory;
	}

	public WebElement getEnterEventDescription() {
		return enterEventDescription;
	}

	public WebElement getRegStartDate() {
		return regStartDate;
	}

	public WebElement getRegEndDate() {
		return regEndDate;
	}

	public WebElement getRegStartTime() {
		return regStartTime;
	}

	public WebElement getRegEndTime() {
		return regEndTime;
	}

	public WebElement getPartiType_IndividualBtn() {
		return partiType_IndividualBtn;
	}

	public WebElement getPartiType_TeamBtn() {
		return partiType_TeamBtn;
	}

	public WebElement getPartiCount_NotRestictedBtn() {
		return partiCount_NotRestictedBtn;
	}

	public WebElement getPartiCount_LimitedBtn() {
		return partiCount_LimitedBtn;
	}

	public WebElement getTotalNoofParticipationCustomEntry() {
		return totalNoofParticipationCustomEntry;
	}

	public WebElement getEventFee_FreeBtn() {
		return eventFee_FreeBtn;
	}

	public WebElement getEventFee_PaidBtn() {
		return eventFee_PaidBtn;
	}

	public WebElement getEventPaidPriceEntry() {
		return eventPaidPriceEntry;
	}

	public WebElement getPrizePool_NilBtn() {
		return prizePool_NilBtn;
	}

	public WebElement getPrizePool_CashPrizeBtn() {
		return prizePool_CashPrizeBtn;
	}

	public WebElement getPrizePool_MedalBtn() {
		return prizePool_MedalBtn;
	}

	public WebElement getPrizePool_CertificateBtn() {
		return prizePool_CertificateBtn;
	}

	public WebElement getSelectPrizePool_Position() {
		return selectPrizePool_Position;
	}

	public WebElement getFirst_Position() {
		return first_Position;
	}

	public WebElement getSecond_Position() {
		return second_Position;
	}

	public WebElement getThird_Position() {
		return third_Position;
	}

	public WebElement getExceptmentionedabove_Position() {
		return exceptmentionedabove_Position;
	}

	public WebElement getEnter_PrizeAmount() {
		return enter_PrizeAmount;
	}

	public WebElement getDeletePrize() {
		return deletePrize;
	}

	public WebElement getAddMore_PrizePoolOption() {
		return addMore_PrizePoolOption;
	}

	public WebElement getSelectEventVisibility() {
		return selectEventVisibility;
	}

	public WebElement getSelectVisibility_Public() {
		return selectVisibility_Public;
	}

	public WebElement getSelectVisibility_Private() {
		return selectVisibility_Private;
	}

	public WebElement getSelectEventFormat() {
		return selectEventFormat;
	}

	public WebElement getSelectEvent_Online() {
		return selectEvent_Online;
	}

	public WebElement getSelectEvent_Offline() {
		return selectEvent_Offline;
	}

	public WebElement getBtnContinue() {
		return btnContinue;
	}

	public WebElement getBtnBack() {
		return btnBack;
	}

	public WebElement getOfflineLocateMeBtn() {
		return offlineLocateMeBtn;
	}

	public WebElement getSelectQuizRound() {
		return selectQuizRound;
	}

	public WebElement getEnterRoundName() {
		return enterRoundName;
	}

	public WebElement getEnterEventRoundDesc() {
		return enterEventRoundDesc;
	}

	public WebElement getSelectEvaluationType() {
		return selectEvaluationType;
	}

	public WebElement getSelectManualEvaluation() {
		return selectManualEvaluation;
	}

	public WebElement getSelectEvaluationNotNeeded() {
		return selectEvaluationNotNeeded;
	}

	public WebElement getTotalShortlistCandidateNextRound() {
		return totalShortlistCandidateNextRound;
	}

	public WebElement getLimitedQuizTime() {
		return limitedQuizTime;
	}

	public WebElement getQuizTimeLimit_15Min() {
		return QuizTimeLimit_15Min;
	}

	public WebElement getQuizTimeLimit_30Min() {
		return QuizTimeLimit_30Min;
	}

	public WebElement getQuizTimeLimit_60Min() {
		return QuizTimeLimit_60Min;
	}

	public WebElement getBulkUploadBtn() {
		return BulkUploadBtn;
	}

	public WebElement getClicktoBrowse_BulkQuestions() {
		return clicktoBrowse_BulkQuestions;
	}

	public WebElement getBulkQuiz_TemplateDownload() {
		return BulkQuiz_TemplateDownload;
	}

	public WebElement getBackButton() {
		return backButton;
	}

	public WebElement getDoneButton() {
		return doneButton;
	}

	public WebElement getSelectCheckBoxBtn() {
		return selectCheckBoxBtn;
	}

	public WebElement getShortTextLongText_Question() {
		return shortTextLongText_Question;
	}

	public WebElement getAddMoreOptionBtn() {
		return addMoreOptionBtn;
	}

	public WebElement getAddAnswerPoints() {
		return addAnswerPoints;
	}

	public WebElement getAddNewCheckBoxQues() {
		return addNewCheckBoxQues;
	}

	public WebElement getAddNewMultiChoiceQues() {
		return addNewMultiChoiceQues;
	}

	public WebElement getAddNewShortTextQues() {
		return addNewShortTextQues;
	}

	public WebElement getAddNewLongTextQues() {
		return addNewLongTextQues;
	}

	public WebElement getEditEventSetupRounds() {
		return editEventSetupRounds;
	}

	public WebElement getDeleteEventSetupRounds() {
		return deleteEventSetupRounds;
	}

	public WebElement getEventSetup_AddMoreRounds() {
		return eventSetup_AddMoreRounds;
	}

	public WebElement getAddMoreUser_AssignRole() {
		return addMoreUser_AssignRole;
	}

	public WebElement getSearch_AssignRole() {
		return search_AssignRole;
	}

	public WebElement getSelectAssignUser() {
		return selectAssignUser;
	}

	public WebElement getEventPublishBtn() {
		return eventPublishBtn;
	}

	@FindBy(xpath = "//span[normalize-space()='Events']")
	private WebElement adminEventstab;

	@FindBy(xpath = "//div[@class='tw-flex tw-items-center tw-gap-4']")
	private WebElement selectEventApprovals;

	public WebElement getAdminEventstab() {
		return adminEventstab;
	}

	public WebElement getSelectEventApprovals() {
		return selectEventApprovals;
	}

	public static void clickEventActionButton(String eventName, String actionButton) {

		String xpath = "//h3[normalize-space()='" + eventName + "']"
				+ "/ancestor::div[contains(@class,'tw-flex') or contains(@class,'tw-w-full')]"
				+ "//button[.//text()[normalize-space()='" + actionButton + "']]";

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
	}

	@FindBy(xpath = "//div[@class='tw-flex tw-items-center']//*[name()='svg']")
	private WebElement backarrowbtntoEventlist;

	@FindBy(xpath = "//input[@placeholder='Search Events']")
	private WebElement searchEvents;

	@FindBy(xpath = "//a[normalize-space()='Hosting']")
	private WebElement hostingTab;

	@FindBy(xpath = "//a[normalize-space()='Events']")
	private WebElement eventsTab;

	public WebElement getBackarrowbtntoEventlist() {
		return backarrowbtntoEventlist;
	}

	public WebElement getSearchEvents() {
		return searchEvents;
	}

	public WebElement getHostingTab() {
		return hostingTab;
	}

	public WebElement getEventsTab() {
		return eventsTab;
	}

	@FindBy(xpath = "//input[@name='pan_card']")
	private WebElement panCardNo;

	@FindBy(xpath = "//input[@name='account_holder_name']")
	private WebElement accountHolderName;

	@FindBy(xpath = "//span[@class='tw-font-xs']")
	private WebElement accountTypeOptions;

	@FindBy(xpath = "//div[normalize-space()='Savings']")
	private WebElement selectAccoutType_Savings;

	@FindBy(xpath = "//div[normalize-space()='Current']")
	private WebElement selectAccountType_Current;

	@FindBy(xpath = "//input[@name='account_number']")
	private WebElement accountNumber;

	@FindBy(xpath = "//input[@name='confirm_account_number']")
	private WebElement confirmAccountNumber;

	@FindBy(xpath = "//input[@name='ifsc_code']")
	private WebElement enterIFSCCode;

	@FindBy(xpath = "//div[contains(@class,'tw-flex tw-flex-wrap md:tw-flex-nowrap ')]")
	private WebElement eventLists;

	@FindBy(xpath = "//a[normalize-space()='Hosting']")
	private WebElement hostEventlists;

	public WebElement getHostEventlists() {
		return hostEventlists;
	}

	@FindBy(xpath = "//button[.//*[local-name()='svg' and contains(@class,'tabler-icon-dots-vertical')]]")
	private WebElement event3dotsOption;

	@FindBy(xpath = "//span[contains(text(),'Cancel')]")
	private WebElement eventCancelOption;

	@FindBy(xpath = "//button[normalize-space()='Yes']")
	private WebElement cancelEvent_YesOption;

	@FindBy(xpath = "//button[normalize-space()='No']")
	private WebElement cancelEvent_NoOption;

	@FindBy(xpath = "//span[@class='tw-ms-2 tw-text-neutrals-text-default-primary tw-text-t10']//div//div//div//span[contains(text(),'Edit')]")
	private WebElement eventEditOption;

	@FindBy(xpath = "//span[normalize-space()='Basic Details']")
	private WebElement editBasicDetails;

	@FindBy(xpath = "//span[normalize-space()='Round Details']")
	private WebElement editRoundDetails;

	@FindBy(xpath = "//span[normalize-space()='Reschedule']")
	private WebElement editReschedule;

	@FindBy(xpath = "//span[normalize-space()='Prize Pool']")
	private WebElement editPrizePool;

	@FindBy(xpath = "//span[normalize-space()='Assign Roles & Permissions']")
	private WebElement editAssignUserRoles;

	@FindBy(xpath = "//span[normalize-space()='Payment']")
	private WebElement editPayment;

	@FindBy(xpath = "//div[normalize-space()='Back']")
	private WebElement editBackButton;

	@FindBy(xpath = "//button[normalize-space()='Update and Save']")
	private WebElement editUpdateandSave;

	public WebElement getPanCardNo() {
		return panCardNo;
	}

	public WebElement getAccountHolderName() {
		return accountHolderName;
	}

	public WebElement getEnterEdit_EventDescription() {
		return enterEdit_EventDescription;
	}

	public WebElement getSelectEdit_EventVisibility() {
		return selectEdit_EventVisibility;
	}

	public WebElement getSelectEdit_EventFormat() {
		return selectEdit_EventFormat;
	}

	public WebElement getAccountTypeOptions() {
		return accountTypeOptions;
	}

	public WebElement getSelectAccoutType_Savings() {
		return selectAccoutType_Savings;
	}

	public WebElement getSelectAccountType_Current() {
		return selectAccountType_Current;
	}

	public WebElement getAccountNumber() {
		return accountNumber;
	}

	public WebElement getConfirmAccountNumber() {
		return confirmAccountNumber;
	}

	public WebElement getEnterIFSCCode() {
		return enterIFSCCode;
	}

	public WebElement getEventLists() {
		return eventLists;
	}

	public WebElement getEvent3dotsOption() {
		return event3dotsOption;
	}

	public WebElement getEventCancelOption() {
		return eventCancelOption;
	}

	public WebElement getCancelEvent_YesOption() {
		return cancelEvent_YesOption;
	}

	public WebElement getCancelEvent_NoOption() {
		return cancelEvent_NoOption;
	}

	public WebElement getEventEditOption() {
		return eventEditOption;
	}

	public WebElement getEditBasicDetails() {
		return editBasicDetails;
	}

	public WebElement getEditRoundDetails() {
		return editRoundDetails;
	}

	public WebElement getEditReschedule() {
		return editReschedule;
	}

	public WebElement getEditPrizePool() {
		return editPrizePool;
	}

	public WebElement getEditAssignUserRoles() {
		return editAssignUserRoles;
	}

	public WebElement getEditPayment() {
		return editPayment;
	}

	public WebElement getEditBackButton() {
		return editBackButton;
	}

	public WebElement getEditUpdateandSave() {
		return editUpdateandSave;
	}

	// Attend Event

	@FindBy(xpath = "//button[normalize-space()='Register now']")
	private WebElement registerNowBtn;

	@FindBy(xpath = "//button[normalize-space()='Attend Quiz']")
	private WebElement attendQuizBtn;

	@FindBy(xpath = "//textarea[@placeholder='Type your answer...']")
	private WebElement enterYourAnswer;

	@FindBy(xpath = "//button[normalize-space()='Submit Answer']")
	private WebElement submitAnswerBtn;

	@FindBy(xpath = "//button[normalize-space()='Skip']")
	private WebElement questionSkipBtn;

	@FindBy(xpath = "//button[normalize-space()='Previous Question']")
	private WebElement previousQuestionBtn;

	@FindBy(xpath = "//button[normalize-space()='Submit Quiz Now']")
	private WebElement submitQuizNowBtn;

	@FindBy(xpath = "//button[normalize-space()='Back to Home']")
	private WebElement backToHomeBtn;

	@FindBy(xpath = "//button[normalize-space()='Start Evaluation']")
	private WebElement startEvaluationBtn;

	@FindBy(xpath = "//button[normalize-space()='Evaluate']")
	private WebElement evaluateBtn;

	@FindBy(xpath = "//button[normalize-space()='View shortlisted']")
	private WebElement viewShortlistedBtn;

	@FindBy(xpath = "//button[normalize-space()='Modify']")
	private WebElement modifyBtn;

	@FindBy(xpath = "//button[normalize-space()='Announce Final Results']")
	private WebElement announceFinalResultBtn;

	@FindBy(xpath = "//button[normalize-space()='View Answers']")
	private WebElement viewAnswersBtn;

	@FindBy(xpath = "//button[normalize-space()='View Leaderboard']")
	private WebElement viewLeaderboardBtn;

	@FindBy(xpath = "//button[contains(@class,'tw-py-4 tw-px-1 tw-text-sm tw-w-full tw-tracking-wider tw-text-black')]")
	private WebElement shortlistedTab;

	@FindBy(xpath = "//button[contains(@class,'tw-py-4 tw-px-1 tw-text-sm tw-w-full tw-tracking-wider tw-text-gray')]")
	private WebElement overallPointsTab;

	@FindBy(xpath = "//button[contains(@aria-label,'Go to previous page')]")
	private WebElement gotoPreviousShortlistPage;

	@FindBy(xpath = "//button[contains(@aria-label,'Go to next page')]")
	private WebElement gotoNextShortlistPage;

	@FindBy(xpath = "//button[normalize-space()='All']")
	private WebElement all_overallListPoint;

	@FindBy(xpath = "//button[normalize-space()='Top 3']")
	private WebElement top3_PointList;

	@FindBy(xpath = "//button[normalize-space()='Top 5']")
	private WebElement top5_PointList;

	@FindBy(xpath = "//button[normalize-space()='Top 10']")
	private WebElement top10_PointList;

	@FindBy(xpath = "//button[normalize-space()='Top 50']")
	private WebElement top50_PointList;

	public WebElement getOverallPointsTab() {
		return overallPointsTab;
	}

	public WebElement getGotoPreviousShortlistPage() {
		return gotoPreviousShortlistPage;
	}

	public WebElement getGotoNextShortlistPage() {
		return gotoNextShortlistPage;
	}

	public WebElement getAll_overallListPoint() {
		return all_overallListPoint;
	}

	public WebElement getTop3_PointList() {
		return top3_PointList;
	}

	public WebElement getTop5_PointList() {
		return top5_PointList;
	}

	public WebElement getTop10_PointList() {
		return top10_PointList;
	}

	public WebElement getTop50_PointList() {
		return top50_PointList;
	}

	public WebElement getStartEvaluationBtn() {
		return startEvaluationBtn;
	}

	public WebElement getEvaluateBtn() {
		return evaluateBtn;
	}

	public WebElement getViewShortlistedBtn() {
		return viewShortlistedBtn;
	}

	public WebElement getModifyBtn() {
		return modifyBtn;
	}

	public WebElement getAnnounceFinalResultBtn() {
		return announceFinalResultBtn;
	}

	public WebElement getViewAnswersBtn() {
		return viewAnswersBtn;
	}

	public WebElement getViewLeaderboardBtn() {
		return viewLeaderboardBtn;
	}

	public WebElement getShortlistedTab() {
		return shortlistedTab;
	}

	public WebElement getRegisterNowBtn() {
		return registerNowBtn;
	}

	public WebElement getAttendQuizBtn() {
		return attendQuizBtn;
	}

	public WebElement getEnterYourAnswer() {
		return enterYourAnswer;
	}

	public WebElement getSubmitAnswerBtn() {
		return submitAnswerBtn;
	}

	public WebElement getQuestionSkipBtn() {
		return questionSkipBtn;
	}

	public WebElement getPreviousQuestionBtn() {
		return previousQuestionBtn;
	}

	public WebElement getSubmitQuizNowBtn() {
		return submitQuizNowBtn;
	}

	public WebElement getBackToHomeBtn() {
		return backToHomeBtn;
	}

	@FindBy(xpath = "//li[1]//button[1]//*[name()='svg']")
	private WebElement pagination_PreviousPage;

	@FindBy(xpath = "//li[6]//button[1]//*[name()='svg']")
	private WebElement pagination_NextPage;

	@FindBy(xpath = "//button[normalize-space()='Details']")
	private WebElement detailpage_DetailsTab;

	@FindBy(xpath = "//button[normalize-space()='Stages and Timeline']")
	private WebElement detailpage_StagesTimelineTab;

	@FindBy(xpath = "//button[normalize-space()='Organisers']")
	private WebElement detailpage_OrganisersTab;

	@FindBy(xpath = "//button[normalize-space()='Prize pool']")
	private WebElement detailpage_PrizePoolTab;

	@FindBy(xpath = "//div[contains(@dir,'ltr')]//div[2]")
	private WebElement event_Cancel;

}
