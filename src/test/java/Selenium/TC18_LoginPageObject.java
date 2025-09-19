package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class TC18_LoginPageObject 
{
	WebDriver driver;
   public TC18_LoginPageObject(WebDriver driver2)
   {
	   this.driver= driver2;
   }
   
   By uname = By.name("username");
   By pwd   = By.name("password");
   By loginbutton=By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button");
   
   
   public void enterusername(String username)
   {
	   driver.findElement(uname).sendKeys(username);
   }
   public void enterpassword(String password)
   {
	   driver.findElement(pwd).sendKeys(password);
   }
   public void enterloginbutton()
   {
	   driver.findElement(loginbutton).click();
   }
   
}
