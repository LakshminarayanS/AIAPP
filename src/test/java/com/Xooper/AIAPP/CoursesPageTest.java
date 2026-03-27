package com.Xooper.AIAPP;

import com.Baseclass.com.BaseClass;
import com.PageObjectManager.com.PageObjectManager;

public class CoursesPageTest extends BaseClass {

	private static PageObjectManager pom;

	public static void testCourses(String upiid) {

		try {

			clickElement(pom.getcourses().getBtnLearn());
			clickElement(pom.getcourses().getBtncourse());

			String courses = getTextFromElement(pom.getcourses().getTxtcourses());
			System.out.println(courses);

			clickElement(pom.getcourses().getBtndataprivacycourse());

			String firstcourses = getTextFromElement(pom.getcourses().getTxtcoursename());
			System.out.println(firstcourses);

			clickElement(pom.getcourses().getBtnaddtocart());

			clickElement(pom.getcourses().getBtnhomecart());

			String cart = getTextFromElement(pom.getcourses().getTxtcart());
			System.out.println(cart);

			clickElement(pom.getcourses().getBtnpayment());

			String contact = getTextFromElement(pom.getcourses().getTxtcontact());
			System.out.println(contact);

			waitForElementVisibility(pom.getcourses().getBtnpaynow());
			clickElement(pom.getcourses().getBtnpaynow());

			switchToIFrameByWebElement(pom.getcourses().getIframe());

			setText(pom.getcourses().getTxtupi(), upiid);

			clickElement(pom.getcourses().getBtncancel());
			clickElement(pom.getcourses().getBtnExit());
			switchToDefaultContent();
			clickElement(pom.getcourses().getBtnclose());

			clickElement(pom.getcourses().getBtnhomecart());
			clickElement(pom.getcourses().getBtnremovefromcart());

			clickElement(pom.getcourses().getBtnprofile());
			clickElement(pom.getcourses().getBtnlog());
			clickElement(pom.getcourses().getBtnlogout());

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Registration test failed.", e);
		}
	}

}
