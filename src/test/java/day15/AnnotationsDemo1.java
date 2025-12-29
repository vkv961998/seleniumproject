package day15;

import org.testng.Assert;
import org.testng.annotations.*;

public class AnnotationsDemo1 {
	@BeforeMethod
	void login()
	{
		System.out.println("Before method");
	}
	@Test(priority=1)
	void search()
	{
		System.out.println("Search..");
		Assert.assertEquals(false, false);
	}
	@Test(priority=2,dependsOnMethods= {"search"})
	void advancedSearch()
	{
		System.out.println("Advanced search..");
	}
	@AfterMethod
	void logout()
	{
		System.out.println("This is after method");
	}
	
}
