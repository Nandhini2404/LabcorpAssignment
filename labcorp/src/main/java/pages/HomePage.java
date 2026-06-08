package pages;

import org.openqa.selenium.By;

import base.BaseClass;

public class HomePage extends BaseClass
{
	public CareersPage clickCarreerLink() 
	{
		driver.findElement(By.linkText("Careers")).click();
		return new CareersPage();
	}

}
