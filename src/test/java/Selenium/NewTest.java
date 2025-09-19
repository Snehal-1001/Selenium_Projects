package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


public class NewTest {
  @Test
  @Parameters("browser")
  public void f(String browser) throws InterruptedException 
  {
	  if(browser.equalsIgnoreCase("Chrome"))
	  {
		  System.out.println("This is Test1");
		  WebDriverManager.chromedriver().setup();
		  WebDriver driver=new ChromeDriver();
		  driver.get("https://amazon.com");
		  Thread.sleep(2000);
	  }
	  else if(browser.equalsIgnoreCase("FireFox"))
	  {
		  System.out.println("This is Test2");
		  WebDriver driver = new FirefoxDriver();
		  driver.get("https://amazon.com");
		  Thread.sleep(2000);
	  }
	  else if(browser.equalsIgnoreCase("edge"))
	  {
		  System.out.println("This is Test 3");
		  WebDriver driver = new EdgeDriver();
		  driver.get("https://amazon.com");
		  Thread.sleep(2000);
	  }
	  
  }
  
}
