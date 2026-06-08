package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseClass;

public class CareersPage extends BaseClass
{
	public CareersPageResults searchJobAsQA() 
	{
    driver.findElement(By.id("typehead")).sendKeys("QA Test Automation Engineer");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement suggestion = wait.until(
		        ExpectedConditions.elementToBeClickable(
		                By.xpath("//span[@data-ph-at-id='jobtitle-text']/ancestor::a")));
		       

		suggestion.click();
		return new CareersPageResults();
	}

}
