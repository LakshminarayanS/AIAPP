package com.testdata.com;

import com.Config.com.ConfigLoader;

public class EventTestData {

	private EventTestData() {
	}

	private static final String FILE = "configfiles/eventtestdata.properties";

	public static String eventName() {
		return ConfigLoader.getProperty(FILE, "event.name");
	}

	public static String eventImagePath() {
		return ConfigLoader.getProperty(FILE, "event.imagepath");
	}

	public static String eventCategory() {
		return ConfigLoader.getProperty(FILE, "event.category");
	}

	public static String eventDescription() {
		return ConfigLoader.getProperty(FILE, "event.description");
	}

	public static String eventReg_StartDate() {
		return ConfigLoader.getProperty(FILE, "event.reg.startdate");
	}

	public static String eventReg_Enddate() {
		return ConfigLoader.getProperty(FILE, "event.reg.enddate");
	}

	public static String eventReg_StartHours() {
		return ConfigLoader.getProperty(FILE, "event.regstart.Hours");
	}

	public static String eventReg_StartMinutes() {
		return ConfigLoader.getProperty(FILE, "event.regstart.Minutes");
	}

	public static String eventReg_StartAMPM() {
		return ConfigLoader.getProperty(FILE, "event.regstart.AMPM");
	}

	public static String eventReg_EndHours() {
		return ConfigLoader.getProperty(FILE, "event.regend.Hours");
	}

	public static String eventReg_EndMinutes() {
		return ConfigLoader.getProperty(FILE, "event.regend.Minutes");
	}

	public static String eventReg_EndAMPM() {
		return ConfigLoader.getProperty(FILE, "event.regend.AMPM");
	}

	public static String eventPrizePoolEntry1() {
		return ConfigLoader.getProperty(FILE, "event.prizepool.entry1");
	}

	public static String eventPrizePoolEntry2() {
		return ConfigLoader.getProperty(FILE, "event.prizepool.entry2");
	}

	public static String eventPrizeAmount() {
		return ConfigLoader.getProperty(FILE, "event.prizeamount");
	}

	public static String eventRound1Name() {
		return ConfigLoader.getProperty(FILE, "event.round1.name");
	}

	public static String eventRound1Desc() {
		return ConfigLoader.getProperty(FILE, "event.round1.desc");
	}

	public static String eventShortListCandidates() {
		return ConfigLoader.getProperty(FILE, "event.round1.shortlistcandidates");
	}

	public static String eventRound1StartDate() {
		return ConfigLoader.getProperty(FILE, "event.round1.startdate");
	}

	public static String eventRound1EndDate() {
		return ConfigLoader.getProperty(FILE, "event.round1.enddate");
	}

	public static String eventRound1StartHours() {
		return ConfigLoader.getProperty(FILE, "event.round1start.Hours");
	}

	public static String eventRound1StartMinutes() {
		return ConfigLoader.getProperty(FILE, "event.round1start.Minutes");
	}

	public static String eventRound1StartAMPM() {
		return ConfigLoader.getProperty(FILE, "event.round1start.AMPM");
	}

	public static String eventRound1EndHours() {
		return ConfigLoader.getProperty(FILE, "event.round1end.Hours");
	}

	public static String eventRound1EndMinutes() {
		return ConfigLoader.getProperty(FILE, "event.round1end.Minutes");
	}

	public static String eventRound1EndAMPM() {
		return ConfigLoader.getProperty(FILE, "event.round1end.AMPM");
	}

	public static String eventRound1ResultDate() {
		return ConfigLoader.getProperty(FILE, "event.round1.resultdate");
	}

	public static String eventRound1ResultHours() {
		return ConfigLoader.getProperty(FILE, "event.round1result.Hours");
	}

	public static String eventRound1ResultMinutes() {
		return ConfigLoader.getProperty(FILE, "event.round1result.Minutes");
	}

	public static String eventRound1ResultAMPM() {
		return ConfigLoader.getProperty(FILE, "event.round1result.AMPM");
	}

	public static String eventRound1UploadBulkFile() {
		return ConfigLoader.getProperty(FILE, "event.round1uploadbulkfile");
	}

	// Question1 Check Box
	public static String eventQuestion1Num() {
		return ConfigLoader.getProperty(FILE, "event.question1.no");
	}

	public static String eventQuestion1Type() {
		return ConfigLoader.getProperty(FILE, "event.question1.type");
	}

	public static String eventEnterQuestion1Num() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion1.no");
	}

	public static String eventEntertQuestion1_Question() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion1.question");
	}

	public static String eventQuestion1_FirstOptionNum() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion1.selectcheckboxoption1");
	}

	public static String eventQuestion1_FirstOptionText() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion1.checkboxoption1.text");
	}

	public static String eventQuestion1_AddMoreOption() {
		return ConfigLoader.getProperty(FILE, "event.clickaddmoreoption.que1");
	}

	public static String eventQuestion1_SecondOptionNum() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion1.selectcheckboxoption2");
	}

	public static String eventQuestion1_SecondOptionText() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion1.checkboxoption2.text");
	}

	public static String eventQuestion1_ThirdOptionNum() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion1.selectcheckboxoption3");
	}

	public static String eventQuestion1_ThirdOptionText() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion1.checkboxoption3.text");
	}

	public static String eventQuestion1_FourthOptionNum() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion1.selectcheckboxoption4");
	}

	public static String eventQuestion1_FourthOptionText() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion1.checkboxoption4.text");
	}

	public static String eventQuestion1_FifthOptionNum() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion1.selectcheckboxoption5");
	}

	public static String eventQuestion1_FifthOptionText() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion1.checkboxoption5.text");
	}

	public static String eventQuestion1_SelectCheckBoxCrctOpt1() {
		return ConfigLoader.getProperty(FILE, "event.selectquestion1.checkboxcrctoption1");
	}

	public static String eventQuestion1_SelectCheckBoxCrctOpt2() {
		return ConfigLoader.getProperty(FILE, "event.selectquestion1.checkboxcrctoption2");
	}

	public static String eventQuestion1_SelectCheckBoxCrctOpt3() {
		return ConfigLoader.getProperty(FILE, "event.selectquestion1.checkboxcrctoption3");
	}

	public static String eventQuestion1_AnswerPoints() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion1.answerponits");
	}

	// Question2 Multiple Choice
	public static String eventQuestion2Num() {
		return ConfigLoader.getProperty(FILE, "event.question2.no");
	}

	public static String eventQuestion2Type() {
		return ConfigLoader.getProperty(FILE, "event.question2.type");
	}

	public static String eventEntertQuestion2_Question() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion2.question");
	}

	public static String eventEntertRadioOption1_Question2() {
		return ConfigLoader.getProperty(FILE, "event.enterradiooption1.questionno");
	}

	public static String eventQuestion2_FirstOptionNum() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion2.selectradiooption1.num");
	}

	public static String eventQuestion2_FirstOptionText() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion2.radiooption1.text");
	}

	public static String eventQuestion2_AddMoreOption() {
		return ConfigLoader.getProperty(FILE, "event.clickaddmoreoption.que2");
	}

	public static String eventQuestion2_SecondOptionNum() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion2.selectradiooption2");
	}

	public static String eventQuestion2_SecondOptionText() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion2.radiooption2.text");
	}

	public static String eventQuestion2_ThirdOptionNum() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion2.selectradiooption3");
	}

	public static String eventQuestion2_ThirdOptionText() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion2.radiooption3.text");
	}

	public static String eventQuestion2_FourthOptionNum() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion2.selectradiooption4");
	}

	public static String eventQuestion2_FourthOptionText() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion2.radiooption4.text");
	}

	public static String eventQuestion2_FifthOptionNum() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion2.selectradiooption5");
	}

	public static String eventQuestion2_FifthOptionText() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion2.radiooption5.text");
	}

	public static String eventDelete_LastRadioOption() {
		return ConfigLoader.getProperty(FILE, "event.delete.lastradiooption");
	}

	public static String eventQuestion2_SelectcrtRadioOption() {
		return ConfigLoader.getProperty(FILE, "event.selectquestion2.radiocrctoption");
	}

	public static String eventQuestion2_AnswerPoints() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion2.answerponits");
	}

	// Question 3 - Short Text
	public static String eventQuestion3Num() {
		return ConfigLoader.getProperty(FILE, "event.question3.no");
	}

	public static String evenEntertQuestion3Num() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion3.no");
	}

	public static String eventEntertQuestion3_Question() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion3.question");
	}

	public static String eventQuestion3_AnswerPoints() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion3.answerponits");
	}

	// Question 4 - Long Text
	public static String eventQuestion4Num() {
		return ConfigLoader.getProperty(FILE, "event.question4.no");
	}

	public static String evenEntertQuestion4Num() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion4.no");
	}

	public static String eventEntertQuestion4_Question() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion4.question");
	}

	public static String eventQuestion4_AnswerPoints() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion4.answerponits");
	}

	// Question 5 - Delete Short Text
	public static String eventQuestion5Num() {
		return ConfigLoader.getProperty(FILE, "event.question5.no");
	}

	public static String evenEntertQuestion5Num() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion5.no");
	}

	public static String eventEntertQuestion5_Question() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion5.question");
	}

	public static String eventQuestion5_AnswerPoints() {
		return ConfigLoader.getProperty(FILE, "event.enterquestion5.answerponits");
	}

	// Round2 Event setup details
	public static String eventRound2Name() {
		return ConfigLoader.getProperty(FILE, "event.round2.roundname");
	}

	public static String eventRound2Desc() {
		return ConfigLoader.getProperty(FILE, "event.round2.rounddesc");
	}

	public static String eventRound2StartDate() {
		return ConfigLoader.getProperty(FILE, "event.round2.startdate");
	}

	public static String eventRound2EndDate() {
		return ConfigLoader.getProperty(FILE, "event.round2.enddate");
	}

	public static String eventRound2StartHours() {
		return ConfigLoader.getProperty(FILE, "event.round2start.Hours");
	}

	public static String eventRound2StartMinutes() {
		return ConfigLoader.getProperty(FILE, "event.round2start.Minutes");
	}

	public static String eventRound2StartAMPM() {
		return ConfigLoader.getProperty(FILE, "event.round2start.AMPM");
	}

	public static String eventRound2EndHours() {
		return ConfigLoader.getProperty(FILE, "event.round2end.Hours");
	}

	public static String eventRound2EndMinutes() {
		return ConfigLoader.getProperty(FILE, "event.round2end.Minutes");
	}

	public static String eventRound2EndAMPM() {
		return ConfigLoader.getProperty(FILE, "event.round2end.AMPM");
	}

	public static String eventAdding_Adminuser() {
		return ConfigLoader.getProperty(FILE, "event.admin");
	}

	public static String eventAdding_Moderatoruser() {
		return ConfigLoader.getProperty(FILE, "event.moderator");
	}

	public static String eventAdding_QuizEvaluator() {
		return ConfigLoader.getProperty(FILE, "event.quiz.evaluator");
	}

	public static String eventAdding_MeetHost() {
		return ConfigLoader.getProperty(FILE, "event.meet.host");
	}
	
	// Payment details
	public static String eventPayment_PanNumber() {
		return ConfigLoader.getProperty(FILE, "event.pannumber");
	}
	
	public static String eventPayment_AccountHolderName() {
		return ConfigLoader.getProperty(FILE, "event.accountholdername");
	}
	
	public static String eventPayment_AccountNumber() {
		return ConfigLoader.getProperty(FILE, "event.accountnumber");
	}
	
	public static String eventPayment_ConfirmAccountNumber() {
		return ConfigLoader.getProperty(FILE, "event.confirmaccountnumber");
	}
	
	public static String eventPayment_IFSCCode() {
		return ConfigLoader.getProperty(FILE, "event.ifsccode");
	}
	
	public static String eventAdmintoPublish() {
		return ConfigLoader.getProperty(FILE, "event.admintopublish");
	}
}
