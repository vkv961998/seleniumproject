package day8;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Asssignment1 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement from=driver.findElement(By.xpath("//select[@name='fromPort']"));
		Select s1=new Select(from);
		s1.selectByVisibleText("Boston");
		WebElement to=driver.findElement(By.xpath("//select[@name='toPort']"));
		Select s2=new Select(to);
		s2.selectByVisibleText("Rome");
		driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
		List<WebElement> list=driver.findElements(By.xpath("//td[contains(text(),'$')]"));
		ArrayList<Double> double_prices = new ArrayList<Double>();
		for(WebElement price:list)
		{
			String text=price.getText().substring(1);
			double actual_Price=Double.parseDouble(text);
			double_prices.add(actual_Price);
		}
		
		double lowestPrice= double_prices.get(0);
		Integer count=1;
		for(int i=0;i<double_prices.size();i++)
		{
			if(double_prices.get(i)<lowestPrice)
			{
				lowestPrice=double_prices.get(i);
				count=i;
			}
			
		}
		List<WebElement> buttons=driver.findElements(By.xpath("//input[@value='Choose This Flight']"));
		buttons.get(count).click();
		
		driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();
		if(driver.findElement(By.xpath("//h1[text()='Thank you for your purchase today!']")).isDisplayed())
		{
			System.out.println("Message is displayed");
		}
		else
		{
			System.out.println("Message is not displayed");
		}
		
	}

}
