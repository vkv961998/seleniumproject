package day5;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleAlerts {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		
		Alert alertWindow=mywait.until(ExpectedConditions.alertIsPresent());
		alertWindow.getText();
		System.out.println(alertWindow.getText());
		
		
		//alertWindow.accept(); //this will close alert window using ok button
		//alertWindow.dismiss(); //close alert window by using cancel button
		//without creating alert class variable
		//driver.switchTo().alert().accept();
		driver.switchTo().alert().dismiss();
	}

}
