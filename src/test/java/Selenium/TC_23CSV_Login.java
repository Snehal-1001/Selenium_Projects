package Selenium;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

public class TC_23CSV_Login
{
  
	  @FindBy(name = "username")
	  WebElement ename;
	  
	  @FindBy(name = "password")
	  WebElement pass;
	  
	  @FindBy(xpath="//button[@type='submit']")
	  WebElement loginbutton;
	  
	  public void enterusername(String username)
	  {
		  ename.sendKeys(username);
	  }
	  public void enterpassword(String password)
	  {
		  pass.sendKeys(password);
	  }
	  public void enterlogin()
	  {
		  loginbutton.click();
	  }
	  
	  
  
}
