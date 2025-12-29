package day11;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DisableAutomatedMessageOnScreen {
	public static void main(String[] args) {
		ChromeOptions options=new ChromeOptions();
		options.setExperimentalOption("excludeSwitches",new String[] {"enable-automation"}); //Accept SSL
		
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://admin-demo.nopcommerce.com/admin/");
		System.out.println("Title of the page: "+driver.getTitle());
	}
}
