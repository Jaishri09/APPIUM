package pages;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;

public class SearchNearestChargingStations {
	
	AndroidDriver driver;
	String location;
	 WebElement searchresult;
	 String searchData;
	//constructor
	public SearchNearestChargingStations(AndroidDriver d)
	{
		driver= d;
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(name="x")
	WebElement searchbox;
	
	@FindBy(name="searchresults")
	List<WebElement> searchresults;
	
	
	public void EnterSearchData(String searchData) 
	{
		searchbox.sendKeys(searchData);
	
	}
	
	public void PressEnterKey()
	{
		
		searchbox.sendKeys(Keys.RETURN);
	}
	
	public void ExactMatchResult() 
	{
		
		for(WebElement searchresult:searchresults)
			 location = searchresult.getText();
		   if(location.equals(searchData)) 
		   {
			  
			searchresult.click();
		   }
		
		
	}
	
}
