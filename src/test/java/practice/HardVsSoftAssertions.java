package practice;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertions {
	@Test
	void hardAssert()
	{
		System.out.println("testing..");
		System.out.println("testing..");
		System.out.println("testing..");
		System.out.println("testing..");
		Assert.assertEquals(1, 2);
		System.out.println("After hard assert");
	}
	@Test
	void softAssert()
	{
		System.out.println("testing..");
		System.out.println("testing..");
		System.out.println("testing..");
		System.out.println("testing..");
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(1, 2);
		System.out.println("Soft assert completed");
		sa.assertEquals(1, 1);
		sa.assertAll();
	}
}
