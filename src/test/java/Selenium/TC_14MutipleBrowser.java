package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TC_14MutipleBrowser 
{
	WebDriver driver;
	@Parameters("browser")
  @Test
  public void f(String browser) throws InterruptedException 
  {
	if(browser.equalsIgnoreCase("chrome"))
	{
		System.out.println("This is Test1");
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
	}
	else if(browser.equalsIgnoreCase("edge"))
	{
		System.out.println("This is Test1");
		driver = new EdgeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
	}
	else if(browser.equalsIgnoreCase("firefox"))
	{
		System.out.println("This is Test1");
		driver = new FirefoxDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
	}
  }
}
