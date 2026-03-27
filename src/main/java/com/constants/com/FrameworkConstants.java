package com.constants.com;

import java.util.Arrays;

import com.Config.com.ConfigLoader;

public class FrameworkConstants {
	
	private static final String FILE = "configfiles/config.properties";

	public static final String BROWSER_NAME = ConfigLoader.getProperty( FILE , "browser.name");

	public static final String BASE_URL = ConfigLoader.getProperty( FILE , "base.url");

	public static final String DROPDOWN_TYPE = ConfigLoader.getProperty( FILE , "dropdown.type");

	public static final String SCREENSHOT_DIR = ConfigLoader.getProperty( FILE , "screenshot.dir");

	public static final String FULL_NAME = ConfigLoader.getProperty( FILE , "full.name");

	public static final String EMAIL_ID = ConfigLoader.getProperty( FILE , "email.id");

	public static final String COMPANY_NAME = ConfigLoader.getProperty( FILE , "company.name");

	public static final String PHONE_NO = ConfigLoader.getProperty( FILE , "phone.no");

	public static final String PASS_WORD = ConfigLoader.getProperty( FILE , "password");

	public static final String CONFIRM_PASSWORD = ConfigLoader.getProperty( FILE , "confirm.password");

	public static final String OTP = ConfigLoader.getProperty( FILE , "O.T.P");

	public static final String JOB_ROLE = ConfigLoader.getProperty( FILE , "job.role");

	public static final String JOB_SKILLS_RAW = ConfigLoader.getProperty( FILE , "job.skills");

	public static final String[] JOB_SKILLS = Arrays.stream(JOB_SKILLS_RAW.split(",")).map(String::trim)
			.toArray(String[]::new);

	public static final String JOB_LOCATION = ConfigLoader.getProperty( FILE , "job.location");

	public static final String JOB_TYPE = ConfigLoader.getProperty( FILE , "job.type");

	public static final String EMPLOYEMENT_TYPE = ConfigLoader.getProperty( FILE , "employement.type");

	public static final String MIN_EXPERIENCE = ConfigLoader.getProperty( FILE , "min_experience");

	public static final String MAX_EXPERIENCE = ConfigLoader.getProperty( FILE , "max_experience");

	public static final String INDUSTRY_TYPE = ConfigLoader.getProperty( FILE , "industry_type");

	public static final String LANGUAGE_PREFERENCE = ConfigLoader.getProperty( FILE ,
			"language.preference");

	public static final String TONE = ConfigLoader.getProperty( FILE , "tone");

	public static final String JOB_DESCRIPTION = ConfigLoader.getProperty( FILE , "job_description");

	public static final String JOB_COMPANYNAME = ConfigLoader.getProperty( FILE , "company.name");

	public static final String JOB_DEGREE_RAW = ConfigLoader.getProperty( FILE , "job_degrees");

	public static final String[] JOB_DEGREE = Arrays.stream(JOB_DEGREE_RAW.split(",")).map(String::trim)
			.toArray(String[]::new);

	public static final String JOB_EXPERIENCE = ConfigLoader.getProperty( FILE , "job_experience");

	public static final String JOB_SALARY_TYPE = ConfigLoader.getProperty( FILE , "job_salary_type");

	public static final String JOB_SALARY_CURRENCY = ConfigLoader.getProperty( FILE ,
			"job_salary_currency");

	public static final String JOB_SALARY_FROM = ConfigLoader.getProperty( FILE , "job_salary_from");

	public static final String JOB_SALARY_TO = ConfigLoader.getProperty( FILE , "job_salary_to");

	public static final String JOB_SALARY_PAYOUT = ConfigLoader.getProperty( FILE , "job_salary_payout");

	public static final String JOB_NO_OF_OPENINGS = ConfigLoader.getProperty( FILE ,
			"job_numberofopenings");

	public static final String JOB_REMOTE_AVAILABLE = ConfigLoader.getProperty( FILE ,
			"job_remote_available");

	public static final String JOB_STATUS = ConfigLoader.getProperty( FILE , "job_status");

	public static final String JOB_EMAIL_OPTION = ConfigLoader.getProperty( FILE , "job_email_option");

	public static final String ANY_GRADUATE = ConfigLoader.getProperty( FILE , "any_graduate");

	public static final String JOB_EMAILID = ConfigLoader.getProperty( FILE , "job_email.id");

	public static final String JOB_REMOTE_OPTION = ConfigLoader.getProperty( FILE , "job_remote_option");

	public static final String IS_VERIFIED = ConfigLoader.getProperty( FILE , "is_verified");

}
