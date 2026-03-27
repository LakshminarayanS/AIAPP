package com.PageObjectModel.com;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Job_Portal_Page {

	private WebDriver driver;

	public Job_Portal_Page(WebDriver jp) {

		this.driver = jp;
		PageFactory.initElements(jp, this);

	}

	// All Jobs WebElements
	
	@FindBy(xpath = "//div[contains (text(),'Lenin   Bharathi')]")
	private WebElement verifyusername;

	public WebElement getVerifyusername() {
		return verifyusername;
	}

	@FindBy(xpath = "//span[normalize-space()='Career']")
	private WebElement CareerTab;

	@FindBy(xpath = "//div[normalize-space()='Job Portal']")
	private WebElement JobPortalOption;

	@FindBy(xpath = "//button[normalize-space()='All Jobs']")
	private WebElement AllJobsTab;

	@FindBy(xpath = "//button[normalize-space()='All Jobs']")
	private WebElement verifyAllJobsText;

	@FindBy(xpath = "//input[@placeholder='Search by Skills, role']")
	private WebElement SearchbySkills;

	@FindBy(xpath = "//button[@role='combobox']")
	private WebElement Experiencefilter;

	@FindBy(xpath = "//div//following-sibling::span[text()='1-2']")
	private WebElement exp1to2;

	@FindBy(xpath = "//span[@class='tw-text-nowrap']")
	private WebElement JobTypeFilter;

	@FindBy(xpath = "//span[normalize-space()='Freelancer']")
	private WebElement SelectFreelancer;

	@FindBy(xpath = "//span[normalize-space()='Trainee']")
	private WebElement SelectTrainee;

	@FindBy(xpath = "//span[contains(@class,'tw-text-sm')][normalize-space()='Full-time']")
	private WebElement SelectFullTime;

	@FindBy(xpath = "//span[normalize-space()='Part-time']")
	private WebElement SelectPartTime;

	@FindBy(xpath = "//span[normalize-space()='Internship']")
	private WebElement SelectIntership;

	@FindBy(xpath = "//button[normalize-space()='Clear']") // //button[normalize-space()='Clear']
	private WebElement Clear;

	@FindBy(xpath = "//button[normalize-space()='Show Result']") // //button[normalize-space()='Show Result']
	private WebElement ShowResult;

	@FindBy(xpath = "//span[normalize-space()='Company']")
	private WebElement CompanyOption;

	@FindBy(xpath = "//div[contains(@class,'tw-space-y-2')]//div[contains(@class,'tw-flex tw-justify-between tw-w-full tw-items-center tw-gap-2')]")
	private WebElement LocationOption;

	@FindBy(xpath = "//input[contains(@placeholder,'Search locations...')]")
	private WebElement EnterLocation;

	// Dynamic Location path

	public WebElement getDynamicLocationOption(String locationText) {
		String xpath = String.format("//div[contains(@class,'tw-cursor-pointer') and normalize-space()='%s']",
				locationText);
		return driver.findElement(By.xpath(xpath));
	}

	@FindBy(xpath = "//button[normalize-space()='Clear Selection']")
	private WebElement ClearLocation;

	@FindBy(xpath = "//button[normalize-space()='All Filters']")
	private WebElement clkAllFilters;

	public WebElement getDatePostedOption(String postedoption) {
		String xpath = "//p[contains(text(), 'Date Posted')]/following-sibling::div//label[contains(text(),'"
				+ postedoption + "')]";
		return driver.findElement(By.xpath(xpath));
	}

	public WebElement getExperienceLevel(String experience) {
		String xpath = "//p[contains(text(), 'Experience Level')]/following-sibling::div//label[contains(text(),'"
				+ experience + "')]";
		return driver.findElement(By.xpath(xpath));
	}

	public WebElement getSelectJobType(String jobtype) {
		String xpath = "//p[contains(text(), 'Job Type')]/following-sibling::div//label[contains(text(),'" + jobtype
				+ "')]";
		return driver.findElement(By.xpath(xpath));
	}

	public WebElement getFilterCompany(String company) {
		String xpath = "//p[contains(text(), 'Company')]/following-sibling::div//label[.//span[contains(text(),'"
				+ company + "')]]";
		return driver.findElement(By.xpath(xpath));
	}

	@FindBy(xpath = "//input[contains(@placeholder,'Search by location')]")
	private WebElement EnterLocationFilter;

	public WebElement getFilterLocation(String FilterLocation) {
		String xpath = "//p[contains(text(), 'Location')]/following-sibling::div//label[contains(text(),'"
				+ FilterLocation + "')]";
		return driver.findElement(By.xpath(xpath));
	}

	@FindBy(xpath = "//input[contains(@placeholder,'Search by industry type')]")
	private WebElement EnterIndustryTypeFilter;

	public WebElement getFilterIndustrytype(String IndustryType) {
		String xpath = "//p[contains(text(), 'Industry Type')]/following-sibling::div//label[contains(text(),'"
				+ IndustryType + "')]";
		return driver.findElement(By.xpath(xpath));
	}

//	@FindBy(xpath = "//p[contains(text(), 'Experience Level')]/following-sibling::div//label")
//	private WebElement SelectExperienceLevel;

//	@FindBy(xpath = "//p[contains(text(), 'Job Type')]/following-sibling::div//label")
//	private WebElement SelectJobType;

//	@FindBy(xpath = "//p[contains(text(), 'Company')]/following-sibling::div//label")
//	private WebElement SelectCompany;

//	@FindBy(xpath = "//p[contains(text(), 'Location')]/following-sibling::div//label")
//	private WebElement SelectLocation;

//	@FindBy(xpath = "//p[contains(text(), 'Industry Type')]/following-sibling::div//label")
//	private WebElement SelectIndustryType;

	@FindBy(xpath = "//div[@class='modal-header']//*[name()='svg']")
	private WebElement FilterCancelButton;

	@FindBy(xpath = "//p[normalize-space()='Job Type']")
	private WebElement FiltermoveJobtype;

	@FindBy(xpath = "//p[normalize-space()='Company']")
	private WebElement FiltermoveCompany;

	@FindBy(xpath = "//p[normalize-space()='Location']")
	private WebElement FiltermoveLocation;

	@FindBy(xpath = "//p[normalize-space()='Industry Type']")
	private WebElement FiltermoveIndustrytype;

	// Job Details WebElements

	@FindBy(xpath = "button[class='tw-text-[green] tw-text-sm tw-font-medium focus:tw-outline-none']")
	private WebElement RequiredMoreSkillsField;

	// Dynamic xpath for job lists

	@FindBy(xpath = "//button[.//*[contains(@class, 'lucide-chevrons-right')]]")
	private WebElement nextPageButton;

	@FindBy(xpath = "//div[contains(@class, 'tw-cursor-pointer') and contains(@class, 'tw-border')]")
	private List<WebElement> joblists;

	public void applyToEasyApplyJob() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		int maxPagesToCheck = 33;
		int pagesChecked = 0;
		boolean easyApplyFound = false;

		while (!easyApplyFound && pagesChecked < maxPagesToCheck) {
			System.out.println("📄 Checking page " + (pagesChecked + 1));

			wait.until(ExpectedConditions.visibilityOfAllElements(joblists));

			for (int i = 0; i < joblists.size() && !easyApplyFound; i++) {
				WebElement job = joblists.get(i);
				try {
					js.executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});", job);
					wait.until(ExpectedConditions.elementToBeClickable(job)).click();

					wait.until(ExpectedConditions
							.presenceOfElementLocated(By.xpath("//div[normalize-space()='About job']")));

					List<WebElement> easyApplyButtons = driver
							.findElements(By.xpath("//button[normalize-space()='Easy Apply']"));

					if (!easyApplyButtons.isEmpty()) {
						WebElement easyBtn = easyApplyButtons.get(0);
						js.executeScript("arguments[0].scrollIntoView({block: 'center'});", easyBtn);
						System.out.println("✅ Easy Apply found on job #" + (i + 1));
						easyApplyFound = true;
						break;
					} else {
						System.out.println("❌ Easy Apply not found for job #" + (i + 1));
					}

				} catch (Exception e) {
					System.out.println("⚠️ Error processing job #" + (i + 1) + ": " + e.getMessage());
				} /*
					 * finally { if (!easyApplyFound) { driver.navigate().back();
					 * 
					 * joblists =
					 * wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(
					 * "//div[contains(@class, 'tw-cursor-pointer') and contains(@class, 'tw-border')]"
					 * ))); } }
					 */
			}

			if (!easyApplyFound) {
				try {
					WebElement nextPageBtn = wait.until(ExpectedConditions.elementToBeClickable(
							By.xpath("//button[.//*[contains(@class, 'lucide-chevrons-right')]]")));
					js.executeScript("arguments[0].scrollIntoView({block: 'center'});", nextPageBtn);
					nextPageBtn.click();
					pagesChecked++;
					System.out.println("➡️ Moving to next page...");
					Thread.sleep(2000);

					joblists = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By
							.xpath("//div[contains(@class, 'tw-cursor-pointer') and contains(@class, 'tw-border')]")));

				} catch (Exception e) {
					System.out.println("❌ Pagination failed or no more pages: " + e.getMessage());
					break;
				}
			}
		}

		if (!easyApplyFound) {
			System.out.println("🔚 Reached max pages or end of job list without finding Easy Apply.");
		}
		System.out.println("Successfully click Easy Apply button");
	}

	@FindBy(xpath = "//button[normalize-space()='Easy Apply']")
	private WebElement EasyApplybutton;

	@FindBy(xpath = "//span[normalize-space()='Upload resume']")
	private WebElement UploadResumelink;

	@FindBy(xpath = "//button[normalize-space()='Upload resume']")
	private WebElement UploadResumeAgain;

	@FindBy(xpath = "//button[normalize-space()='Apply Job']")
	private WebElement ApplyJobbutton;

	@FindBy(xpath = "//div[normalize-space()='You have successfully applied to']")
	private WebElement verifyAppliedsuccessfully;

	@FindBy(xpath = "//button[contains(@aria-label,'close')]//*[name()='svg']")
	private WebElement closesuccessfullappliedpop;

	@FindBy(xpath = "//div[contains(@class,'tw-w-10 tw-h-10 tw-rounded-full tw-border tw-flex tw-items-center tw-justify-center')]//div[contains(@class,'bookmark font-20')]//*[name()='svg']")
	private WebElement SaveJobIcon;

	@FindBy(xpath = "/html[1]/body[1]/div[2]/section[1]/section[1]/section[1]/section[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[2]/div[1]/div[3]/div[1]/div[1]/div[1]/div[2]/div[2]/div[1]/button[1]/button[1]")
	private WebElement ShareJobLinkIcon;

	@FindBy(xpath = "//button[normalize-space()='Unlock My Score']")
	private WebElement CheckUnlockMyScore;

	@FindBy(xpath = "//span[@class='tw-text-[#095E15]']")
	private WebElement uploadResumetoUnlockAIScore;

	@FindBy(xpath = "//span[@class='tw-text-[24px] tw-font-bold']")
	private WebElement AIMatchScoreText;

	@FindBy(xpath = "/html[1]/body[1]/div[4]/div[3]/div[1]/div[1]/div[1]/button[1]")
	private WebElement AIScoreApplyJob;

	@FindBy(xpath = "/html[1]/body[1]/div[4]/div[3]/div[1]/div[1]/button[1]/*[name()='svg'][1]/*[name()='path'][1]")
	private WebElement AIScoreCancelBtn;

	@FindBy(xpath = "//button[@aria-label='close']//*[name()='svg']")
	private WebElement AfterAICancelBtnnextcancel;

	@FindBy(xpath = "//button[normalize-space()='Reset']")
	private WebElement ResetAllSelection;

	@FindBy(xpath = "/html[1]/body[1]/div[2]/section[1]/section[1]/section[1]/section[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[5]")
	private WebElement movejoblist1st;

	@FindBy(xpath = "/html[1]/body[1]/div[2]/section[1]/section[1]/section[1]/section[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[7]")
	private WebElement movejoblist2nd;

	@FindBy(xpath = "/html[1]/body[1]/div[2]/section[1]/section[1]/section[1]/section[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[10]")
	private WebElement movejoblist3rd;

	@FindBy(xpath = "/html[1]/body[1]/div[2]/section[1]/section[1]/section[1]/section[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]")
	private WebElement movejoblist_top;

	@FindBy(xpath = "//div[@class='tw-w-10 tw-h-10 tw-rounded-full tw-border tw-flex tw-items-center tw-justify-center']//div[@class='bookmark font-20']//*[name()='svg']")
	private WebElement movejobdetail1st;

	@FindBy(xpath = "//div[normalize-space()='About job']")
	private WebElement movejobdetail2nd;

	@FindBy(xpath = "//div[normalize-space()='About Company']")
	private WebElement movejobdetail3rd;

	@FindBy(xpath = "//div[@class='tw-w-10 tw-h-10 tw-rounded-full tw-border tw-flex tw-items-center tw-justify-center']//div[@class='bookmark font-20']//*[name()='svg']")
	private WebElement movejobdetail_top;

	// Saved Jobs

	@FindBy(xpath = "//div[contains(@class,'save-icon-animation')]//label[contains(@class, 'ui-bookmark')]")
	// @FindBy(xpath="//div[@class='tw-w-10 tw-h-10 tw-rounded-full tw-border
	// tw-flex tw-items-center tw-justify-center']")
	// @FindBy(xpath="(//*[name()='svg'][contains(@class,'tabler-icon
	// tabler-icon-bookmark-filled tw-text-[#309D3F] md:tw-mt-[8px]
	// tw-size-5')])[1]")
	private WebElement SelectSaveIconsymbl;

	@FindBy(xpath = "//button[normalize-space()='Saved Jobs']")
	private WebElement SelectSavedJobs;

	// Applied Jobs

	@FindBy(xpath = "//button[normalize-space()='Applied Jobs']")
	private WebElement SelectAppliedJobs;

	public WebElement getCareerTab() {
		return CareerTab;
	}

	public WebElement getJobPortalOption() {
		return JobPortalOption;
	}

	public WebElement getAllJobsTab() {
		return AllJobsTab;
	}

	public WebElement getVerifyAllJobsText() {
		return verifyAllJobsText;
	}

	public WebElement getSearchbySkills() {
		return SearchbySkills;
	}

	public WebElement getExperiencefilter() {
		return Experiencefilter;
	}

	public WebElement getExp1to2() {
		return exp1to2;
	}

	public WebElement getJobTypeFilter() {
		return JobTypeFilter;
	}

	public WebElement getSelectFreelancer() {
		return SelectFreelancer;
	}

	public WebElement getSelectTrainee() {
		return SelectTrainee;
	}

	public WebElement getSelectFullTime() {
		return SelectFullTime;
	}

	public WebElement getSelectPartTime() {
		return SelectPartTime;
	}

	public WebElement getSelectIntership() {
		return SelectIntership;
	}

	public WebElement getClear() {
		return Clear;
	}

	public WebElement getShowResult() {
		return ShowResult;
	}

	public WebElement getCompanyOption() {
		return CompanyOption;
	}

	public WebElement getSelectCompany(String companyName) {
		String xpath = String.format("//label[.//span[text()='%s']]//button", companyName);
		return driver.findElement(By.xpath(xpath));
	}

	public WebElement getLocationOption() {
		return LocationOption;
	}

	public WebElement getEnterLocationFilter() {
		return EnterLocationFilter;
	}

	public WebElement getEnterLocation() {
		return EnterLocation;
	}

	public WebElement getEnterIndustryTypeFilter() {
		return EnterIndustryTypeFilter;
	}

	public WebElement getClearLocation() {
		return ClearLocation;
	}

	public WebElement getClkAllFilters() {
		return clkAllFilters;
	}

	public WebElement getFiltermoveJobtype() {
		return FiltermoveJobtype;
	}

	public WebElement getFiltermoveCompany() {
		return FiltermoveCompany;
	}

	public WebElement getFiltermoveLocation() {
		return FiltermoveLocation;
	}

	public WebElement getFiltermoveIndustrytype() {
		return FiltermoveIndustrytype;
	}

	public WebElement getMovejoblist1st() {
		return movejoblist1st;
	}

	public WebElement getMovejoblist2nd() {
		return movejoblist2nd;
	}

	public WebElement getMovejoblist3rd() {
		return movejoblist3rd;
	}

	public WebElement getMovejoblist_top() {
		return movejoblist_top;
	}

	public WebElement getMovejobdetail1st() {
		return movejobdetail1st;
	}

	public WebElement getMovejobdetail2nd() {
		return movejobdetail2nd;
	}

	public WebElement getMovejobdetail3rd() {
		return movejobdetail3rd;
	}

	public WebElement getMovejobdetail_top() {
		return movejobdetail_top;
	}

	public WebElement getResetAllSelection() {
		return ResetAllSelection;
	}

	public WebElement getFilterCancelButton() {
		return FilterCancelButton;
	}

	public WebElement getRequiredMoreSkillsField() {
		return RequiredMoreSkillsField;
	}

	public List<WebElement> getJoblists() {
		return joblists;
	}

	public WebElement getNextPageButton() {
		return nextPageButton;
	}

	public WebElement getEasyApplybutton() {
		return EasyApplybutton;
	}

	public WebElement getUploadResumelink() {
		return UploadResumelink;
	}

	public WebElement getUploadResumeAgain() {
		return UploadResumeAgain;
	}

	public WebElement getApplyJobbutton() {
		return ApplyJobbutton;
	}

	public WebElement getVerifyAppliedsuccessfully() {
		return verifyAppliedsuccessfully;
	}

	public WebElement getClosesuccessfullappliedpop() {
		return closesuccessfullappliedpop;
	}

	public WebElement getSaveJobIcon() {
		return SaveJobIcon;
	}

	public WebElement getShareJobLinkIcon() {
		return ShareJobLinkIcon;
	}

	public WebElement getCheckUnlockMyScore() {
		return CheckUnlockMyScore;
	}

	public WebElement getUploadResumetoUnlockAIScore() {
		return uploadResumetoUnlockAIScore;
	}

	public WebElement getAIMatchScoreText() {
		return AIMatchScoreText;
	}

	public WebElement getAIScoreApplyJob() {
		return AIScoreApplyJob;
	}

	public WebElement getAIScoreCancelBtn() {
		return AIScoreCancelBtn;
	}

	public WebElement getAfterAICancelBtnnextcancel() {
		return AfterAICancelBtnnextcancel;
	}

	public WebElement getSelectSaveIconsymbl() {
		return SelectSaveIconsymbl;
	}

	public WebElement getSelectSavedJobs() {
		return SelectSavedJobs;
	}

	public WebElement getSelectAppliedJobs() {
		return SelectAppliedJobs;
	}

	// Total jobs posted
	// div[contains(@class, 'tw-cursor-pointer')]//div[contains(@class, 'tw-text')
	// and contains(@class, 'tw-font-bold')]

	/*
	 * List<String> allJobTitles = new ArrayList<>();
	 * 
	 * while (true) { // Step 1: Collect job titles on the current page
	 * List<WebElement> jobs = driver.findElements(By.
	 * xpath("//div[contains(@class, 'tw-cursor-pointer')]//div[contains(@class, 'tw-font-bold')]"
	 * ));
	 * 
	 * for (WebElement job : jobs) { allJobTitles.add(job.getText().trim()); }
	 * 
	 * // Step 2: Check if "Next" button is enabled try { WebElement nextBtn =
	 * driver.findElement(By.xpath("//button[contains(@aria-label,'Next')]")); //
	 * Adjust if it's not a button if (nextBtn.getAttribute("disabled") != null) {
	 * break; // Last page } else { nextBtn.click(); Thread.sleep(2000); // Small
	 * wait for page load } } catch (NoSuchElementException e) { break; // No next
	 * button found — probably last page } }
	 */

}
