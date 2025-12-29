package day15.pack1;

import org.testng.annotations.*;

public class Class1 {
	@Test
	void abc()
	{
		System.out.println("This is abc from Class1");
	}
	@BeforeTest
	void m()
	{
		System.out.println("This is before test method in class 1..");
	}
	@BeforeSuite
	void bs()
	{
		System.out.println("This is before suite method in class 1..");
	}
	@AfterSuite
	void as()
	{
		System.out.println("This is after suite mehtod class 1..");
	}
}
