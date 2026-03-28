package tests;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import io.appium.java_client.android.AndroidDriver;
import utilities.ExtentReportsDemo;
public class BaseClass extends ExtentReportsDemo {
	
	AndroidDriver driver;
	@BeforeTest
	public void setup() throws MalformedURLException 
	{
		DesiredCapabilities capabilities = new DesiredCapabilities();
		
		capabilities.setCapability("deviceName", "OnePlus AC2001");
		capabilities.setCapability("udid", "41fc4872");
		capabilities.setCapability("platformname", "Android");
		capabilities.setCapability("automationname", "automator");
		capabilities.setCapability("platformvesrion", "12");
		
		capabilities.setCapability("appium:newCommandTimeout", "60");
		
		//capabilities.setCapability("apps", "C:\\Users\\Win10\\Automation workspace\\AppiumProject\\src\\test\\resources\\apps\\app-prod-release.apk");
		
		capabilities.setCapability("appPackage", "com.chargepass.presto");
		capabilities.setCapability("appActivity", "com.chargepass.presto.MainActivity");
		
		URL url = URI.create("http://0.0.0.0:4723").toURL();
		
		driver = new AndroidDriver(url, capabilities);
		
	}
	
	@AfterTest
	public void teardown()
	{
		
		driver.quit();
	}
	
        
}
