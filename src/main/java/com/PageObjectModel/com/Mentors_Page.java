package com.PageObjectModel.com;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Mentors_Page {

	private WebDriver driver;

	public Mentors_Page(WebDriver mp) {

		this.driver = mp;
		PageFactory.initElements(mp, this);
	}

	@FindBy(xpath = "//button[text()='Sign up']")
	private WebElement btnsignup;

	@FindBy(xpath = "//li[text()='Employers']")
	private WebElement btnuser;

	@FindBy(xpath = "//span[contains (text(),'Log In')]")
	private WebElement btnlogin;

	@FindBy(id = "email")
	private WebElement txtusername;

	@FindBy(id = "password")
	private WebElement txtpassword;

	@FindBy(xpath = "//button[normalize-space()='Login']")
	private WebElement btnuserlogin;
	
	@FindBy(xpath = "//div[contains (text(),'Lenin   Bharathi')]")
	private WebElement verifyusername;

	public WebElement getVerifyusername() {
		return verifyusername;
	}

	@FindBy(xpath = "//span[normalize-space()='Learn']")
	private WebElement learnTab;

	@FindBy(xpath = "//div[normalize-space()='Mentorship']")
	private WebElement selectMentorship;

	@FindBy(xpath = "//button[normalize-space()='Explore all']")
	private WebElement exploreAllMentors;

	@FindBy(xpath = "//button[normalize-space()='Free Guidance']")
	private WebElement freeGuidanceButton;

	@FindBy(xpath = "//button[normalize-space()='Paid Guidance']")
	private WebElement paidGuidanceButton;

	@FindBy(xpath = "//button[@id='simple-tab-0']")
	private WebElement MentorsTab;

	@FindBy(xpath = "//button[@id='simple-tab-1']")
	private WebElement Mentor_MyWhishlistTab;

	@FindBy(xpath = "//button[@id='simple-tab-2']")
	private WebElement Mentor_BookingTab;

	@FindBy(xpath = "//input[@placeholder='Search Mentors']")
	private WebElement searchMentors;

	@FindBy(xpath = "//span[normalize-space()='Industry']")
	private WebElement industry_Filter;

	@FindBy(xpath = "//span[normalize-space()='Language']")
	private WebElement language_Filter;

	@FindBy(xpath = "//button[normalize-space()='Clear filter']")
	private WebElement clear_FIlter;

	@FindBy(xpath = "(//button[normalize-space()='Be a mentor'])[1]")
	private WebElement beAMentorButton;

	@FindBy(xpath = "//div[contains(@class,'tw-rounded') and contains(@class,'tw-cursor-pointer')]")
	private List<WebElement> sessionlists;

	@FindBy(xpath = "//span[normalize-space(text())='Free']/ancestor::div[contains(@class,'tw-flex')]/following::button[1]")
	private WebElement freeSeesionBook;

	@FindBy(xpath = "//span[contains (@class,'tw-text-gray-400 tw-line-through')]/ancestor::div[contains(@class,'tw-flex')]/following::button[1]")
	private WebElement discountSessionBook;

	@FindBy(xpath = "//div[contains(@class, 'tw-border tw-border-[#CBCCCB] tw-w')][1]")
	private WebElement saveIcon;

	@FindBy(xpath = "//div[contains(@class,'tw-border')][.//div[contains(@class,'tw-bg')]]//button")
	private WebElement book_NowButton;

	@FindBy(xpath = "//button[normalize-space()='About']")
	private WebElement aboutSession;

	@FindBy(xpath = "//button[normalize-space()='Technical Skills']")
	private WebElement technical_Skills_Session;

	@FindBy(xpath = "//button[normalize-space()='Experience']")
	private WebElement experience_Session;

	@FindBy(xpath = "//button[normalize-space()='Education']")
	private WebElement education_Session;

	@FindBy(xpath = "//button[normalize-space()='Testimonials']")
	private WebElement testimonials_Session;

	@FindBy(xpath = "//button[normalize-space()='Accept guidelines']")
	private WebElement accept_Guidelines;

	@FindBy(xpath = "//button[normalize-space()='Cancel']")
	private WebElement cancel_Button;

	@FindBy(xpath = "//span[normalize-space()='Recommended']")
	private WebElement recommended;

	@FindBy(xpath = "//span[normalize-space()='Pull details from resume']")
	private WebElement pullDetailsfromResume;

	@FindBy(xpath = "//span[normalize-space()='Upload resume']")
	private WebElement uploadResume;

	@FindBy(xpath = "//span[normalize-space()='click to browse']")
	private WebElement clicktoBrowse;

	@FindBy(xpath = "//span[@class='tw-font-medium tw-ml-2']")
	private WebElement entermy_Details_Manually;

	@FindBy(xpath = "//button[normalize-space()='Continue']")
	private WebElement continueButton;

	@FindBy(xpath = "//label[normalize-space()='Upload image']")
	private WebElement uploadImage;

	@FindBy(xpath = "//input[@id=':ro:']")
	private WebElement firstName_Field;

	@FindBy(xpath = "//input[@id=':rp:']")
	private WebElement lastName_Field;

	@FindBy(xpath = "//input[@id=':rq:']")
	private WebElement emailId_Field;

	@FindBy(xpath = "//input[@id=':rs:']")
	private WebElement phoneNumber_Field;

	@FindBy(xpath = "//p[contains(text(), 'Languages')]/following-sibling::div//div")
	private List<WebElement> select_Languages;

	@FindBy(xpath = "//textarea[@id=':ru:']")
	private WebElement about_Yourself_Field;

	@FindBy(xpath = "//p[contains(text(), 'Select your interests ')]/following-sibling::div//div")
	private List<WebElement> selectYour_Interests;

	@FindBy(xpath = "//input[@id=':rv:']")
	private WebElement select_Skills;

	@FindBy(xpath = "//input[@id=':r10:']")
	private WebElement enter_LinkedIn_link;

	@FindBy(xpath = "//input[@id=':r11:']")
	private WebElement enter_Facebook_link;

	@FindBy(xpath = "//input[@id=':r12:']")
	private WebElement enter_Insta_link;

	@FindBy(xpath = "//input[@id=':r13:']")
	private WebElement enter_Be_link;

	@FindBy(xpath = "//button[normalize-space()='Next']")
	private WebElement next_Button;

	@FindBy(xpath = "//button[normalize-space()='Add education']")
	private WebElement add_Education;

	@FindBy(xpath = "//input[@id=':r1v:']")
	private WebElement enter_InstitutionName;

	@FindBy(xpath = "//input[@id=':r20:']")
	private WebElement enter_DegreeName;

	@FindBy(xpath = "//input[@id=':r21:']")
	private WebElement enter_Major_FieldofStudy;

	@FindBy(xpath = "//input[@placeholder='www.institute.com']")
	private WebElement enter_Institute_Website;

	@FindBy(xpath = "//button[normalize-space()='Add new session']")
	private WebElement addNewSession;

	@FindBy(xpath = "//input[@id=':r9:']")
	private WebElement newSessionType;

	@FindBy(xpath = "//input[@id=':ra:']")
	private WebElement newSessionName;

	@FindBy(xpath = "//div[@id=':rb:']")
	private WebElement newSession_CallDuration;

	@FindBy(xpath = "//div[@id=':rd:']")
	private WebElement newSessionFee;

	@FindBy(xpath = "//input[@id=':rf:']")
	private WebElement newSessionPrice;

	@FindBy(xpath = "//input[@id=':rg:']")
	private WebElement newSession_DiscountPrice;

	@FindBy(xpath = "//button[@aria-label='close']//*[name()='svg']")
	private WebElement newSessionCancelIcon;

	@FindBy(xpath = "//input[@placeholder='Start date']")
	private WebElement select_StartDate;

	@FindBy(xpath = "//div[contains(@class,'react-datepicker__month-text react-datepicker__mont')]")
	private WebElement select_MonthinCalender;

	@FindBy(xpath = "//button[@aria-label='Previous Year']")
	private WebElement previous_YearinCalender;

	@FindBy(xpath = "//button[@aria-label='Next Year']")
	private WebElement next_YearinCalender;

	@FindBy(xpath = "//input[contains(@name,'currently_studying')]")
	private WebElement present_Studying;

	@FindBy(xpath = "//*[name()='path' and contains(@d,'m9 9 6 6')]")
	private WebElement cancel_IconButton;

	@FindBy(xpath = "//button[normalize-space()='Save']")
	private WebElement save_Button;

	@FindBy(xpath = "//button[normalize-space()='Delete']")
	private WebElement delete_Button;

	@FindBy(xpath = "//*[name()='path' and contains(@d,'M4 20h4l10')]")
	private WebElement edit_Education;

	@FindBy(xpath = "//button[normalize-space()='Back']")
	private WebElement back_Button;

	@FindBy(xpath = "//button[normalize-space()='Add work experience']")
	private WebElement addWork_Experience;

	@FindBy(xpath = "//input[@id=':r2n:']")
	private WebElement job_Title;

	@FindBy(xpath = "//input[@name='company']")
	private WebElement company_Name;

	@FindBy(xpath = "//input[@name='company_website']")
	private WebElement company_Website;

	@FindBy(xpath = "//div[@id=':r2o:']")
	private WebElement employment_Type;

	@FindBy(xpath = "//li[contains(@class,'MuiButtonBase-root MuiMenuItem-root MuiMenuItem')]")
	private WebElement select_EmploymentType;

	@FindBy(xpath = "//input[@id=':r2q:']")
	private WebElement enter_WorkLocation;

	@FindBy(xpath = "//button[normalize-space()='Finish']")
	private WebElement finish_Mentor;

	@FindBy(xpath = "//button[@aria-label='close']//*[name()='svg']")
	private WebElement bookSession_CancelIcon;

	// @FindBy(xpath = "//button[contains(@class,'jsx-aa2ae94a764bfebe
	// tw-border')]")
	@FindBy(xpath = "//*[name()='path' and contains(@d,'M9 6l6 6l-')]")
	private WebElement previous_NextSession_Slots;

	@FindBy(xpath = "//div[contains(@class,'tw-min-w-[90px]  tw-border tw-rounded tw-p-2 tw-flex tw-flex-col')]")
	private WebElement select_BookingSlotDates;

	@FindBy(xpath = "//div[contains(@class,'jsx-aa2ae94a764bfebe tw-w-[100p')]")
	private WebElement select_BookingSlotTimings;

	@FindBy(xpath = "//button[normalize-space()='Edit Slot']")
	private WebElement edit_bookingSlot;

	@FindBy(xpath = "//textarea[contains(@class,'jsx-aa2ae94a764bfebe tw-h-')]")
	private WebElement addyour_questionto_this_booking;

	@FindBy(xpath = "//button[normalize-space()='Continue booking']")
	private WebElement continue_Booking;

	@FindBy(xpath = "//button[contains(@class,'tw-bg-[#095E15] tw-rounded-')]")
	private WebElement payNowBtn;

	@FindBy(xpath = "//span[normalize-space()='Wallet']")
	private WebElement paymentOptionWallet;

	@FindBy(xpath = "//span[normalize-space()='JioMoney']")
	private WebElement jioMoneyOption;

	@FindBy(xpath = "//form[@onsubmit='return false']")
	private WebElement paymentForm;

	@FindBy(xpath = "//button[normalize-space()='Success']")
	private WebElement paymentSuccessBtn;

	@FindBy(xpath = "//button[normalize-space()='Go back to home']")
	private WebElement goBack_ToHome;

	@FindBy(xpath = "//button[normalize-space()='Manage Bookings']")
	private WebElement manage_Bookings;

	@FindBy(xpath = "//span[normalize-space()='Upcoming']")
	private WebElement upcoming_Bookings;

	@FindBy(xpath = "//span[normalize-space()='Pending']")
	private WebElement pending_Bookings;

	@FindBy(xpath = "//span[normalize-space()='History']")
	private WebElement history_Bookings;

	@FindBy(xpath = "//button[normalize-space()='Send Message']")
	private WebElement send_Message;

	@FindBy(xpath = "//button[normalize-space()='Reschedule']")
	private WebElement reschedule_Session;

	@FindBy(xpath = "//button[normalize-space()='Cancel Booking']")
	private WebElement cancel_Booking;

	@FindBy(xpath = "//textarea[contains(@placeholder,'Let mentor know about the reason for reschedule')]")
	private WebElement reasonfor_CancelSession;

	@FindBy(xpath = "//button[normalize-space()='No,Keep the meeting']")
	private WebElement no_KeeptheMeeting;

	@FindBy(xpath = "//button[normalize-space()='Switch to mentor dashboard']")
	private WebElement switchto_MentorDashboard;

	@FindBy(xpath = "//button[normalize-space()='Switch to mentee view']")
	private WebElement switchto_MenteeView;

	@FindBy(xpath = "//button[normalize-space()='Dashboard']")
	private WebElement dashboardTab;

	@FindBy(xpath = "//button[normalize-space()='Bookings']")
	private WebElement bookingsTab;

	@FindBy(xpath = "//button[normalize-space()='Availability']")
	private WebElement availabilityTab;

	@FindBy(xpath = "//button[normalize-space()='Sessions']")
	private WebElement sessionsTab;

	@FindBy(xpath = "//button[normalize-space()='Payments']")
	private WebElement paymentsTab;

	@FindBy(xpath = "//button[normalize-space()='Reviews']")
	private WebElement reviewsTab;

	@FindBy(xpath = "//button[normalize-space()='Your profile']")
	private WebElement your_ProfileTab;

	@FindBy(xpath = "//span[normalize-space()='Today']")
	private WebElement today_Sessions;

	@FindBy(xpath = "//span[normalize-space()='Tomorrow']")
	private WebElement tomrrow_Sessions;

	@FindBy(xpath = "//span[normalize-space()='This week']")
	private WebElement thisWeek_Sessions;

	@FindBy(xpath = "//span[normalize-space()='This month']")
	private WebElement thisMonth_Sessions;

	public WebElement getBtnsignup() {
		return btnsignup;
	}

	public WebElement getBtnuser() {
		return btnuser;
	}

	public WebElement getBtnlogin() {
		return btnlogin;
	}

	public WebElement getTxtusername() {
		return txtusername;
	}

	public WebElement getTxtpassword() {
		return txtpassword;
	}

	public WebElement getBtnuserlogin() {
		return btnuserlogin;
	}

	public WebElement getAddNewSession() {
		return addNewSession;
	}

	public WebElement getNewSessionType() {
		return newSessionType;
	}

	public WebElement getNewSessionName() {
		return newSessionName;
	}

	public WebElement getNewSession_CallDuration() {
		return newSession_CallDuration;
	}

	public WebElement getNewSessionFee() {
		return newSessionFee;
	}

	public WebElement getNewSessionPrice() {
		return newSessionPrice;
	}

	public WebElement getNewSession_DiscountPrice() {
		return newSession_DiscountPrice;
	}

	public WebElement getNewSessionCancelIcon() {
		return newSessionCancelIcon;
	}

	public WebElement getLearnTab() {
		return learnTab;
	}

	public WebElement getSelectMentorship() {
		return selectMentorship;
	}

	public WebElement getExploreAllMentors() {
		return exploreAllMentors;
	}

	public WebElement getFreeGuidanceButton() {
		return freeGuidanceButton;
	}

	public WebElement getPaidGuidanceButton() {
		return paidGuidanceButton;
	}

	public WebElement getMentorsTab() {
		return MentorsTab;
	}

	public WebElement getMentor_MyWhishlistTab() {
		return Mentor_MyWhishlistTab;
	}

	public WebElement getMentor_BookingTab() {
		return Mentor_BookingTab;
	}

	public WebElement getSearchMentors() {
		return searchMentors;
	}

	public WebElement getIndustry_Filter() {
		return industry_Filter;
	}

	public WebElement getLanguage_Filter() {
		return language_Filter;
	}

	public WebElement getClear_FIlter() {
		return clear_FIlter;
	}

	public WebElement getBeAMentorButton() {
		return beAMentorButton;
	}

	public List<WebElement> getSessionlists() {
		return sessionlists;
	}

	public WebElement getFreeSeesionBook() {
		return freeSeesionBook;
	}

	public WebElement getDiscountSeesionBook() {
		return discountSessionBook;
	}

	public WebElement getSaveIcon() {
		return saveIcon;
	}

	public WebElement getBook_NowButton() {
		return book_NowButton;
	}

	public WebElement getAboutSession() {
		return aboutSession;
	}

	public WebElement getTechnical_Skills_Session() {
		return technical_Skills_Session;
	}

	public WebElement getExperience_Session() {
		return experience_Session;
	}

	public WebElement getEducation_Session() {
		return education_Session;
	}

	public WebElement getTestimonials_Session() {
		return testimonials_Session;
	}

	public WebElement getAccept_Guidelines() {
		return accept_Guidelines;
	}

	public WebElement getCancel_Button() {
		return cancel_Button;
	}

	public WebElement getRecommended() {
		return recommended;
	}

	public WebElement getPullDetailsfromResume() {
		return pullDetailsfromResume;
	}

	public WebElement getUploadResume() {
		return uploadResume;
	}

	public WebElement getClicktoBrowse() {
		return clicktoBrowse;
	}

	public WebElement getEntermy_Details_Manually() {
		return entermy_Details_Manually;
	}

	public WebElement getContinueButton() {
		return continueButton;
	}

	public WebElement getUploadImage() {
		return uploadImage;
	}

	public WebElement getFirstName_Field() {
		return firstName_Field;
	}

	public WebElement getLastName_Field() {
		return lastName_Field;
	}

	public WebElement getEmailId_Field() {
		return emailId_Field;
	}

	public WebElement getPhoneNumber_Field() {
		return phoneNumber_Field;
	}

	public List<WebElement> getSelect_Languages() {
		return select_Languages;
	}

	public WebElement getAbout_Yourself_Field() {
		return about_Yourself_Field;
	}

	public List<WebElement> getSelectYour_Interests() {
		return selectYour_Interests;
	}

	public WebElement getSelect_Skills() {
		return select_Skills;
	}

	public WebElement getEnter_LinkedIn_link() {
		return enter_LinkedIn_link;
	}

	public WebElement getEnter_Facebook_link() {
		return enter_Facebook_link;
	}

	public WebElement getEnter_Insta_link() {
		return enter_Insta_link;
	}

	public WebElement getEnter_Be_link() {
		return enter_Be_link;
	}

	public WebElement getNext_Button() {
		return next_Button;
	}

	public WebElement getAdd_Education() {
		return add_Education;
	}

	public WebElement getEnter_InstitutionName() {
		return enter_InstitutionName;
	}

	public WebElement getEnter_DegreeName() {
		return enter_DegreeName;
	}

	public WebElement getEnter_Major_FieldofStudy() {
		return enter_Major_FieldofStudy;
	}

	public WebElement getEnter_Institute_Website() {
		return enter_Institute_Website;
	}

	public WebElement getSelect_StartDate() {
		return select_StartDate;
	}

	public WebElement getSelect_MonthinCalender() {
		return select_MonthinCalender;
	}

	public WebElement getPrevious_YearinCalender() {
		return previous_YearinCalender;
	}

	public WebElement getNext_YearinCalender() {
		return next_YearinCalender;
	}

	public WebElement getPresent_Studying() {
		return present_Studying;
	}

	public WebElement getCancel_IconButton() {
		return cancel_IconButton;
	}

	public WebElement getSave_Button() {
		return save_Button;
	}

	public WebElement getDelete_Button() {
		return delete_Button;
	}

	public WebElement getEdit_Education() {
		return edit_Education;
	}

	public WebElement getBack_Button() {
		return back_Button;
	}

	public WebElement getAddWork_Experience() {
		return addWork_Experience;
	}

	public WebElement getJob_Title() {
		return job_Title;
	}

	public WebElement getCompany_Name() {
		return company_Name;
	}

	public WebElement getCompany_Website() {
		return company_Website;
	}

	public WebElement getEmployment_Type() {
		return employment_Type;
	}

	public WebElement getSelect_EmploymentType() {
		return select_EmploymentType;
	}

	public WebElement getEnter_WorkLocation() {
		return enter_WorkLocation;
	}

	public WebElement getFinish_Mentor() {
		return finish_Mentor;
	}

	public WebElement getBookSession_CancelIcon() {
		return bookSession_CancelIcon;
	}

	public WebElement getPrevious_NextSession_Slots() {
		return previous_NextSession_Slots;
	}

	public WebElement getSelect_BookingSlotDates() {
		return select_BookingSlotDates;
	}

	public WebElement getSelect_BookingSlotTimings() {
		return select_BookingSlotTimings;
	}

	public WebElement getEdit_bookingSlot() {
		return edit_bookingSlot;
	}

	public WebElement getAddyour_questionto_this_booking() {
		return addyour_questionto_this_booking;
	}

	public WebElement getContinue_Booking() {
		return continue_Booking;
	}

	public WebElement getPayNowBtn() {
		return payNowBtn;
	}

	public WebElement getPaymentOptionWallet() {
		return paymentOptionWallet;
	}

	public WebElement getJioMoneyOption() {
		return jioMoneyOption;
	}

	public WebElement getPaymentForm() {
		return paymentForm;
	}

	public WebElement getPaymentSuccessBtn() {
		return paymentSuccessBtn;
	}

	public WebElement getGoBack_ToHome() {
		return goBack_ToHome;
	}

	public WebElement getManage_Bookings() {
		return manage_Bookings;
	}

	public WebElement getUpcoming_Bookings() {
		return upcoming_Bookings;
	}

	public WebElement getPending_Bookings() {
		return pending_Bookings;
	}

	public WebElement getHistory_Bookings() {
		return history_Bookings;
	}

	public WebElement getSend_Message() {
		return send_Message;
	}

	public WebElement getReschedule_Session() {
		return reschedule_Session;
	}

	public WebElement getCancel_Booking() {
		return cancel_Booking;
	}

	public WebElement getReasonfor_CancelSession() {
		return reasonfor_CancelSession;
	}

	public WebElement getNo_KeeptheMeeting() {
		return no_KeeptheMeeting;
	}

	public WebElement getSwitchto_MentorDashboard() {
		return switchto_MentorDashboard;
	}

	public WebElement getSwitchto_MenteeView() {
		return switchto_MenteeView;
	}

	public WebElement getDashboardTab() {
		return dashboardTab;
	}

	public WebElement getBookingsTab() {
		return bookingsTab;
	}

	public WebElement getAvailabilityTab() {
		return availabilityTab;
	}

	public WebElement getSessionsTab() {
		return sessionsTab;
	}

	public WebElement getPaymentsTab() {
		return paymentsTab;
	}

	public WebElement getReviewsTab() {
		return reviewsTab;
	}

	public WebElement getYour_ProfileTab() {
		return your_ProfileTab;
	}

	public WebElement getToday_Sessions() {
		return today_Sessions;
	}

	public WebElement getTomrrow_Sessions() {
		return tomrrow_Sessions;
	}

	public WebElement getThisWeek_Sessions() {
		return thisWeek_Sessions;
	}

	public WebElement getThisMonth_Sessions() {
		return thisMonth_Sessions;
	}

}
