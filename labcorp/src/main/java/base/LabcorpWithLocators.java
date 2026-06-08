package base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class LabcorpWithLocators
{
	public static void main(String[] args) {
		
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-notifications");
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.default_content_setting_values.geolocation", 2);

		option.setExperimentalOption("prefs", prefs);
		
		ChromeDriver driver = new ChromeDriver(option);
		
		driver.get("https://www.labcorp.com/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		// Accepting cookies
		driver.findElement(By.xpath("//div[@id='onetrust-button-group']/button[3]")).click();
		// Clicking Careers link
		driver.findElement(By.linkText("Careers")).click();
		
		// Searching job in search bar
		
		driver.findElement(By.id("typehead")).sendKeys("QA Test Automation Engineer");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement suggestion = wait.until(
		        ExpectedConditions.elementToBeClickable(
		                By.xpath("//span[@data-ph-at-id='jobtitle-text']/ancestor::a")));
		       

		suggestion.click();
		    
		
		// get the job title
		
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
		
		// Job Location info displayed near the job details
		
		WebElement locationInfo = driver.findElement(
		        By.xpath("//span[@class='button-pre-text']"));

		String actualText = locationInfo.getText();
		
		System.out.println("LocationInfo : "+actualText);

		Assert.assertTrue(actualText.contains("2 locations"),
		        "Location count mismatch");
		
		/*// Listed the Job location on clicking 'see' all link
		WebElement listedLocation = driver.findElement(By.xpath("//button[contains(@class,'see-multiple-loc-btn')]"));
		
		listedLocation.click();
		// Find Job location listed for Bangalore Location
		
		String actualLocation = driver.findElement(By.xpath("//span[contains(text(),'Bangalore')]")).getText();
		
		System.out.println("ActualLocation : "+actualLocation);

				Assert.assertEquals(actualLocation,
				                   "Bangalore, India",
				                   "No Jobs Available");*/
		// Close the 'X' button from the pop-up window
				
		//driver.findElement(By.xpath("//button[@class='close ph-a11y-close-multi-location au-target']")).click();
				
	// Capturing Job ID
		WebDriverWait wait2 =
		        new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement jobIdElement = wait2.until(
		    ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//span[@class='au-target jobId']")));
		
		String textOfJobID = jobIdElement.getText();
		
		System.out.println("JobInfo : "+textOfJobID);

		Assert.assertTrue(jobIdElement.isDisplayed(),
		        "Job ID is not displayed");
		
		// Asserting all the details which is mentioned the webpage
		//1. sub profile description
		
		WebElement profileDesc = driver.findElement(By.xpath("//p/b[contains(text(),'Labcorp is proud to be an Equal Opportunity Employer:')]"));
		
		String textOfProfileDesc= profileDesc.getText();
		
		System.out.println("ProfileInfo : "+textOfProfileDesc);
		Assert.assertTrue(textOfProfileDesc.contains("Opportunity"),
				"Opportunity text not found");
		// 2 description of profile info
		
		WebElement decription = driver.findElement(By.xpath("//div[@class='jd-info au-target']/p[contains(text(),'Additionally, all qualified applicants with arrest or conviction records will be considered for employment in accordance with applicable law')]"));
		
		String textOfDesc = decription.getText();
		System.out.println("DescriptionInfo : "+textOfDesc);
		Assert.assertTrue(textOfDesc.contains("Additional"),
				"Additional text not found");
		// 3 find the privacy word
		
		WebElement linkTextOfPrivacyStatement = driver.findElement(By.linkText("Privacy Statement"));
		String textOfPrivacy = linkTextOfPrivacyStatement.getText();
		System.out.println("PrivacyText : "+textOfPrivacy);
		Assert.assertTrue(textOfPrivacy.contains("Privacy"),"Privacy text not found");
		
		// Click Apply Now button
		
		driver.findElement(By.xpath("//div[@class='job-bottom-action']/a[contains(text(),'')]")).click();
		
		// window handles method
		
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
		
		// Confirm Job Title
		
		WebDriverWait wait3 =
		        new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement jobTitleFromApplyNow = wait3.until(
			    ExpectedConditions.visibilityOfElementLocated(By.xpath(("(//*[contains(text(),'QA Test Automation Developer')])[3]"))));
		
		
		//WebElement jobTitleFromApplyNow = driver.findElement(By.xpath("//div[@class='css-gyk776']/h3"));
		
		String titleText = jobTitleFromApplyNow.getText();
		System.out.println("JobTitleText : "+titleText);
		/*Assert.assertEquals(actualText,
                "QA Test Automation Developer",
                "No Jobs Available");*/
		
		// Return to home page to click on carreers page
		
		driver.findElement(By.xpath("//button[contains(text(),'Careers Home')]")).click();
}	}



