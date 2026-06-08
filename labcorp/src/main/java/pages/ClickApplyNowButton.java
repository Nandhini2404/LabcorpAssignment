package pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseClass;

public class ClickApplyNowButton extends BaseClass
{
	
	public ReturnToHomePage clickConfirmJobTitle() 
	{
		WebDriverWait wait3 =
		        new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement jobTitleFromApplyNow = wait3.until(
			    ExpectedConditions.visibilityOfElementLocated(By.xpath(("(//*[contains(text(),'QA Test Automation Developer')])[3]"))));
		
		String titleText = jobTitleFromApplyNow.getText();
		System.out.println("JobTitleText : "+titleText);
		return new ReturnToHomePage();
	}

}
