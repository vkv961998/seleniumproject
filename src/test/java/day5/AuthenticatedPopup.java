package day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthenticatedPopup {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		//https://the-internet.herokuapp.com/basic_auth -without credentials
		//http://admin:admin@the-internet.herokuapp.com/basic_auth -with credentials
		driver.get("http://admin:admin@the-internet.herokuapp.com/basic_auth");
		driver.manage().window().maximize();
		String text=driver.findElement((By.xpath(("//p[contains(text(),'Congratulations!')]")))).getText();
		
		if(text.contains("Congratulations"))
		{
			System.out.println("Login is successful");
		}
		else
		{
			System.out.println("Login failed");
		}
	}

}
