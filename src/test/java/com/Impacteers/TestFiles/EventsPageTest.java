package com.Impacteers.TestFiles;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.Baseclass.com.BaseClass;
import com.PageObjectManager.com.PageObjectManager;
import com.PageObjectModel.com.Event_Page;
import com.testdata.com.EventTestData;
import com.utils.WordFileReader;

public class EventsPageTest extends BaseClass {

	private static PageObjectManager pom;

	public static String eventName = EventTestData.eventName();

	public static void setPageObjectManager(PageObjectManager pm) {
		if (pm == null) {
			throw new IllegalArgumentException("PageObjectManager cannot be null");
		}
		pom = pm;
	}

	public static void createEvent() {

		try {

			pom = new PageObjectManager(driver);
			clickElement(pom.getevents().getCommunityTab());
			clickElement(pom.getevents().getSelectEventsOption());
			System.out.println("Successfully Reach Events Page");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void basicDetails() {

		try {
			Thread.sleep(5000);
			waitForImplicit_Wait(7);
			waitForElementToBeClickable(pom.getevents().getCreateNewEventBtn());
			clickElement(pom.getevents().getCreateNewEventBtn());

			waitForElementToBeClickable(pom.getevents().getBrowseFilesEventImageorCertificate());
			clickElement(pom.getevents().getBrowseFilesEventImageorCertificate());

			clickElement(pom.getevents().getUploadImageBtn());

			waitForImplicit_Wait(20);
			String uploadimagepath = EventTestData.eventImagePath();
			// String uploadimagepath = "C:\\Users\\LAKSHMINARAYANA\\OneDrive - Javaji
			// Enterprises\\Event Image.png";
			Thread.sleep(2000);
			JobPortalPageTest.uploadFile(uploadimagepath);

			clickElement(pom.getevents().getApplyBtn());

			setText(pom.getevents().getEnterEventName(), EventTestData.eventName());
			clickElement(pom.getevents().getSelectEventCategory());
			Event_Page.getEventCategoryText(EventTestData.eventCategory()).click();
			// setText(pom.getevents().getEnterEventDescription(),
			// EventTestData.eventDescription());

			/*
			 * String content = Files.readString(Paths.get("C:/data/paragraph.txt")); //
			 * Need to create Desc txt file
			 * 
			 * WebElement des = pom.getevents().getEnterEventDescription();
			 * 
			 * for (String line : content.split("\n")) { des.sendKeys(line);
			 * des.sendKeys(Keys.ENTER); }
			 */

			String filePath = "C:\\Users\\LAKSHMINARAYANA\\OneDrive - Javaji Enterprises\\Event Desc File.docx";

			String htmlContent = WordFileReader.readDocxAsHtml(filePath);

			WebElement editor = pom.getevents().getEnterEventDescription();

			JavascriptExecutor js = (JavascriptExecutor) driver;

			js.executeScript("arguments[0].innerHTML = arguments[1];", editor, htmlContent);

			// Multiple lines event description with Plain Text code
			/*
			 * String content = WordFileReader.readDocx(filePath);
			 * 
			 * WebElement descriptionElement = pom.getevents().getEnterEventDescription();
			 * descriptionElement.click(); descriptionElement.sendKeys(content);
			 * 
			 * scrollToElement(pom.getevents().getRegistrationDateText());
			 */

			clickElement(pom.getevents().getRegStartDate());
			Event_Page.clickActiveDateByIndex(EventTestData.eventReg_StartDate());
			clickElement(pom.getevents().getRegEndDate());
			Event_Page.clickActiveDateByIndex(EventTestData.eventReg_Enddate());

			clickElement(pom.getevents().getRegStartTime());
			Event_Page.selectHour(EventTestData.eventReg_StartHours());
			Event_Page.selectMinutes(EventTestData.eventReg_StartMinutes());
			Event_Page.selectAMPM(EventTestData.eventReg_StartAMPM());
			clickElement(pom.getevents().getOkbtn());

			clickElement(pom.getevents().getRegEndTime());
			Event_Page.selectHour(EventTestData.eventReg_EndHours());
			Event_Page.selectMinutes(EventTestData.eventReg_EndMinutes());
			Event_Page.selectAMPM(EventTestData.eventReg_EndAMPM());
			clickElement(pom.getevents().getOkbtn());

			clickElement(pom.getevents().getPartiType_IndividualBtn());
			clickElement(pom.getevents().getPartiCount_LimitedBtn());
			// clickElement(pom.getevents().getTotalNoofParticipationCustomEntry());

			// setText(pom.getevents().getTotalNoofParticipationCustomEntry(), "25");

			clickElement(pom.getevents().getTotal20Participent());

			clickElement(pom.getevents().getEventFee_FreeBtn());

			clickElement(pom.getevents().getPrizePool_CashPrizeBtn());
			clickElement(pom.getevents().getSelectPrizePool_Position());
			clickElement(pom.getevents().getFirst_Position());

			setText(pom.getevents().getPrizePoolTitleEntry_Position1(), EventTestData.eventPrizePoolEntry1());
			setText(pom.getevents().getEnter_PrizeAmount(), EventTestData.eventPrizeAmount());

			Thread.sleep(1000);

			clickElement(pom.getevents().getAddMoreOptionBtn());

			clickElement(pom.getevents().getPrizePool_MedalBtn());
			clickElement(pom.getevents().getSelectPrizePool_Position());
			clickElement(pom.getevents().getSecond_Position());
			setText(pom.getevents().getPrizePoolTitleEntry_Position2(), EventTestData.eventPrizePoolEntry2());

			clickElement(pom.getevents().getSelectEventVisibility());
			clickElement(pom.getevents().getSelectVisibility_Public());

			clickElement(pom.getevents().getSelectEventFormat());
			clickElement(pom.getevents().getSelectEvent_Online());

			clickElement(pom.getevents().getBtnContinue());

			System.out.println("Successfully entered the Basic Details");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void scrollEndOfPage() {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0, 1000);");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void scrollDown(int pixels) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, arguments[0]);", pixels);
	}

	public static void eventSetup() {

		try {

			clickElement(pom.getevents().getSelectQuizRound());
			setText(pom.getevents().getEnterEventRoundName(), EventTestData.eventRound1Name());
			setText(pom.getevents().getEnterEventRoundDesc(), EventTestData.eventRound1Desc());

			clickElement(pom.getevents().getSelectEvaluationType());
			clickElement(pom.getevents().getSelectManualEvaluation());
			clickElement(pom.getevents().getTotalShortlistCandidateNextRound());
			setText(pom.getevents().getEnterShortlistcandidates(), EventTestData.eventShortListCandidates());

			clickElement(pom.getevents().getLimitedQuizTime());
			clickElement(pom.getevents().getQuizTimeLimit_15Min());

			clickElement(pom.getevents().getRoundStartDate());
			Event_Page.clickActiveDateByIndex(EventTestData.eventRound1StartDate());
			clickElement(pom.getevents().getRoundEndDate());
			Event_Page.clickActiveDateByIndex(EventTestData.eventRound1EndDate());

			clickElement(pom.getevents().getRoundStartTime());
			Event_Page.selectHour(EventTestData.eventRound1StartHours());
			Event_Page.selectMinutes(EventTestData.eventRound1StartMinutes());
			Event_Page.selectAMPM(EventTestData.eventRound1StartAMPM());
			clickElement(pom.getevents().getOkbtn());

			Thread.sleep(1000);
			clickElement(pom.getevents().getRoundEndTime());
			Event_Page.selectHour(EventTestData.eventRound1EndHours());
			Event_Page.selectMinutes(EventTestData.eventRound1EndMinutes());
			Event_Page.selectAMPM(EventTestData.eventRound1EndAMPM());
			clickElement(pom.getevents().getOkbtn());

			clickElement(pom.getevents().getRoundResultAnnoncementDate());
			Event_Page.clickActiveDateByIndex(EventTestData.eventRound1ResultDate());

			clickElement(pom.getevents().getRoundResultAnnoncementTime());
			Event_Page.selectHour(EventTestData.eventRound1ResultHours());
			Event_Page.selectMinutes(EventTestData.eventRound1ResultMinutes());
			Event_Page.selectAMPM(EventTestData.eventRound1ResultAMPM());
			clickElement(pom.getevents().getOkbtn());

			clickElement(pom.getevents().getBtnContinue());

			System.out.println("Successfully entered the Event Setup rounds");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void bulkUploadQuestions() {

		try {

			clickElement(pom.getevents().getBulkUploadBtn());
			clickElement(pom.getevents().getClicktoBrowse_BulkQuestions());

			waitForImplicit_Wait(20);
			String uploadBulkFile = EventTestData.eventRound1UploadBulkFile();
			JobPortalPageTest.uploadFile(uploadBulkFile);

			clickElement(pom.getevents().getDoneButton());

			clickElement(pom.getevents().getBtnContinue());

			System.out.println("Successfully upload Bulk Upload Questions");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void addExplicitQuestions() {

		try {
			// Question 1
			waitForImplicit_Wait(2);
			Event_Page.clickQuestionType(EventTestData.eventQuestion1Num(), EventTestData.eventQuestion1Type());
			waitForImplicit_Wait(3);
			Event_Page.enterQuestionTextincheckBoxMultiChioce(EventTestData.eventEnterQuestion1Num(),
					EventTestData.eventEntertQuestion1_Question());
			waitForImplicit_Wait(3);
			Thread.sleep(1000);
			Event_Page.enterCheckBoxOption(EventTestData.eventEnterQuestion1Num(),
					EventTestData.eventEnterQuestion1Num(), EventTestData.eventQuestion1_FirstOptionText());
			Event_Page.clickAddMoreOptionByQuestion(EventTestData.eventQuestion1_AddMoreOption());
			Event_Page.enterCheckBoxOption(EventTestData.eventEnterQuestion1Num(),
					EventTestData.eventQuestion1_SecondOptionNum(), EventTestData.eventQuestion1_SecondOptionText());
			Event_Page.clickAddMoreOptionByQuestion(EventTestData.eventQuestion1_AddMoreOption());
			Event_Page.enterCheckBoxOption(EventTestData.eventEnterQuestion1Num(),
					EventTestData.eventQuestion1_ThirdOptionNum(), EventTestData.eventQuestion1_ThirdOptionText());
			Event_Page.clickAddMoreOptionByQuestion(EventTestData.eventQuestion1_AddMoreOption());
			Event_Page.enterCheckBoxOption(EventTestData.eventEnterQuestion1Num(),
					EventTestData.eventQuestion1_FourthOptionNum(), EventTestData.eventQuestion1_FourthOptionText());
			Event_Page.clickAddMoreOptionByQuestion(EventTestData.eventQuestion1_AddMoreOption());
			Event_Page.enterCheckBoxOption(EventTestData.eventEnterQuestion1Num(),
					EventTestData.eventQuestion1_FifthOptionNum(), EventTestData.eventQuestion1_FifthOptionText());
			Event_Page.selectCheckBoxForOption(EventTestData.eventEnterQuestion1Num(),
					EventTestData.eventQuestion1_SelectCheckBoxCrctOpt1());
			Event_Page.selectCheckBoxForOption(EventTestData.eventEnterQuestion1Num(),
					EventTestData.eventQuestion1_SelectCheckBoxCrctOpt2());
			Event_Page.selectCheckBoxForOption(EventTestData.eventEnterQuestion1Num(),
					EventTestData.eventQuestion1_SelectCheckBoxCrctOpt3());

			Event_Page.enterAnswerPoints(EventTestData.eventQuestion1Num(),
					EventTestData.eventQuestion1_AnswerPoints());

			// Question 2
			waitForImplicit_Wait(2);

			clickElement(pom.getevents().getAddNewMultiChoiceQues());

			waitForImplicit_Wait(2);

			Event_Page.clickQuestionType(EventTestData.eventQuestion2Num(), EventTestData.eventQuestion2Type());
			waitForImplicit_Wait(3);
			Event_Page.enterQuestionTextincheckBoxMultiChioce(EventTestData.eventEntertRadioOption1_Question2(),
					EventTestData.eventEntertQuestion2_Question());
			waitForImplicit_Wait(3);
			Thread.sleep(1000);
			Event_Page.enterRadioOptionText(EventTestData.eventEntertRadioOption1_Question2(),
					EventTestData.eventEnterQuestion1Num(), EventTestData.eventQuestion2_FirstOptionText());
			Event_Page.clickAddMoreOptionByQuestion(EventTestData.eventQuestion2_AddMoreOption());
			Event_Page.enterRadioOptionText(EventTestData.eventEntertRadioOption1_Question2(),
					EventTestData.eventQuestion2_SecondOptionNum(), EventTestData.eventQuestion2_SecondOptionText());
			Event_Page.clickAddMoreOptionByQuestion(EventTestData.eventQuestion2_AddMoreOption());
			Event_Page.enterRadioOptionText(EventTestData.eventEntertRadioOption1_Question2(),
					EventTestData.eventQuestion2_ThirdOptionNum(), EventTestData.eventQuestion2_ThirdOptionText());
			Event_Page.clickAddMoreOptionByQuestion(EventTestData.eventQuestion2_AddMoreOption());
			Event_Page.enterRadioOptionText(EventTestData.eventEntertRadioOption1_Question2(),
					EventTestData.eventQuestion2_FourthOptionNum(), EventTestData.eventQuestion2_FourthOptionText());
			Event_Page.clickAddMoreOptionByQuestion(EventTestData.eventQuestion2_AddMoreOption());
			Event_Page.enterRadioOptionText(EventTestData.eventEntertRadioOption1_Question2(),
					EventTestData.eventQuestion2_FifthOptionNum(), EventTestData.eventQuestion2_FifthOptionText());
			Thread.sleep(1000);
			Event_Page.clickDeleteOption(EventTestData.eventEntertRadioOption1_Question2(),
					EventTestData.eventQuestion2_FifthOptionNum());
			Event_Page.selectMultipleChoiceForOption(EventTestData.eventEntertRadioOption1_Question2(),
					EventTestData.eventQuestion2_SelectcrtRadioOption());

			Event_Page.enterAnswerPoints(EventTestData.eventQuestion2Num(),
					EventTestData.eventQuestion2_AnswerPoints());

			// Question 3
			waitForImplicit_Wait(2);

			clickElement(pom.getevents().getAddNewShortTextQues());

			waitForImplicit_Wait(3);
			Event_Page.enterShort_LongTextQuestion(EventTestData.evenEntertQuestion3Num(),
					EventTestData.eventEntertQuestion3_Question());

			Event_Page.enterAnswerPoints(EventTestData.eventQuestion3Num(),
					EventTestData.eventQuestion3_AnswerPoints());

			// Question 4
			waitForImplicit_Wait(2);

			clickElement(pom.getevents().getAddNewLongTextQues());

			waitForImplicit_Wait(3);
			Event_Page.enterShort_LongTextQuestion(EventTestData.evenEntertQuestion4Num(),
					EventTestData.eventEntertQuestion4_Question());

			Event_Page.enterAnswerPoints(EventTestData.eventQuestion4Num(),
					EventTestData.eventQuestion4_AnswerPoints());

			// Delete Question 5
			waitForImplicit_Wait(2);

			clickElement(pom.getevents().getAddNewShortTextQues());

			waitForImplicit_Wait(3);
			Event_Page.enterShort_LongTextQuestion(EventTestData.evenEntertQuestion5Num(),
					EventTestData.eventEntertQuestion5_Question());

			Event_Page.enterAnswerPoints(EventTestData.eventQuestion5Num(),
					EventTestData.eventQuestion5_AnswerPoints());
			waitForImplicit_Wait(3);
			Event_Page.deleteQuestion(EventTestData.eventQuestion5Num());
			waitForImplicit_Wait(2);
			clickElement(pom.getevents().getBtnContinue());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void addMoreRounds() {

		try {

			waitForImplicit_Wait(2);
			clickElement(pom.getevents().getEventSetup_AddMoreRounds());
			clickElement(pom.getevents().getEventSetup_AddMeetRoundType());

			setText(pom.getevents().getEnterEventRoundName(), EventTestData.eventRound2Name());
			setText(pom.getevents().getEnterEventRoundDesc(), EventTestData.eventRound2Desc());

			clickElement(pom.getevents().getRoundStartDate());
			Event_Page.clickActiveDateByIndex(EventTestData.eventRound2StartDate());
			clickElement(pom.getevents().getRoundEndDate());
			Event_Page.clickActiveDateByIndex(EventTestData.eventRound2EndDate());

			clickElement(pom.getevents().getRoundStartTime());
			Event_Page.selectHour(EventTestData.eventRound2StartHours());
			Event_Page.selectMinutes(EventTestData.eventRound2StartMinutes());
			Event_Page.selectAMPM(EventTestData.eventRound2StartAMPM());
			clickElement(pom.getevents().getOkbtn());

			Thread.sleep(1000);
			clickElement(pom.getevents().getRoundEndTime());
			Event_Page.selectHour(EventTestData.eventRound2EndHours());
			Event_Page.selectMinutes(EventTestData.eventRound2EndMinutes());
			Event_Page.selectAMPM(EventTestData.eventRound2EndAMPM());
			clickElement(pom.getevents().getOkbtn());

			clickElement(pom.getevents().getBtnContinue());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void assignRoles() {

		try {
			clickElement(pom.getevents().getBtnContinue());
			waitForImplicit_Wait(2);

			// Add Admin User
			clickElement(pom.getevents().getAddMoreAdminUsers());
			setText(pom.getevents().getSearch_AssignRole(), EventTestData.eventAdding_Adminuser());
			Thread.sleep(2500);
			clickElement(pom.getevents().getChooseAssignUsers());
			clickElement(pom.getevents().getBtnContinue());

			// Add Moderator User
			clickElement(pom.getevents().getAddMoreModeratorUsers());
			setText(pom.getevents().getSearch_AssignRole(), EventTestData.eventAdding_Moderatoruser());
			Thread.sleep(2500);
			waitForElementToBeClickable(pom.getevents().getChooseAssignUsers());
			clickElement(pom.getevents().getChooseAssignUsers());
			clickElement(pom.getevents().getBtnContinue());

			// Add Quiz Evaluator
			clickElement(pom.getevents().getAddMoreQuizEvaluatorUsers());
			setText(pom.getevents().getSearch_AssignRole(), EventTestData.eventAdding_QuizEvaluator());
			Thread.sleep(2000);
			clickElement(pom.getevents().getChooseAssignUsers());
			clickElement(pom.getevents().getBtnContinue());

			// Add Meet Host
			clickElement(pom.getevents().getAddMoreMeetHostUsers());
			setText(pom.getevents().getSearch_AssignRole(), EventTestData.eventAdding_MeetHost());
			Thread.sleep(2000);
			clickElement(pom.getevents().getChooseAssignUsers());
			clickElement(pom.getevents().getBtnContinue());

			waitForImplicit_Wait(2);

			clickElement(pom.getevents().getEventPublishBtn());
			Thread.sleep(2000);
			waitForElementToBeClickable(pom.getevents().getBackarrowbtntoEventlist());
			clickElement(pom.getevents().getBackarrowbtntoEventlist());

			waitForImplicit_Wait(2);
			clickElement(pom.getevents().getEventsTab());
			Thread.sleep(2000);

			waitForImplicit_Wait(2);
			clickElement(pom.getevents().getHostingTab());
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void editEvents() {

		try {

			waitForImplicit_Wait(2);
			clickElement(pom.getevents().getHostEventlists());
			Thread.sleep(1000);
			clickElement(pom.getevents().getEventLists());
			Thread.sleep(2000);
			waitForImplicit_Wait(4);
			clickElement(pom.getevents().getEvent3dotsOption());
			waitForImplicit_Wait(2);
			clickElement(pom.getevents().getEventEditOption());
			waitForImplicit_Wait(2);
			clickElement(pom.getevents().getEditBasicDetails());
			clickElement(pom.getevents().getEventFee_PaidBtn());
			setText(pom.getevents().getEventPaidPriceEntry(), "100");
			Thread.sleep(1000);
			clickElement(pom.getevents().getEditUpdateandSave());

			Thread.sleep(2000);
			clickElement(pom.getevents().getEvent3dotsOption());
			waitForImplicit_Wait(2);
			clickElement(pom.getevents().getEventEditOption());
			waitForImplicit_Wait(2);
			clickElement(pom.getevents().getEditPayment());

			setText(pom.getevents().getPanCardNo(), EventTestData.eventPayment_PanNumber());
			setText(pom.getevents().getAccountHolderName(), EventTestData.eventPayment_AccountHolderName());
			clickElement(pom.getevents().getAccountTypeOptions());
			clickElement(pom.getevents().getSelectAccoutType_Savings());
			setText(pom.getevents().getAccountNumber(), EventTestData.eventPayment_AccountNumber());
			setText(pom.getevents().getConfirmAccountNumber(), EventTestData.eventPayment_ConfirmAccountNumber());
			setText(pom.getevents().getEnterIFSCCode(), EventTestData.eventPayment_IFSCCode());
			// clickElement(pom.getevents().getEditUpdateandSave());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void adminScreenHandling() {

		try {

			pom = new PageObjectManager(driver);
			waitForImplicit_Wait(2000);
			waitForElementToBeClickable(pom.getevents().getAdminEventstab());
			clickElement(pom.getevents().getAdminEventstab());
			clickElement(pom.getevents().getSelectEventApprovals());

			Event_Page.clickEventActionButton(eventName, EventTestData.eventAdmintoPublish());

			Thread.sleep(2000);

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public static void afterPublishVerifyEvent() {

		try {

			waitForImplicit_Wait(2);
			setText(pom.getevents().getSearchEvents(), eventName);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void eventRegistration() {

		try {

			clickElement(pom.getevents().getRegisterNowBtn());
			clickElement(pom.getevents().getDetailpage_DetailsTab());
			clickElement(pom.getevents().getDetailpage_StagesTimelineTab());
			clickElement(pom.getevents().getDetailpage_OrganisersTab());
			clickElement(pom.getevents().getDetailpage_PrizePoolTab());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void attendQuiz() {

		try {

			clickElement(pom.getevents().getAttendQuizBtn());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
