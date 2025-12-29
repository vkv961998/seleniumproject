package day15.pack1;

import org.testng.annotations.*;

public class Class2 {
	@Test
	void xyz()
	{
		System.out.println("This is test method from Class2");
	}
	@AfterTest
	void m()
	{
		System.out.println("This is after test method from Class2..");
	}
}
