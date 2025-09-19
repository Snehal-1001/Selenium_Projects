package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC_15_Priorities
{
	WebDriver driver;
	@Test(priority = 2)
	public void Test1 () throws InterruptedException
	{
		System.out.println("This is Test2");
		driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
	}
	
	@Test(priority= 3)
	public void Test2() throws InterruptedException
	{
		System.out.println("This is Test 3");
		driver = new ChromeDriver();
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
	}
	
	@Test(priority= 1)
	public void Test3() throws InterruptedException
	{
		System.out.println("This is Test 1");
		driver = new ChromeDriver();
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
	}
}
