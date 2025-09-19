package Selenium;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class TC23_CSVFile
{
	WebDriver driver;
	String projectpath= System.getProperty("user.dir");
  @Test(dataProvider="dp")
  public void f(String username, String password)
  {
	  
  }
}
