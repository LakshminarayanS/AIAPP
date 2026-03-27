package com.PageObjectModel.com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Create_NewEvent_Page {

	private WebDriver driver;

	public Create_NewEvent_Page(WebDriver ce) {

		this.driver = ce;
		PageFactory.initElements(ce, this);

	}
	
	@FindBy(xpath="//span[normalize-space()='Community']")
	private WebElement communityTab;
	
	@FindBy(xpath="//a[normalize-space()='Events']")
	private WebElement eventsButton;
	
	@FindBy(xpath="//nav//div[contains(@class,'tw-text-end')]//button[contains(normalize-space(.),'Create New Event')]")
	private WebElement CreateNewEventButton;
	
	

}
