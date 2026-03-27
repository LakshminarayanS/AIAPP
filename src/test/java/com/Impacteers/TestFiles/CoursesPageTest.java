package com.Impacteers.TestFiles;

import com.Baseclass.com.BaseClass;
import com.PageObjectManager.com.PageObjectManager;

public class CoursesPageTest extends BaseClass {

	private static PageObjectManager pom;

	public CoursesPageTest(PageObjectManager pom) {
		if (pom == null) {
			throw new IllegalArgumentException("PageObjectManager cannot be null");
		}
		this.pom = pom;
	}

	public static void testBuyNowCourses() {

		try {

			waitForImplicit_Wait(20);
			clickElement(pom.getcourses().getBuyNowButton());

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Test Failed to Buy the new Courses.", e);
		}
	}
	
	

}
