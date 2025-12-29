package day15;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertions {
	//@Test
	void test_hardAssertions()
	{
		System.out.println("testing...");
		System.out.println("testing...");
		System.out.println("testing...");
		System.out.println("testing...");
		Assert.assertEquals(1, 2);
		System.out.println("Hard assertion completed...");
		Assert.assertEquals(1, 1);
	}
	@Test
	void test_softAssertions()
	{
		System.out.println("testing...");
		System.out.println("testing...");
		System.out.println("testing...");
		System.out.println("testing...");
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(1, 2);
		System.out.println("Soft assertion completed...");
		sa.assertEquals(1, 1);
		sa.assertAll();
	}
}
