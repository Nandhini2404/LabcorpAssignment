package base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass 
{
public static ChromeDriver driver;
	
	@BeforeMethod
	public void preCondition() 
	{
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-notifications");
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.default_content_setting_values.geolocation", 2);

		option.setExperimentalOption("prefs", prefs);
		
		driver = new ChromeDriver(option);
		
		driver.get("https://www.labcorp.com/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// Accepting cookies
		driver.findElement(By.xpath("//div[@id='onetrust-button-group']/button[3]")).click();
		
		System.out.println("Browser launched");
		
	}

	@AfterMethod
	public void postCondition() 
	{
		 if (driver != null) {
		        driver.quit();
		    }
}}


