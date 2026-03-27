package com.Impacteers.TestFiles;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.Baseclass.com.BaseClass;
import com.PageObjectManager.com.PageObjectManager;

public class MentorsPageTest extends BaseClass {

	private static PageObjectManager pom;
	public static String parentWindow;

	public static void setPageObjectManager(PageObjectManager pm) {
		if (pm == null) {
			throw new IllegalArgumentException("PageObjectManager cannot be null");
		}
		pom = pm;
	}

	public static PageObjectManager getPageObjectManager() {
		return pom;
	}

	public static void login() {

		try {
			getDriver("chrome");
			navigateGetUrl("https://frontend-test.impacteers-club.com/");
			pom = new PageObjectManager(driver);
			waitForElementToBeClickable(pom.getmentors().getBtnsignup());
			clickElement(pom.getmentors().getBtnsignup());
			waitForElementToBeClickable(pom.getmentors().getBtnuser());
			clickElement(pom.getmentors().getBtnuser());
			waitForElementToBeClickable(pom.getmentors().getBtnlogin());
			clickElement(pom.getmentors().getBtnlogin());
			setText(pom.getmentors().getTxtusername(), "lenin@yopmail.com");
			setText(pom.getmentors().getTxtpassword(), "Gdnr@0118");
			waitForElementToBeClickable(pom.getmentors().getBtnuserlogin());
			clickElement(pom.getmentors().getBtnuserlogin());

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to user login.", e);
		}

	}

	public static void handleNewWindow() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		parentWindow = driver.getWindowHandle();

		By opensession = By.xpath("//div[contains(@class,'tw-rounded') and contains(@class,'tw-cursor-pointer')]");
		By bookNow = By.xpath("//div[contains(@class,'tw-border')][.//div[contains(@class,'tw-bg')]]//button");

		List<WebElement> openNewSession = driver.findElements(opensession);
		System.out.println("Found " + openNewSession.size() + " 'Open Event' buttons.");

		boolean found = false;

		for (int i = 0; i < openNewSession.size(); i++) {
			if (found)
				break;

			openNewSession = driver.findElements(opensession);
			WebElement button = openNewSession.get(i);

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
			wait.until(ExpectedConditions.elementToBeClickable(button)).click();
			System.out.println("🟢 Clicked 'Open Event' button #" + (i + 1));

			wait.until(d -> d.getWindowHandles().size() > 1);

			Set<String> allWindows = driver.getWindowHandles();
			String newWindow = null;

			for (String handle : allWindows) {
				if (!handle.equals(parentWindow)) {
					newWindow = handle;
					break;
				}
			}

			if (newWindow != null) {
				driver.switchTo().window(newWindow);
				System.out.println("➡️ Switched to new window: " + driver.getTitle());

				new WebDriverWait(driver, Duration.ofSeconds(7)).until(
						d -> ((JavascriptExecutor) d).executeScript("return document.readyState").equals("complete"));

				List<WebElement> checkBooking = driver.findElements(bookNow);

				if (!checkBooking.isEmpty()) {
					WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(checkBooking.get(0)));
					btn.click();
					System.out.println("✅ Target element found and clicked in window: " + driver.getTitle());
					found = true;
				} else {
					System.out
							.println("⚠️ Target element not found in this window, closing and returning to parent...");
					driver.close();
					driver.switchTo().window(parentWindow);
					System.out.println("↩️ Returned to parent window.");
				}
			} else {
				System.out.println("❌ No new window detected for button #" + (i + 1));
				driver.switchTo().window(parentWindow);
			}
		}

		if (!found) {
			System.out.println("❌ Target element not found in any opened window.");
		}
	}

	public static void clickAvailableSlots() {

		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

			By dateSlots = By.xpath(
					"//div[contains(@class,'tw-min-w-[90px]  tw-border tw-rounded tw-p-2 tw-flex tw-flex-col')]");
			By availableSlots = By.xpath("//div[contains(@class,'jsx-aa2ae94a764bfebe tw-w-[100p')]");
			By nextWeekSessions = By.xpath("//*[name()='svg'][.//*[name()='path' and contains(@d,'M9 6l6 6l-')]]");

			boolean actionDone = false;
			int maxWeeks = 5; // safety limit to avoid infinite loop
			int weekCount = 0;

			while (!actionDone && weekCount < maxWeeks) {
				List<WebElement> sessionDates = driver.findElements(dateSlots);
				System.out.println("📅 Found " + sessionDates.size() + " date slots in week #" + (weekCount + 1));

				boolean foundInThisWeek = false;

				for (int i = 0; i < sessionDates.size(); i++) {
					WebElement currentDate = sessionDates.get(i);
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", currentDate);
					wait.until(ExpectedConditions.elementToBeClickable(currentDate)).click();
					System.out.println("🟢 Clicked date slot #" + (i + 1));

					Thread.sleep(1000);

					List<WebElement> checkSlots = driver.findElements(availableSlots);

					if (!checkSlots.isEmpty()) {
						WebElement target = wait.until(ExpectedConditions.elementToBeClickable(checkSlots.get(0)));
						target.click();
						System.out.println("✅ Available slot found and clicked after date slot #" + (i + 1));
						actionDone = true;
						foundInThisWeek = true;
						break;
					} else {
						System.out.println("⚠️ No available slots after date slot #" + (i + 1));
					}
				}

				if (!foundInThisWeek && !actionDone) {
					List<WebElement> nextWeek = driver.findElements(nextWeekSessions);
					if (!nextWeek.isEmpty()) {
						WebElement nextWeekBtn = nextWeek.get(0);
						((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nextWeekBtn);

						try {
							wait.until(ExpectedConditions.elementToBeClickable(nextWeekBtn)).click();
							System.out.println("➡️ Clicked 'Next Week' arrow to check next set of sessions.");
							weekCount++;
							Thread.sleep(1500);
						} catch (ElementClickInterceptedException e) {
							((JavascriptExecutor) driver).executeScript("arguments[0].click();", nextWeekBtn);
							System.out.println("🧩 Clicked 'Next Week' element using JavaScript (was intercepted).");
						}
					} else {
						System.out.println("❌ No 'Next Week' button found. Stopping search.");
						break;
					}
				}
			}

			if (!actionDone) {
				System.out.println("❌ No available slots found after checking all weeks.");
			} else {
				System.out.println("🎯 Successfully booked available slot.");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void search_SpecificSession() {

		try {
			String mainWindow = driver.getWindowHandle();

			driver.findElement(
					By.xpath("//div[contains(@class,'tw-rounded') and contains(@class,'tw-cursor-pointer')]")).click();

			Set<String> allWindows = driver.getWindowHandles();

			for (String windowHandle : allWindows) {
				if (!windowHandle.equals(mainWindow)) {
					driver.switchTo().window(windowHandle);
					break;
				}
			}

			System.out.println("New window title: " + driver.getTitle());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/*
	 * public static void paidSession() {
	 * 
	 * try { WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	 * 
	 * By targetedCards = By
	 * .xpath("//div[contains(@class,'tw-min-w-[90px]  tw-border tw-rounded tw-p-2 tw-flex tw-flex-col')]"
	 * + "[not(.//span[normalize-space(text())='Free'])]" +
	 * "[not(.//span[contains(@class,'tw-text-gray-400 tw-line-through')])]" +
	 * "//button");
	 * 
	 * By targetLocator = By .xpath(
	 * "//div[contains(@class,'tw-border')][.//div[contains(@class,'tw-bg')]]//button"
	 * );
	 * 
	 * List<WebElement> targetButtons = driver.findElements(targetedCards);
	 * System.out.println("🎯 Found " + targetButtons.size() +
	 * " targeted card(s) to process.");
	 * 
	 * boolean found = false;
	 * 
	 * for (int i = 0; i < targetButtons.size(); i++) { WebElement btn =
	 * targetButtons.get(i); ((JavascriptExecutor)
	 * driver).executeScript("arguments[0].scrollIntoView(true);", btn);
	 * wait.until(ExpectedConditions.elementToBeClickable(btn)).click();
	 * System.out.println("🟢 Clicked targeted card #" + (i + 1));
	 * 
	 * Thread.sleep(1000);
	 * 
	 * List<WebElement> targetElements = driver.findElements(targetLocator); if
	 * (!targetElements.isEmpty()) { WebElement targetBtn =
	 * wait.until(ExpectedConditions.elementToBeClickable(targetElements.get(0)));
	 * targetBtn.click();
	 * System.out.println("✅ Target button found and clicked after card #" + (i +
	 * 1)); found = true; break; } else {
	 * System.out.println("⚠️ Target button not found after card #" + (i + 1)); } }
	 * 
	 * if (!found) { System.out.
	 * println("❌ Target button not found after processing all targeted cards."); }
	 * } catch (Exception e) { e.printStackTrace(); } }
	 */

	public static void paidSession() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// ✅ Target buttons excluding 'Free' & 'gray-strike' cards
		By validButtons = By.xpath("//div[contains(@class,'tw-border')][.//div[contains(@class,'tw-bg')]]"
				+ "[not(.//span[normalize-space(text())='Free'])]"
				+ "[not(.//span[contains(@class,'tw-text-gray-400 tw-line-through')])]" + "//button");

		List<WebElement> buttons = driver.findElements(validButtons);
		System.out.println("🎯 Found " + buttons.size() + " valid buttons to process.");

		for (int i = 0; i < buttons.size(); i++) {
			WebElement btn = buttons.get(i);

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
			try {
				wait.until(ExpectedConditions.elementToBeClickable(btn)).click();
				System.out.println("🟢 Clicked valid button #" + (i + 1));
				break;
			} catch (ElementClickInterceptedException e) {
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
				System.out.println("🧩 Clicked button #" + (i + 1) + " using JS (intercepted).");
				break;
			} catch (Exception e) {
				System.out.println("⚠️ Could not click button #" + (i + 1) + ": " + e.getMessage());
			}
		}
	}

	public static void freeSessionBooking() {

		try {

			waitForElementToBeClickable(pom.getmentors().getFreeSeesionBook());
			clickElement(pom.getmentors().getFreeSeesionBook());
			sessionBookingforFree();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void discountSessionBooking() {

		try {

			clickElement(pom.getmentors().getDiscountSeesionBook());
			sessionBookingforFree();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void book_NewSession() throws Exception {

		waitForImplicit_Wait(10);
		clickElement(pom.getmentors().getLearnTab());
		waitForElementToBeClickable(pom.getmentors().getSelectMentorship());
		clickElement(pom.getmentors().getSelectMentorship());

		String mainWindow = driver.getWindowHandle();
		Set<String> allWindows = driver.getWindowHandles();

		handleNewWindow();

		for (String window : allWindows) {
			if (!window.equals(mainWindow)) {
				driver.switchTo().window(window);
				driver.close();
				System.out.println("Closed child window");
			}
		}

//			parentWindow = driver.getWindowHandle();

		sessionBookingforFree();
		System.out.println("First Session successfuly booked");
		driver.close();
		driver.switchTo().window(mainWindow);

		searchSessionElements();
		search_SpecificSession();
		freeSessionBooking();
		System.out.println("Search Free Session successfuly booked");
		driver.close();
		driver.switchTo().window(mainWindow);

		searchSessionElements();
		search_SpecificSession();
		discountSessionBooking();
		payment_flow();
		System.out.println("Search Discount Session successfuly booked");
		driver.close();
		driver.switchTo().window(mainWindow);

		searchSessionElements();
		search_SpecificSession();
		paidSession();
		sessionBookingforFree();
		payment_flow();
		System.out.println("Search Paid Session successfuly booked");
		driver.close();
		driver.switchTo().window(mainWindow);

	}

	public static void sessionBookingforFree() {

		try {

			waitForImplicit_Wait(10);
			clickAvailableSlots();
			waitForImplicit_Wait(4);
			clickElement(pom.getmentors().getNext_Button());
			waitForImplicit_Wait(4);
			setText(pom.getmentors().getAddyour_questionto_this_booking(), "Hello");
			waitForImplicit_Wait(4);
			clickElement(pom.getmentors().getContinue_Booking());
			System.out.println("Move back to Parent Window");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void payment_flow() {

		try {

			clickElement(pom.getmentors().getPayNowBtn());
			WebElement element = driver.findElement(By.xpath("//span[normalize-space()='Wallet']"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
			waitForElementToBeClickable(pom.getmentors().getPaymentOptionWallet());
			clickElement(pom.getmentors().getPaymentOptionWallet());
			waitForElementToBeClickable(pom.getmentors().getJioMoneyOption());
			clickElement(pom.getmentors().getJioMoneyOption());
			driver.switchTo().frame(pom.getmentors().getPaymentForm());
			Thread.sleep(3000);
			waitForElementToBeClickable(pom.getmentors().getPaymentSuccessBtn());
			clickElement(pom.getmentors().getPaymentSuccessBtn());

			driver.switchTo().defaultContent();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void searchSessionElements() {

		try {

			setText(pom.getmentors().getSearchMentors(), "Minato");
			clickElement(pom.getmentors().getSearchMentors());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void newSession() {

		try {
			clickElement(pom.getmentors().getSessionsTab());

			clickElement(pom.getmentors().getAddNewSession());

			setText(pom.getmentors().getNewSessionType(), "Video Based");

			setText(pom.getmentors().getNewSessionName(), "Automation Session");

			clickElement(pom.getmentors().getNewSession_CallDuration());
			keyDown(0);
			pressEnter();

			clickElement(pom.getmentors().getNewSessionFee());
			keyDown(0);
			pressEnter();

			setText(pom.getmentors().getNewSessionPrice(), "100");

			setText(pom.getmentors().getNewSession_DiscountPrice(), "50");

			clickElement(pom.getmentors().getSave_Button());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void ment() {

		try {

			waitForImplicit_Wait(20);
			clickElement(pom.getmentors().getLearnTab());

			clickElement(pom.getmentors().getSelectMentorship());

			clickElement(pom.getmentors().getDashboardTab());

			clickElement(pom.getmentors().getBookingsTab());

			clickElement(pom.getmentors().getAvailabilityTab());

			clickElement(pom.getmentors().getPaymentsTab());

			clickElement(pom.getmentors().getReviewsTab());

			clickElement(pom.getmentors().getYour_ProfileTab());

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
