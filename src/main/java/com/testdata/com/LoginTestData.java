package com.testdata.com;

import com.Config.com.ConfigLoader;

public class LoginTestData {

	private LoginTestData() {
	}

	private static final String FILE = "configfiles/logintestdata.properties";

	public static String userBrowser() {
		return ConfigLoader.getProperty(FILE, "user.browser");
	}

	public static String testURL() {
		return ConfigLoader.getProperty(FILE, "url");
	}

	public static String user_UserName() {
		return ConfigLoader.getProperty(FILE, "user.username");
	}

	public static String user_Password() {
		return ConfigLoader.getProperty(FILE, "user.password");
	}

	public static String adminBrowser() {
		return ConfigLoader.getProperty(FILE, "admin.browser");
	}

	public static String admin_UserName() {
		return ConfigLoader.getProperty(FILE, "admin.username");
	}

	public static String admin_Password() {
		return ConfigLoader.getProperty(FILE, "admin.password");
	}

}
