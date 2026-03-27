package com.Impacteers.smoketest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SmokeTest_Impacteers_Prod {

	public static WebDriver driver;

	@Test(priority = 1)
	public void login() {

		try {

			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();

			driver.manage().window().maximize();

			driver.get("https://www.impacteers.com/login?t=emp");

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

			driver.findElement(By.id("email")).sendKeys("sathish.kumar@tisteps.co");
			driver.findElement(By.id("password")).sendKeys("Sat@kum8");
			driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
			System.out.println("Login Sucessfully");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void waitforvisibilityofAllElements(List<WebElement> elemets) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfAllElements(elemets));
	}
	
	public void waitforvisibilityofElement(WebElement element) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public void listofCourses() {

		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
			List<WebElement> coursesElements = driver
					.findElements(By.xpath("//div[contains(@class,'tw-flex tw-flex-col tw-justify-between tw')]"));

			waitforvisibilityofAllElements(coursesElements);

			if (!coursesElements.isEmpty()) {

				WebElement firstElement = coursesElements.get(0);
				System.out.println("First element text: " + firstElement.getText());

				WebElement lastElement = coursesElements.get(coursesElements.size() - 1);
				System.out.println("Last element text: " + lastElement.getText());

				waitforvisibilityofElement(lastElement);
				waitforvisibilityofElement(firstElement);
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].scrollIntoView(true);", lastElement);
				
				js.executeScript("arguments[0].scrollIntoView(true);", firstElement);

				if (firstElement.isDisplayed()) {
					System.out.println("✅ First Course element is visible");
				} else {
					System.out.println("❌ First Course element is NOT visible");
				}

				if (lastElement.isDisplayed()) {
					System.out.println("✅ Last Course element is visible");
				} else {
					System.out.println("❌ Last Course element is NOT visible");
				}

			} else {
				System.out.println("No matching Course elements found for given XPath");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void listofJobs() {

		try {

			List<WebElement> jobElements = driver
					.findElements(By.xpath("//div[contains(@class,'tw-flex tw-cursor-pointer')]"));

			waitforvisibilityofAllElements(jobElements);

			if (!jobElements.isEmpty()) {

				WebElement firstElement = jobElements.get(0);
				System.out.println("First job element text: " + firstElement.getText());

				WebElement lastElement = jobElements.get(jobElements.size() - 1);
				System.out.println("Last job element text: " + lastElement.getText());

				waitforvisibilityofElement(lastElement);
				waitforvisibilityofElement(firstElement);
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].scrollIntoView(true);", lastElement);
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
				js.executeScript("arguments[0].scrollIntoView(true);", firstElement);

				if (firstElement.isDisplayed()) {
					System.out.println("✅ First Job element is visible");
				} else {
					System.out.println("❌ First Job element is NOT visible");
				}

				if (lastElement.isDisplayed()) {
					System.out.println("✅ Last Job element is visible");
				} else {
					System.out.println("❌ Last Job element is NOT visible");
				}

			} else {
				System.out.println("No matching job elements found for given XPath");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test(priority = 2)
	public void courses() {

		try {

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			Thread.sleep(3000);
			driver.findElement(By.xpath("//span[normalize-space()='Learn']")).click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
			Thread.sleep(3000);
			driver.findElement(By.xpath("//div[normalize-space()='Courses']")).click();

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
			Thread.sleep(3000);
			listofCourses();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//button[normalize-space()='Best Selling']")).click();

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));

			listofCourses();

			System.out.println("Successfully Verified the Courses");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	@Test(priority = 3)
	public void skillAssessment() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//div[@role='menubar']//span[contains (text(),'Learn')]")).click();
		driver.findElement(By.xpath("//div[contains (text(),'Skill Assessment')]")).click();
 
		WebElement Testtext = driver.findElement(By.xpath("//div[contains (text(),'Blockchain Developer')]"));
		System.out.println(Testtext.getText());
	//	Testtext.click();
		
		System.out.println("Successfully Verified the Skill Assessment");
	}

	@Test(priority = 4)
	public void jobs() {

		try {

			Thread.sleep(3000);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));

			driver.findElement(By.xpath("//span[normalize-space()='Career']")).click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

			Thread.sleep(3000);
			driver.findElement(By.xpath("//div[normalize-space()='Job Portal']")).click();

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
			Thread.sleep(3000);
			listofJobs();

			Thread.sleep(3000);
			WebElement firstElement = driver.findElement(By.xpath("//button[normalize-space()='Easy Apply']"));

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfAllElements(firstElement));
			Thread.sleep(3000);
			WebElement secondElement = driver
					.findElement(By.xpath("//strong[contains(normalize-space(), 'Key Responsibilities')]"));
			Thread.sleep(3000);
			WebElement thirdElement = driver.findElement(By.xpath("//div[normalize-space()='About Company']"));

			JavascriptExecutor js = (JavascriptExecutor) driver;

			Thread.sleep(2000);
			js.executeScript("arguments[0].scrollIntoView(true);", secondElement);
			Thread.sleep(2000);
			js.executeScript("arguments[0].scrollIntoView(true);", thirdElement);
			Thread.sleep(2000);
			js.executeScript("arguments[0].scrollIntoView(true);", firstElement);

			driver.findElement(
					By.xpath("//div[contains(@class,'save-icon-animation')]//label[contains(@class, 'ui-bookmark')]"))
					.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

			driver.findElement(By.xpath("//button[normalize-space()='Saved Jobs']")).click();

			Thread.sleep(2000);
			driver.findElement(
					By.xpath("//div[contains(@class,'save-icon-animation')]//label[contains(@class, 'ui-bookmark')]"))
					.click();

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

			driver.findElement(By.xpath("//button[normalize-space()='All Jobs']")).click();

			System.out.println("Successfully Verified the Jobs");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void listOfEvents() {

		try {

			List<WebElement> eventElements = driver.findElements(By.xpath(
					"//div[contains(@class,'event-card')]//div[contains(@class,'event-image')]//img[contains(@class,'tw-object-cover')]"));

			waitforvisibilityofAllElements(eventElements);

			if (!eventElements.isEmpty()) {

				WebElement firstElement = eventElements.get(0);
				System.out.println("First event element text: " + firstElement.getText());

				WebElement lastElement = eventElements.get(eventElements.size() - 1);
				System.out.println("Last event element text: " + lastElement.getText());

				waitforvisibilityofElement(lastElement);
				waitforvisibilityofElement(firstElement);
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].scrollIntoView(true);", lastElement);
				
				js.executeScript("arguments[0].scrollIntoView(true);", firstElement);

				if (firstElement.isDisplayed()) {
					System.out.println("✅ First event element is visible");
				} else {
					System.out.println("❌ First event element is NOT visible");
				}

				if (lastElement.isDisplayed()) {
					System.out.println("✅ Last event element is visible");
				} else {
					System.out.println("❌ Last event element is NOT visible");
				}

			} else {
				System.out.println("No matching event elements found for given XPath");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test(priority = 5)
	public void events() {

		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
			driver.findElement(By.xpath("//span[normalize-space()='Community']")).click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
			driver.findElement(By.xpath("//div[normalize-space()='Events']")).click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
			List<WebElement> noEventsElements = driver.findElements(By.xpath("//div[contains(text(),'No events')]"));

			if (!noEventsElements.isEmpty()) {
				WebElement noevents = noEventsElements.get(0);
				System.out.println(noevents.getText());
			} else {

				listOfEvents();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
				driver.findElement(By.xpath(
						"//div[contains(@class,'event-card')]//div[contains(@class,'event-image')]//img[contains(@class,'tw-object-cover')]"))
						.click();
			}
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
			driver.findElement(By.xpath("//button[normalize-space()='Back']")).click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
			
			driver.findElement(By.xpath("//span[normalize-space()='Home']")).click();
			
			System.out.println("Successfully Verified the Events");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
