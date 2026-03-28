package tests;



import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import pages.SearchNearestChargingStations;

public class SearchTest extends BaseClass{
	
	
	
	@Test
	public void test1()
	{
		
		
		
		
		
		ExtentTest test1 = extent.createTest("Test1", "This is Demo test case");
		
		test1.log(Status.FAIL, "Test1 has started");
		SearchNearestChargingStations st = new SearchNearestChargingStations(driver);
		
		st.EnterSearchData("Manhattan Times Square");
		st.PressEnterKey();
		st.ExactMatchResult();
		Assert.assertTrue(true);
	}

}
