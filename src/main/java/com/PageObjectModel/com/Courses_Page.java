package com.PageObjectModel.com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Baseclass.com.BaseClass;

public class Courses_Page extends BaseClass {

	private WebDriver driver;

	public Courses_Page(WebDriver cp) {
		
		this.driver = cp;
		PageFactory.initElements(cp, this);
	}

	@FindBy(xpath = "//div[@role='menubar']//span[contains (text(),'Learn')]")
	private WebElement btnLearn;

	@FindBy(xpath = "//div[contains (text(),'Courses')]")
	private WebElement btncourse;

	@FindBy(xpath = "//div[contains (text(),'Courses')]")
	private WebElement txtcourses;

	@FindBy(xpath = "//div[contains(text(),'Data Privacy')]")
	private WebElement btndataprivacycourse;

	@FindBy(xpath = "//div[contains (text(),'Data Privacy')]")
	private WebElement txtcoursename;

	@FindBy(xpath = "//button[contains (text(),'Add to the Cart')]")
	private WebElement btnaddtocart;

	@FindBy(xpath = "//span[@class='tw-absolute tw-top-0 tw-bg-alert-default tw-w-[8px] tw-h-[8px] tw-rounded-full tw-border tw-border-2 tw-border-neutrals-background-default-primary tw-right-0']")
	private WebElement btnhomecart;

	@FindBy(xpath = "//div[contains (text(),'My Cart')]")
	private WebElement txtcart;

	@FindBy(xpath = "(//button[@class='tw-font-bold tw-cursor-pointer tw-rounded-[32px] tw-inline-flex tw-items-center tw-justify-center tw-gap-2 tw-whitespace-nowrap tw-text-sm tw-transition-colors tw-focus-visible:tw-outline-none tw-focus-visible:tw-ring-1 tw-focus-visible:tw-ring-ring tw-disabled:tw-cursor-not-allowed tw-disabled:tw-opacity-50 [&_svg]:tw-pointer-events-none [&_svg]:tw-size-4 [&_svg]:tw-shrink-0 disabled:tw-bg-neutrals-background-disabled disabled:tw-text-neutrals-text-disabled tw-bg-brand-green-background-default tw-text-neutrals-text-default-secondary hover:tw-bg-brand-green-background-hover-primary focus:tw-bg-brand-green-background-hover-primary active:tw-bg-brand-green-background-pressed tw-h-[44px] tw-px-4 tw-py-2 tw-font-[14px] tw-tracking-[1px] tw-bg-[#22AF6A] hover:tw-bg-[#22af6bd8] tw-rounded-[4px] tw-w-full'])[1]")
	private WebElement btnpayment;

	@FindBy(xpath = "//div[contains (text(),'Contact Details')]")
	private WebElement txtcontact;

	@FindBy(xpath = "(//button[@type='submit'])[1]")
	private WebElement btnpaynow;

	@FindBy(xpath = "//div[@class='razorpay-backdrop']//following-sibling::iframe")
	private WebElement iframe;

	@FindBy(xpath = "(//div[@id='scroll-container']//span[contains (text(),'UPI')])[1]")
	private WebElement btnupi;

	@FindBy(name = "vpa")
	private WebElement txtupi;

	@FindBy(xpath = "//button[@class='flex h-7 w-7 items-center justify-center rounded-lg border border-on-surface border-opacity-10 bg-surface p-2 text-on-surface-50 hover:bg-surface-50 border-transparent text-on-surface/70 hover:border-danger-700/60 hover:!bg-danger-500 hover:text-surface-0/90 active:border-danger-500 active:!bg-danger-700/80 active:text-surface-0/80']")
	private WebElement btncancel;

	@FindBy(xpath = "//button[contains (text(),'Yes, exit')]")
	private WebElement btnExit;

	@FindBy(xpath = "//button[text()='Close']")
	private WebElement btnclose;

	@FindBy(xpath = "//button[@class='tw-font-bold tw-cursor-pointer tw-rounded-[32px] tw-inline-flex tw-items-center tw-justify-center tw-gap-2 tw-whitespace-nowrap tw-text-sm tw-transition-colors tw-focus-visible:tw-outline-none tw-focus-visible:tw-ring-1 tw-focus-visible:tw-ring-ring tw-disabled:tw-cursor-not-allowed tw-disabled:tw-opacity-50 [&_svg]:tw-pointer-events-none [&_svg]:tw-size-4 [&_svg]:tw-shrink-0 disabled:tw-bg-neutrals-background-disabled disabled:tw-text-neutrals-text-disabled tw-border tw-border-subtle2 tw-text-text1 hover:tw-bg-accent hover:tw-text-accent-foreground disabled:tw-bg-subtle disabled:tw-text-subtle2 disabled:tw-opacity-[1] tw-h-9 tw-w-9 tw-border-[#8E8F8E] tw-rounded hover:!tw-bg-[#DC3545] tw-ms-3 hover:!tw-text-[#fff]']")
	private WebElement btnremovefromcart;

	@FindBy(xpath = "//button[@id='radix-:re:']")
	private WebElement btnprofile;

	@FindBy(xpath = "//div[@role='menuitem']//div//em[@class='bi bi-box-arrow-right']")
	private WebElement btnlog;

	@FindBy(xpath = "//button[contains (text(),'Logout')]")
	private WebElement btnlogout;
	
	// Courses Buy now Elements
	
	@FindBy(xpath="//button[normalize-space()='Buy Now']")
	private WebElement buyNowButton;
	
	@FindBy(xpath="//div[normalize-space()='My Cart']")
	private WebElement verifyMyCarttext;
	
	@FindBy(xpath="//button[contains(@class, 'tw-cursor-pointer') and contains(@class, 'tw-inline-flex') and contains(text(), 'Pay Now')]")
	private WebElement payNowButton;
	
	@FindBy(xpath="//div[normalize-space()='Contact Details']")
	private WebElement verifyContactDetailsText;
		
	@FindBy(xpath="//button[@type='submit']")
	private WebElement paymentNowButton;
	
	@FindBy(xpath="//body[1]/div[4]/iframe[1]")
	private WebElement purchaseIFrame;
	
	@FindBy(xpath="//span[normalize-space()='UPI']")
	private WebElement UPIOption;
	
	@FindBy(xpath="//input[@placeholder='example@okhdfcbank']")
	private WebElement enterUPINumber;
	
	@FindBy(xpath="////button[@title='Close Checkout']")
	private WebElement cancelPurchase;
	
	@FindBy(xpath="//button[@data-testid='confirm-positive']")
	private WebElement confirmExitfromPurchase;
	
	@FindBy(xpath="//button[normalize-space()='Back to Home']")
	private WebElement clickBacktoHome;
	
	@FindBy(xpath="//a[contains(@href, '/payment-gateway/shopping')]")
	private WebElement MyCart;
	
	@FindBy(xpath="(//button[contains(@class,'tw-font-bold tw-cursor-pointer tw-rounded-[32px] tw-inline-flex tw-items-center tw-justify-center tw-gap-2 tw-whitespace-nowrap tw-text-sm tw-transition-colors tw-focus-visible:tw-outline-none tw-focus-visible:tw-ring-1 tw-focus-visible:tw-ring-ring tw-disabled:tw-cursor-not-allowed tw-disabled:tw-opacity-50 [&_svg]:tw-pointer-events-none [&_svg]:tw-size-4 [&_svg]:tw-shrink-0 disabled:tw-bg-neutrals-background-disabled disabled:tw-text-neutrals-text-disabled tw-border tw-border-subtle2 tw-text-text1 hover:tw-bg-accent hover:tw-text-accent-foreground disabled:tw-bg-subtle disabled:tw-text-subtle2 disabled:tw-opacity-[1] tw-h-9 tw-w-9 tw-border-[#B91C1C] tw-rounded hover:!tw-bg-transparant tw-w-[50px] tw-ms-3 tw-text-[#B91C1C] hover:!tw-text-[#B91C1C]')])[1]")
	private WebElement removefromCart;
	
	@FindBy(xpath= "//button[@id='radix-:rd:']//div//div//span[contains(@class,'text-uppercase text-secondary short-name-txt')][normalize-space()='XR']")
	private WebElement profileButton;
	
	@FindBy(xpath="//div[contains(text(),'Logout')]")
	private WebElement logOutProfile;
	
	public WebElement getRemovefromCart() {
		return removefromCart;
	}

	public WebElement getProfileButton() {
		return profileButton;
	}

	public WebElement getBuyNowButton() {
		return buyNowButton;
	}

	public WebElement getVerifyMyCarttext() {
		return verifyMyCarttext;
	}

	public WebElement getPayNowButton() {
		return payNowButton;
	}

	public WebElement getVerifyContactDetailsText() {
		return verifyContactDetailsText;
	}

	public WebElement getPaymentNowButton() {
		return paymentNowButton;
	}

	public WebElement getPurchaseIFrame() {
		return purchaseIFrame;
	}

	public WebElement getUPIOption() {
		return UPIOption;
	}

	public WebElement getEnterUPINumber() {
		return enterUPINumber;
	}

	public WebElement getCancelPurchase() {
		return cancelPurchase;
	}

	public WebElement getConfirmExitfromPurchase() {
		return confirmExitfromPurchase;
	}

	public WebElement getClickBacktoHome() {
		return clickBacktoHome;
	}

	public WebElement getMyCart() {
		return MyCart;
	}

	public WebElement getLogOutProfile() {
		return logOutProfile;
	}

	public WebElement getTxtcart() {
		return txtcart;
	}

	public void setTxtcoursename(WebElement txtcoursename) {
		this.txtcoursename = txtcoursename;
	}

	public WebElement getBtnLearn() {
		return btnLearn;
	}

	public WebElement getBtncourse() {
		return btncourse;
	}

	public WebElement getBtndataprivacycourse() {
		return btndataprivacycourse;
	}

	public WebElement getTxtcoursename() {
		return txtcoursename;
	}

	public WebElement getBtnaddtocart() {
		return btnaddtocart;
	}

	public WebElement getBtnhomecart() {
		return btnhomecart;
	}

	public WebElement getBtnpayment() {
		return btnpayment;
	}

	public WebElement getBtnpaynow() {
		return btnpaynow;
	}

	public WebElement getIframe() {
		return iframe;
	}

	public WebElement getBtnupi() {
		return btnupi;
	}

	public WebElement getTxtupi() {
		return txtupi;
	}

	public WebElement getBtncancel() {
		return btncancel;
	}

	public WebElement getBtnExit() {
		return btnExit;
	}

	public WebElement getBtnclose() {
		return btnclose;
	}

	public WebElement getBtnremovefromcart() {
		return btnremovefromcart;
	}

	public WebElement getTxtcourses() {
		return txtcourses;
	}

	public WebElement getTxtcontact() {
		return txtcontact;
	}

	public WebElement getBtnprofile() {
		return btnprofile;
	}

	public WebElement getBtnlog() {
		return btnlog;
	}

	public WebElement getBtnlogout() {
		return btnlogout;
	}

}
