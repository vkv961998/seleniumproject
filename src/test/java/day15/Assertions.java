package day15;

import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.Assertion;

public class Assertions {
	@Test
	void test()
	{
		int x=10;
		int y=15;
		/*if(x==y)
		{
			System.out.println("Test passed");
		}
		else
		{
			System.out.println("Test failed");
		}*/
		
		//Assert.assertEquals(x, y);
		//Assert.assertTrue(true); 
		//Assert.assertTrue(false);
		//int a=20,b=10;
		//Assert.assertEquals(a>b, true, "a is not greater than b");
		String s1="abc",s2="abc1";
		//Assert.assertEquals(s1, s2,"Strings are not equal");
		//Assert.assertNotEquals(s1, s2);
		if(false)
		{
			Assert.assertTrue(true);
		}
		else
		{
			//Assert.assertTrue(false);
			Assert.fail();
		}
	}
}
