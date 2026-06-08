package pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.BaseClass;

public class CareersPageResults extends BaseClass
{
	public CareersPageResults careersPageResultsOfTitle() 
	{
		String expectedTitle= "QA Test Automation Developer";
		WebDriverWait wait1 =
		        new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement jobTitle = wait1.until(
		        ExpectedConditions.visibilityOfElementLocated(
		                By.xpath("//h1[text()='QA Test Automation Developer']")));
		
		String actualTitle = jobTitle.getText().trim();

		System.out.println("Actual Title : " + actualTitle);

		Assert.assertEquals(actualTitle, expectedTitle,
		        "Job Title Mismatch");
		
		return this;
	}
	
	public CareersPageResults careersPageResultsOfJobInfo() 
	{
		WebElement locationInfo = driver.findElement(
		        By.xpath("//span[@class='button-pre-text']"));

		String actualText = locationInfo.getText();
		
		System.out.println("LocationInfo : "+actualText);

		Assert.assertTrue(actualText.contains("2 locations"),
		        "Location count mismatch");
		return this;
	}
	
	public CareersPageResults careersPageResultsOfJobID() 
	{
		WebDriverWait wait2 =
		        new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement jobIdElement = wait2.until(
		    ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//span[@class='au-target jobId']")));
		
		String textOfJobID = jobIdElement.getText();
		
		System.out.println("JobInfo : "+textOfJobID);

		Assert.assertTrue(jobIdElement.isDisplayed(),
		        "Job ID is not displayed");
		return this;
	}
	
	public CareersPageResults careersPageResultsOfSubProfileDesc() 
	{
     WebElement profileDesc = driver.findElement(By.xpath("//p/b[contains(text(),'Labcorp is proud to be an Equal Opportunity Employer:')]"));
		
		String textOfProfileDesc= profileDesc.getText();
		
		System.out.println("ProfileInfo : "+textOfProfileDesc);
		Assert.assertTrue(textOfProfileDesc.contains("Opportunity"),
				"Opportunity text not found");
		return this;
	}
	
	public CareersPageResults careersPageResultsOfProfileDesc() 
	{
      WebElement decription = driver.findElement(By.xpath("//div[@class='jd-info au-target']/p[contains(text(),'Additionally, all qualified applicants with arrest or conviction records will be considered for employment in accordance with applicable law')]"));
		
		String textOfDesc = decription.getText();
		System.out.println("DescriptionInfo : "+textOfDesc);
		Assert.assertTrue(textOfDesc.contains("Additional"),
				"Additional text not found");
		return this;
	}
	
	public CareersPageResults careersPageResultsOfPrivacyNote() 
	{
		WebElement linkTextOfPrivacyStatement = driver.findElement(By.linkText("Privacy Statement"));
		String textOfPrivacy = linkTextOfPrivacyStatement.getText();
		System.out.println("PrivacyText : "+textOfPrivacy);
		Assert.assertTrue(textOfPrivacy.contains("Privacy"),"Privacy text not found");
		
		return this;
		
	}
	
	public ClickApplyNowButton clickApplyNowButton() 
	{
		driver.findElement(By.xpath("//div[@class='job-bottom-action']/a[contains(text(),'')]")).click();
		String parentWindow = driver.getWindowHandle();

		driver.findElement(By.xpath("//div[@class='job-bottom-action']/a")).click();

		Set<String> windows = driver.getWindowHandles();

		for(String window : windows) {
		    if(!window.equals(parentWindow)) {
		        driver.switchTo().window(window);
		        break;
		    }
		}

		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		return new ClickApplyNowButton();
	}
	
	
	

}
