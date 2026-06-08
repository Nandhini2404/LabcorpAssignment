package testcases;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;

public class TC001_FindingQA_Automation_Position extends BaseClass
{
	@Test
	public void findQAJobs() 
	{
		HomePage hp=new HomePage();
		hp.clickCarreerLink()
		.searchJobAsQA()
		.careersPageResultsOfTitle()
		.careersPageResultsOfJobInfo()
		.careersPageResultsOfJobID()
		.careersPageResultsOfSubProfileDesc()
		.careersPageResultsOfProfileDesc()
		.careersPageResultsOfPrivacyNote()
		.clickApplyNowButton()
		.clickConfirmJobTitle()
		.returnToHomePage();
	}

}
