package Selenium;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

public class TC_19PageFactory_Login
{
  
  
	  @FindBy(name="username")
	  WebElement name;
	  
	  @FindBy(name ="password")
	  WebElement pwd;
	  
	  @FindBy(xpath="//button[@type='submit']")
	  WebElement loginbutton;
	  
	  public void enterusername(String username)
	  {
		  name.sendKeys(username);
	  }
	  public void enterpassword(String password)
	  {
		  pwd.sendKeys(password);
	  }
	  public void login()
	  {
		  loginbutton.click();
	  }
	  
	  
	  
  
}
