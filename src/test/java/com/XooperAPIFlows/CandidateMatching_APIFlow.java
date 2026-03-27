package com.XooperAPIFlows;

import static io.restassured.RestAssured.given;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.bson.Document;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.Baseclass.com.BaseClass;
import com.POJO_CandidateMatching.com.CandidateProfile;
import com.aventstack.extentreports.Status;
import com.constants.com.FrameworkConstants;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.utils.ExtentReportManager;
import com.utils.MongoDBUtil;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CandidateMatching_APIFlow extends BaseClass {

	private static final String CandidateMatch_BASE_URL = "https://dev.xooper.in/candidate_matching/candidates/";
	private static final String DB_NAME = "recruitment_db";
	private static final String CANDIDATE_COLLECTION = "candidate";
	private static final String APPLICATION_COLLECTION = "application";
	private static final String MONGO_URI = "mongodb+srv://xooper:lsBAmSmNcI0s7uUW@xoopercluster.alvrs.mongodb.net/?retryWrites=true&w=majority&appName=xoopercluster";

	public static UUID candidateID;
	public static CandidateProfile parsedCandidateProfile;

	@BeforeClass
	public void setup() {

		MongoDBUtil.init(MONGO_URI, DB_NAME);
	}

	@Test
	public void candidateMatching() {

		try {

			ExtentReportManager.startTest("Candidate Matching API Testing Started");
			ExtentReportManager.log(Status.INFO, "Testing Candidate Matching API");

			CandidateProfile profile = parsedCandidateProfile;

			if (profile == null) {
				throw new IllegalStateException("CandidateProfile not set from ResumeParser_APIFlow");
			}

			UUID uuid = UUID.randomUUID();

			candidateID = uuid;

			System.out.println("Expected Candidate_ID : " + candidateID);

			String timestamp = ZonedDateTime.now(ZoneId.of("UTC")).format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);

			ObjectMapper mapper = new ObjectMapper();
			Map<String, Object> candidateMatchPayload = new HashMap<>();

			candidateMatchPayload.put("candidate_id", candidateID.toString());
			candidateMatchPayload.put("job_id", AIJDCreation_APIFlow.JOB_ID);
			candidateMatchPayload.put("candidate_information", profile.getCandidate_information());
			candidateMatchPayload.put("professional_summary", profile.getProfessional_summary());
			candidateMatchPayload.put("education", profile.getEducation());
			candidateMatchPayload.put("skills", profile.getSkills());
			candidateMatchPayload.put("interpersonal_strengths", profile.getInterpersonal_strengths());
			candidateMatchPayload.put("professional_experience", profile.getProfessional_experience());
			candidateMatchPayload.put("certifications", profile.getCertifications());
			candidateMatchPayload.put("projects", profile.getProjects());
			candidateMatchPayload.put("achievements", profile.getAchievements());

			Map<String, Object> jobData = new HashMap<>();

			jobData.put("job_id", AIJDCreation_APIFlow.JOB_ID);
			jobData.put("company_id", UUID.randomUUID().toString());
			jobData.put("job_title", FrameworkConstants.JOB_ROLE);
			jobData.put("job_type", FrameworkConstants.JOB_TYPE);
			jobData.put("job_skills", Arrays.toString(FrameworkConstants.JOB_SKILLS));
			jobData.put("job_degrees", Arrays.toString(FrameworkConstants.JOB_DEGREE));
			jobData.put("job_experience", FrameworkConstants.JOB_EXPERIENCE);
			jobData.put("job_description", FrameworkConstants.JOB_DESCRIPTION);
			jobData.put("job_category", FrameworkConstants.INDUSTRY_TYPE);
			jobData.put("job_location", FrameworkConstants.JOB_LOCATION);
			jobData.put("job_salary_type", FrameworkConstants.JOB_SALARY_TYPE);
			jobData.put("job_salary_currency", FrameworkConstants.JOB_SALARY_CURRENCY);
			jobData.put("job_salary_from", FrameworkConstants.JOB_SALARY_FROM);
			jobData.put("job_salary_to", FrameworkConstants.JOB_SALARY_TO);
			jobData.put("job_salary_payout", FrameworkConstants.JOB_SALARY_PAYOUT);
			jobData.put("job_number_of_openings", FrameworkConstants.JOB_NO_OF_OPENINGS);
			jobData.put("job_is_remote_available", FrameworkConstants.JOB_REMOTE_AVAILABLE);
			jobData.put("job_status", FrameworkConstants.JOB_STATUS);
			jobData.put("job_min_work_exp", FrameworkConstants.MIN_EXPERIENCE);
			jobData.put("job_max_work_exp", FrameworkConstants.MAX_EXPERIENCE);
			jobData.put("job_email_option", FrameworkConstants.JOB_EMAIL_OPTION);
			jobData.put("any_graduate", FrameworkConstants.ANY_GRADUATE);
			jobData.put("job_email", FrameworkConstants.JOB_EMAILID);
			jobData.put("job_remote_option", FrameworkConstants.JOB_REMOTE_OPTION);
			jobData.put("created_ts", timestamp);
			jobData.put("company_name", FrameworkConstants.JOB_COMPANYNAME);
			jobData.put("is_verified", FrameworkConstants.IS_VERIFIED);

			candidateMatchPayload.put("job_data", jobData);

			String jsonBody = mapper.writeValueAsString(candidateMatchPayload);

			ExtentReportManager.log(Status.INFO, "Request Body: " + candidateMatchPayload.toString());

			Response response = given().baseUri(CandidateMatch_BASE_URL).contentType(ContentType.JSON).body(jsonBody)
					.post();

			int statusCode = response.getStatusCode();
			String responseBody = response.getBody().asString();

			ExtentReportManager.log(Status.INFO, "Response Status Code: " + statusCode);
			ExtentReportManager.log(Status.INFO, "Response Body: " + responseBody);

			System.out.println("Response Status Code: " + statusCode);
			System.out.println("Response Body: " + responseBody);

			Assert.assertEquals(statusCode, 200, "Response Status Code.");
			ExtentReportManager.log(Status.PASS, "Test passed with status code 200");

			Map<String, Object> fieldMap = new HashMap<>();
			fieldMap.put("job_id", AIJDCreation_APIFlow.JOB_ID);
			fieldMap.put("candidate_id", candidateID.toString());

			Document candidateDoc = null;
			int candidateRetryCount = 0;

			while (candidateDoc == null && candidateRetryCount < 5) {
				Thread.sleep(5000);
				candidateDoc = MongoDBUtil.getDocumentByFields(CANDIDATE_COLLECTION, fieldMap);
				candidateRetryCount++;
			}
			System.out.println("Candidate document query: " + fieldMap);

			Document applicationDoc = null;
			int applicationRetryCount = 0;

			while (applicationDoc == null && applicationRetryCount < 5) {
				Thread.sleep(5000);
				applicationDoc = MongoDBUtil.getDocumentByFields(APPLICATION_COLLECTION, fieldMap);
				applicationRetryCount++;
			}
			System.out.println("Application document query: " + fieldMap);

			Assert.assertNotNull(candidateDoc, "Matching document not found");
			System.out.println("Document found: " + candidateDoc.toJson());
			for (Map.Entry<String, Object> entry : fieldMap.entrySet()) {
				Assert.assertEquals(candidateDoc.get(entry.getKey()), entry.getValue(),
						"Mismatch for field: " + entry.getKey());
			}

			Assert.assertNotNull(applicationDoc, "Matching document not found");
			System.out.println("Document found: " + applicationDoc.toJson());
			for (Map.Entry<String, Object> entry : fieldMap.entrySet()) {
				Assert.assertEquals(applicationDoc.get(entry.getKey()), entry.getValue(),
						"Mismatch for field: " + entry.getKey());
			}
			ExtentReportManager.log(Status.PASS, "Document found in MongoDB for candidate_id and job_id : " + fieldMap);

			ExtentReportManager.log(Status.INFO,
					"Candidate Matching test data successfully stored in candidate table: " + candidateDoc.toJson());

			ExtentReportManager.log(Status.INFO,
					"Candidate Matching score details successfully stored in application table: "
							+ applicationDoc.toJson());

			Assert.assertEquals(candidateDoc.getString("job_id"), AIJDCreation_APIFlow.JOB_ID);
			Assert.assertEquals(candidateDoc.getString("candidate_id"), candidateID.toString());
			Assert.assertEquals(applicationDoc.getString("job_id"), AIJDCreation_APIFlow.JOB_ID);
			Assert.assertEquals(applicationDoc.getString("candidate_id"), candidateID.toString());
			ExtentReportManager.log(Status.PASS, "MongoDB candidate_id and job_id matches as expected: " + fieldMap);

		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail("Exception during test: " + e.getMessage());
			ExtentReportManager.log(Status.FAIL, "Test failed with exception: " + e.getMessage());
		}

	}

	@AfterClass
	public static void cleanup() {
		MongoDBUtil.close();
	}

}
