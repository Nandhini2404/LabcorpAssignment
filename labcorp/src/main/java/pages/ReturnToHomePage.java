package pages;

import org.openqa.selenium.By;

import base.BaseClass;

public class ReturnToHomePage extends BaseClass
{
	public CareersPage returnToHomePage() 
	{
		driver.findElement(By.xpath("//button[contains(text(),'Careers Home')]")).click();
		return new CareersPage();
	}

}
