package Selenium;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC_19PageFactory 
{
	WebDriver driver;
  @Test(dataProvider = "dp")
  public void f(String username, String password) throws InterruptedException
  {
	  String title = driver.getTitle();
	  System.out.println("The page title is = "+title);
	  Thread.sleep(2000);
	  
	  TC_19PageFactory_Login obj = PageFactory.initElements(driver, TC_19PageFactory_Login.class);
	  
	  obj.enterusername(username);
	  obj.enterpassword(password);
	  obj.login();
	 
	}
    @BeforeMethod()
    public void beforeMethod()
    {
    	System.out.println("Before Method");
    	WebDriverManager.chromedriver().setup();
    	driver = new ChromeDriver();
    	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @AfterMethod()
    public void afterMethod()
    {
    	System.out.println("After Method");
    	driver.quit();
    }
    
    @DataProvider()
    public Object[][] dp() {
        return new Object[][] {
          new Object[] { "Admin", "admin123" },
          new Object[] { "pooja", "admin123" },
        };
    }
        @BeforeClass
        public void beforeClass() {
      	  System.out.println("Before class");
        }
       
        @AfterClass
        public void afterClass() {
      	  System.out.println("After Class");
        }
       
        @BeforeTest
        public void beforeTest() {
      	  System.out.println("Before Test");
        }
       
        @AfterTest
        public void afterTest() {
      	  System.out.println("After Test");
        }
       
        @BeforeSuite
        public void beforeSuite() {
      	  System.out.println("Before Suite");
        }
       
        @AfterSuite
        public void afterSuite() {
      	  System.out.println("After Suite");
        }
       
        
    }
    
    
    
    
    
    
    
    
    
    

