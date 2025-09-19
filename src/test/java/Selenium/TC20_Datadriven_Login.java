package Selenium;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

public class TC20_Datadriven_Login {
  
	@FindBy(name ="username")
	WebElement uname;
	
	@FindBy(name = "password")
	WebElement pwd;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement loginbutton;
	
	public void enterusername(String username)
	{
		uname.sendKeys(username);
	}
	
	
	public void enterpassword(String password)
	{
		pwd.sendKeys(password);
	}
	
	
	public void clickonlogin()
	{
		loginbutton.click();
	}
	
	
}
