package com.PageObjectModel.com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Baseclass.com.BaseClass;

public class Login_Page extends BaseClass {

	private WebDriver driver;

	public Login_Page(WebDriver login) {
		
		driver = login;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[normalize-space()='Sign up']")
	private WebElement btnsignup;

	@FindBy(xpath = "//li[normalize-space()='Students / Professionals']")
	private WebElement btnstudents;

	@FindBy(xpath = "//input[@class='form-control !tw-w-full']")
	private WebElement txtphonenumber;

	@FindBy(xpath = "//button[contains (text(),'Next')]")
	private WebElement btnnext;

	@FindBy(xpath = "//input[@class='tw-disabled:tw-cursor-not-allowed focus:!tw-border-none']")
	private WebElement txtopt;

	@FindBy(xpath = "//button[contains (text(),'Continue')]")
	private WebElement btncontinue;

	@FindBy(xpath = "//div[@class='name-msg font-18']//span[text()='Champ']")
	private WebElement txtusername;

	public WebElement getBtnsignup() {
		return btnsignup;
	}

	public WebElement getBtnstudents() {
		return btnstudents;
	}

	public WebElement getTxtphonenumber() {
		return txtphonenumber;
	}

	public WebElement getBtnnext() {
		return btnnext;
	}

	public WebElement getTxtopt() {
		return txtopt;
	}

	public WebElement getBtncontinue() {
		return btncontinue;
	}

	public WebElement getTxtusername() {
		return txtusername;
	}

	

}
