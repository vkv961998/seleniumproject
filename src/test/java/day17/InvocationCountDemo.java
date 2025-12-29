package day17;

import org.testng.annotations.*;

public class InvocationCountDemo {
	@Test(invocationCount=10)
	void test()
	{
		System.out.println("testing..");
	}
}
